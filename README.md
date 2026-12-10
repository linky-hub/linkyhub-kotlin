# Linky Hub Kotlin SDK

Official Kotlin (JVM) client for the [Linky Hub API](https://linkyhub.net/api/v3) (v3). JDK 17+, OkHttp and Moshi.

The API classes in `net.linkyhub.kotlin.apis` and the models in `net.linkyhub.kotlin.models` are generated
from the [OpenAPI spec](https://github.com/linky-hub/linkyhub-openapi). `LinkyHub` is a small hand-written
entry point that adds auth, a base URL override and retries.

## Install

```kotlin
dependencies {
    implementation("net.linkyhub:linkyhub-kotlin:0.1.0")
}
```

## Quick start

```kotlin
import java.net.URI
import net.linkyhub.kotlin.LinkyHub
import net.linkyhub.kotlin.apis.LinksApi
import net.linkyhub.kotlin.apis.ProfileApi
import net.linkyhub.kotlin.models.LinksCreateRequest

val hub = LinkyHub.withApiKey(System.getenv("LINKYHUB_API_KEY")) // a personal API key

// Who am I?
val me = hub.api(::ProfileApi).profileGet().data
println(me.username)

// Short links
val links = hub.api(::LinksApi)
println(links.linksList().data.size)
links.linksCreate(LinksCreateRequest(destination = URI("https://example.com")))
```

Calls are blocking; run them on `Dispatchers.IO` from coroutines. Every operation in the spec is a method
on the API class for its tag (`OrdersApi`, `ProductsApi`, ...), named after its `operationId`
(`orders.list` becomes `ordersList`). See [docs/](docs).

### Acting for a creator (OAuth)

Apps get access tokens from Atlas (OAuth 2.1 with PKCE). Pass the creator's token instead of an API key:

```kotlin
val hub = LinkyHub.withAccessToken(accessToken)
```

### Options

```kotlin
LinkyHub(
    token = key,
    baseUrl = "https://staging.example.com/api/v3", // default https://linkyhub.net/api/v3
    maxRetries = 5,                                  // default 3, 0 turns retries off
    httpClient = OkHttpClient.Builder().callTimeout(Duration.ofSeconds(10)).build(),
)
```

Retries: `429` is retried after `Retry-After`; `5xx` is retried with exponential backoff for
`GET`, `HEAD`, `PUT`, `DELETE` and for any request carrying an `Idempotency-Key` header.

### Errors

A non-2xx answer throws `ClientException` (4xx) or `ServerException` (5xx) from
`net.linkyhub.kotlin.infrastructure`. `statusCode` is the HTTP status and `response` holds the body
`{"error": "...", "message": "..."}`; branch on `error` (`insufficient_scope`, `not_found`, `rate_limited`, ...).

## Webhooks

Verify webhook deliveries with [linkyhub-webhooks-kotlin](https://github.com/linky-hub/linkyhub-webhooks-kotlin).

## Regenerating

```bash
./scripts/regenerate.sh   # needs Node and a JDK; fetches the latest spec, regenerates apis/, models/, infrastructure/ and docs/
./gradlew test
```

## License

MIT
