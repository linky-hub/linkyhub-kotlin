package net.linkyhub.kotlin

import com.sun.net.httpserver.HttpServer
import java.net.InetSocketAddress
import java.time.Duration
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import net.linkyhub.kotlin.apis.ProfileApi

class LinkyHubTest {
    @Test
    fun retryDelayRules() {
        assertEquals(Duration.ofSeconds(2), LinkyHub.retryDelay(429, "POST", false, "2", 0, 3))
        assertEquals(Duration.ofMillis(1000), LinkyHub.retryDelay(503, "GET", false, null, 1, 3))
        assertNull(LinkyHub.retryDelay(503, "POST", false, null, 0, 3))
        assertNotNull(LinkyHub.retryDelay(503, "POST", true, null, 0, 3))
        assertNull(LinkyHub.retryDelay(429, "GET", false, "1", 3, 3))
        assertNull(LinkyHub.retryDelay(404, "GET", false, null, 0, 3))
        assertEquals(Duration.ofSeconds(60), LinkyHub.retryDelay(429, "GET", false, "3600", 0, 3))
    }

    @Test
    fun sendsTokenAndRetries429() {
        val server = HttpServer.create(InetSocketAddress("127.0.0.1", 0), 0)
        val auth = mutableListOf<String?>()
        server.createContext("/api/v3/me") { ex ->
            auth += ex.requestHeaders.getFirst("Authorization")
            val first = auth.size == 1
            val body = if (first) """{"error":"rate_limited","message":"x"}"""
            else """{"data":{"id":"user_1","username":"ana","displayName":null,"avatarUrl":null,"url":null},"id":"user_1"}"""
            if (first) ex.responseHeaders.add("Retry-After", "0")
            ex.responseHeaders.add("Content-Type", "application/json")
            ex.sendResponseHeaders(if (first) 429 else 200, body.length.toLong())
            ex.responseBody.use { it.write(body.toByteArray()) }
        }
        server.start()
        try {
            val hub = LinkyHub.withApiKey("lh_test", baseUrl = "http://127.0.0.1:${server.address.port}/api/v3/")
            assertEquals("user_1", hub.api(::ProfileApi).profileGet().`data`.id)
            assertEquals(listOf<String?>("Bearer lh_test", "Bearer lh_test"), auth)
        } finally {
            server.stop(0)
        }
    }
}
