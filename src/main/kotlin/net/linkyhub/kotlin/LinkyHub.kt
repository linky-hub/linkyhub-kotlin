package net.linkyhub.kotlin

import java.io.IOException
import java.time.Duration
import okhttp3.Call
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.Response

/**
 * Entry point to the Linky Hub API.
 *
 * ```kotlin
 * val hub = LinkyHub.withApiKey(System.getenv("LINKYHUB_API_KEY"))
 * val me = hub.api(::ProfileApi).profileGet()
 * ```
 *
 * @param token a personal API key or an OAuth access token from Atlas
 * @param baseUrl defaults to https://linkyhub.net/api/v3
 * @param maxRetries retries on 429 and 5xx; 0 turns retries off
 * @param httpClient a base client to extend (timeouts, proxies)
 */
class LinkyHub(
    token: String,
    baseUrl: String = DEFAULT_BASE_URL,
    maxRetries: Int = 3,
    httpClient: OkHttpClient = OkHttpClient(),
) {
    val baseUrl: String = baseUrl.trimEnd('/')

    /** The configured OkHttp client: auth and retries are interceptors on it. */
    val client: OkHttpClient = httpClient.newBuilder().addInterceptor(AuthAndRetry(token, maxRetries)).build()

    /** Creates any generated API class on this client, e.g. `hub.api(::OrdersApi)`. */
    fun <T> api(factory: (String, Call.Factory) -> T): T = factory(baseUrl, client)

    companion object {
        const val DEFAULT_BASE_URL = "https://linkyhub.net/api/v3"

        /** A personal API key (Dashboard, Developers, API keys). */
        fun withApiKey(apiKey: String, baseUrl: String = DEFAULT_BASE_URL, maxRetries: Int = 3) =
            LinkyHub(apiKey, baseUrl, maxRetries)

        /** An OAuth access token from Atlas, acting for one creator. */
        fun withAccessToken(accessToken: String, baseUrl: String = DEFAULT_BASE_URL, maxRetries: Int = 3) =
            LinkyHub(accessToken, baseUrl, maxRetries)

        private val IDEMPOTENT = setOf("GET", "HEAD", "OPTIONS", "PUT", "DELETE")

        /**
         * How long to wait before retry [attempt] (0-based), or null to give up.
         * 429 is always retried (the request was refused); 5xx only when repeating it is safe.
         */
        fun retryDelay(status: Int, method: String, hasIdempotencyKey: Boolean, retryAfter: String?, attempt: Int, maxRetries: Int): Duration? {
            if (attempt >= maxRetries) return null
            val retryable = status == 429 || (status >= 500 && (method in IDEMPOTENT || hasIdempotencyKey))
            if (!retryable) return null
            retryAfter?.trim()?.toLongOrNull()?.takeIf { it >= 0 }?.let { return Duration.ofSeconds(minOf(it, 60)) }
            return Duration.ofMillis(minOf(500L shl attempt, 8000L))
        }
    }

    private class AuthAndRetry(private val token: String, private val maxRetries: Int) : Interceptor {
        override fun intercept(chain: Interceptor.Chain): Response {
            val req = chain.request().newBuilder()
                .header("Authorization", "Bearer $token")
                .header("User-Agent", "linkyhub-kotlin")
                .build()
            var attempt = 0
            while (true) {
                val res = chain.proceed(req)
                val wait = retryDelay(res.code, req.method, req.header("Idempotency-Key") != null,
                    res.header("Retry-After"), attempt, maxRetries) ?: return res
                res.close()
                try {
                    Thread.sleep(wait.toMillis())
                } catch (e: InterruptedException) {
                    Thread.currentThread().interrupt()
                    throw IOException("interrupted while waiting to retry", e)
                }
                attempt++
            }
        }
    }
}
