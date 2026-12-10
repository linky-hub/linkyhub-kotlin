# PixelsApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**pixelsDelete**](PixelsApi.md#pixelsDelete) | **DELETE** /pixels/{provider} | Remove a provider’s pixel from the page. |
| [**pixelsList**](PixelsApi.md#pixelsList) | **GET** /pixels | Tracking pixels on the main page, and the providers that can be added. |
| [**pixelsSet**](PixelsApi.md#pixelsSet) | **PUT** /pixels/{provider} | Add or change a provider’s pixel id (paid plans). An empty id removes it. |


<a id="pixelsDelete"></a>
# **pixelsDelete**
> kotlin.Any pixelsDelete(provider)

Remove a provider’s pixel from the page.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = PixelsApi()
val provider : kotlin.String = provider_example // kotlin.String | 
try {
    val result : kotlin.Any = apiInstance.pixelsDelete(provider)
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
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **provider** | **kotlin.String**|  | [enum: META, GA4, TIKTOK, PINTEREST, SNAP, LINKEDIN] |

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
> kotlin.Any pixelsSet(provider, pixelsSetRequest)

Add or change a provider’s pixel id (paid plans). An empty id removes it.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = PixelsApi()
val provider : kotlin.String = provider_example // kotlin.String | 
val pixelsSetRequest : PixelsSetRequest =  // PixelsSetRequest | 
try {
    val result : kotlin.Any = apiInstance.pixelsSet(provider, pixelsSetRequest)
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
| **provider** | **kotlin.String**|  | [enum: META, GA4, TIKTOK, PINTEREST, SNAP, LINKEDIN] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **pixelsSetRequest** | [**PixelsSetRequest**](PixelsSetRequest.md)|  | |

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

