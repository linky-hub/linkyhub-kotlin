# ApiKeysApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**apiKeysList**](ApiKeysApi.md#apiKeysList) | **GET** /api-keys | The creator’s live personal API keys, never their secrets. Creating keys stays in the dashboard. |
| [**apiKeysRevoke**](ApiKeysApi.md#apiKeysRevoke) | **DELETE** /api-keys/{keyId} | Revoke a personal API key, including the one making the call. |


<a id="apiKeysList"></a>
# **apiKeysList**
> PagesList200Response apiKeysList()

The creator’s live personal API keys, never their secrets. Creating keys stays in the dashboard.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = ApiKeysApi()
try {
    val result : PagesList200Response = apiInstance.apiKeysList()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ApiKeysApi#apiKeysList")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ApiKeysApi#apiKeysList")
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

<a id="apiKeysRevoke"></a>
# **apiKeysRevoke**
> kotlin.Any apiKeysRevoke(keyId, idempotencyKey)

Revoke a personal API key, including the one making the call.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = ApiKeysApi()
val keyId : kotlin.String = keyId_example // kotlin.String | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.apiKeysRevoke(keyId, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ApiKeysApi#apiKeysRevoke")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ApiKeysApi#apiKeysRevoke")
    e.printStackTrace()
}
```

### Parameters
| **keyId** | **kotlin.String**|  | |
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

