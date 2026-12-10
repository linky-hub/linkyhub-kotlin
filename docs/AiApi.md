# AiApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**aiBio**](AiApi.md#aiBio) | **POST** /ai/bio | Draft bios, calls to action and improvements. Nothing is saved; apply a bio with profile.update. |
| [**aiOptimize**](AiApi.md#aiOptimize) | **POST** /ai/optimize | Review the creator’s page and suggest improvements. Nothing is changed. |


<a id="aiBio"></a>
# **aiBio**
> kotlin.Any aiBio(aiBioRequest)

Draft bios, calls to action and improvements. Nothing is saved; apply a bio with profile.update.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = AiApi()
val aiBioRequest : AiBioRequest =  // AiBioRequest | 
try {
    val result : kotlin.Any = apiInstance.aiBio(aiBioRequest)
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
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **aiBioRequest** | [**AiBioRequest**](AiBioRequest.md)|  | |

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
> kotlin.Any aiOptimize()

Review the creator’s page and suggest improvements. Nothing is changed.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = AiApi()
try {
    val result : kotlin.Any = apiInstance.aiOptimize()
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
This endpoint does not need any parameter.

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

