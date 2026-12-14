# PixelsApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**pixelsDelete**](PixelsApi.md#pixelsDelete) | **DELETE** /pixels/{provider} | Remove a provider’s pixel from the page. |
| [**pixelsList**](PixelsApi.md#pixelsList) | **GET** /pixels | Tracking pixels on the main page, and the providers that can be added. |
| [**pixelsSet**](PixelsApi.md#pixelsSet) | **PUT** /pixels/{provider} | Add or change a provider’s pixel id (paid plans). An empty id removes it. |


<a id="pixelsDelete"></a>
# **pixelsDelete**
> kotlin.Any pixelsDelete(provider, idempotencyKey)

Remove a provider’s pixel from the page.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = PixelsApi()
val provider : kotlin.String = provider_example // kotlin.String | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.pixelsDelete(provider, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling PixelsApi#pixelsDelete")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling PixelsApi#pixelsDelete")
    e.printStackTrace()
}
```

### Parameters
| **provider** | **kotlin.String**|  | [enum: COOKIEMUNCH, COOKIEBOT, ONETRUST, USERCENTRICS, TERMLY, IUBENDA, LUCIDA, GA4, GTM, PLAUSIBLE, FATHOM, UMAMI, POSTHOG, DATADOG, MATOMO, CLARITY, META, TIKTOK, PINTEREST, SNAP, LINKEDIN, X, REDDIT, GOOGLE_ADS, MICROSOFT_ADS, HOTJAR, MIXPANEL, AMPLITUDE, SEGMENT, KLAVIYO, SIMPLE_ANALYTICS, DIDOMI, COOKIEYES, OSANO, AXEPTIO] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **idempotencyKey** | **kotlin.String**| A unique key per action (a UUID). A retry with the same key returns the first response (header &#x60;idempotent-replayed: true&#x60;) instead of running again; with a different request, a 409. Kept 24 hours. | [optional] |

### Return type

[**kotlin.Any**](kotlin.Any.md)

### Authorization


Configure personalKey:
    ApiClient.accessToken = ""
Configure atlas:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a id="pixelsList"></a>
# **pixelsList**
> PagesList200Response pixelsList()

Tracking pixels on the main page, and the providers that can be added.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = PixelsApi()
try {
    val result : PagesList200Response = apiInstance.pixelsList()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling PixelsApi#pixelsList")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling PixelsApi#pixelsList")
    e.printStackTrace()
}
```

### Parameters
This endpoint does not need any parameter.

### Return type

[**PagesList200Response**](PagesList200Response.md)

### Authorization


Configure personalKey:
    ApiClient.accessToken = ""
Configure atlas:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a id="pixelsSet"></a>
# **pixelsSet**
> kotlin.Any pixelsSet(provider, pixelsSetRequest, idempotencyKey)

Add or change a provider’s pixel id (paid plans). An empty id removes it.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = PixelsApi()
val provider : kotlin.String = provider_example // kotlin.String | 
val pixelsSetRequest : PixelsSetRequest =  // PixelsSetRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.pixelsSet(provider, pixelsSetRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling PixelsApi#pixelsSet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling PixelsApi#pixelsSet")
    e.printStackTrace()
}
```

### Parameters
| **provider** | **kotlin.String**|  | [enum: COOKIEMUNCH, COOKIEBOT, ONETRUST, USERCENTRICS, TERMLY, IUBENDA, LUCIDA, GA4, GTM, PLAUSIBLE, FATHOM, UMAMI, POSTHOG, DATADOG, MATOMO, CLARITY, META, TIKTOK, PINTEREST, SNAP, LINKEDIN, X, REDDIT, GOOGLE_ADS, MICROSOFT_ADS, HOTJAR, MIXPANEL, AMPLITUDE, SEGMENT, KLAVIYO, SIMPLE_ANALYTICS, DIDOMI, COOKIEYES, OSANO, AXEPTIO] |
| **pixelsSetRequest** | [**PixelsSetRequest**](PixelsSetRequest.md)|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **idempotencyKey** | **kotlin.String**| A unique key per action (a UUID). A retry with the same key returns the first response (header &#x60;idempotent-replayed: true&#x60;) instead of running again; with a different request, a 409. Kept 24 hours. | [optional] |

### Return type

[**kotlin.Any**](kotlin.Any.md)

### Authorization


Configure personalKey:
    ApiClient.accessToken = ""
Configure atlas:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

