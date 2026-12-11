# AiApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**aiBio**](AiApi.md#aiBio) | **POST** /ai/bio | Draft bios, calls to action and improvements. Nothing is saved; apply a bio with profile.update. |
| [**aiOptimize**](AiApi.md#aiOptimize) | **POST** /ai/optimize | Review the creator’s page and suggest improvements. Nothing is changed. |


<a id="aiBio"></a>
# **aiBio**
> kotlin.Any aiBio(aiBioRequest, idempotencyKey)

Draft bios, calls to action and improvements. Nothing is saved; apply a bio with profile.update.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = AiApi()
val aiBioRequest : AiBioRequest =  // AiBioRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.aiBio(aiBioRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling AiApi#aiBio")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling AiApi#aiBio")
    e.printStackTrace()
}
```

### Parameters
| **aiBioRequest** | [**AiBioRequest**](AiBioRequest.md)|  | |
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

<a id="aiOptimize"></a>
# **aiOptimize**
> kotlin.Any aiOptimize(idempotencyKey)

Review the creator’s page and suggest improvements. Nothing is changed.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = AiApi()
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.aiOptimize(idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling AiApi#aiOptimize")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling AiApi#aiOptimize")
    e.printStackTrace()
}
```

### Parameters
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

