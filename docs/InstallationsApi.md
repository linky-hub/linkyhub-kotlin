# InstallationsApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**installationsDelete**](InstallationsApi.md#installationsDelete) | **DELETE** /installations/{appId} | Disconnect an app: its consent and every token it holds are revoked. Personal API keys only. |
| [**installationsList**](InstallationsApi.md#installationsList) | **GET** /installations | Apps the creator has connected. Personal API keys only. |


<a id="installationsDelete"></a>
# **installationsDelete**
> kotlin.Any installationsDelete(appId, idempotencyKey)

Disconnect an app: its consent and every token it holds are revoked. Personal API keys only.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = InstallationsApi()
val appId : kotlin.String = appId_example // kotlin.String | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.installationsDelete(appId, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling InstallationsApi#installationsDelete")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling InstallationsApi#installationsDelete")
    e.printStackTrace()
}
```

### Parameters
| **appId** | **kotlin.String**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **idempotencyKey** | **kotlin.String**| A unique key per action (a UUID). A retry with the same key returns the first response (header &#x60;idempotent-replayed: true&#x60;) instead of running again; with a different request, a 409. Kept 24 hours. | [optional] |

### Return type

[**kotlin.Any**](kotlin.Any.md)

### Authorization


Configure personalKey:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a id="installationsList"></a>
# **installationsList**
> PagesList200Response installationsList()

Apps the creator has connected. Personal API keys only.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = InstallationsApi()
try {
    val result : PagesList200Response = apiInstance.installationsList()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling InstallationsApi#installationsList")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling InstallationsApi#installationsList")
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

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

