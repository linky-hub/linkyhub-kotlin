# SocialApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**socialConnect**](SocialApi.md#socialConnect) | **POST** /social/accounts | Connect a public profile by handle. It is synced once straight away; a handle that never resolves is refused. |
| [**socialDisconnect**](SocialApi.md#socialDisconnect) | **DELETE** /social/accounts/{accountId} | Remove a connected account and its synced posts. |
| [**socialList**](SocialApi.md#socialList) | **GET** /social/accounts | Public profiles the creator has connected, with follower counts and sync state. |
| [**socialSync**](SocialApi.md#socialSync) | **POST** /social/accounts/{accountId}/sync | Refresh a connected account now. It also refreshes hourly on its own. |


<a id="socialConnect"></a>
# **socialConnect**
> kotlin.Any socialConnect(socialConnectRequest, idempotencyKey)

Connect a public profile by handle. It is synced once straight away; a handle that never resolves is refused.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = SocialApi()
val socialConnectRequest : SocialConnectRequest =  // SocialConnectRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.socialConnect(socialConnectRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling SocialApi#socialConnect")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SocialApi#socialConnect")
    e.printStackTrace()
}
```

### Parameters
| **socialConnectRequest** | [**SocialConnectRequest**](SocialConnectRequest.md)|  | |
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

<a id="socialDisconnect"></a>
# **socialDisconnect**
> kotlin.Any socialDisconnect(accountId, idempotencyKey)

Remove a connected account and its synced posts.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = SocialApi()
val accountId : kotlin.String = accountId_example // kotlin.String | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.socialDisconnect(accountId, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling SocialApi#socialDisconnect")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SocialApi#socialDisconnect")
    e.printStackTrace()
}
```

### Parameters
| **accountId** | **kotlin.String**|  | |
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

<a id="socialList"></a>
# **socialList**
> PagesList200Response socialList()

Public profiles the creator has connected, with follower counts and sync state.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = SocialApi()
try {
    val result : PagesList200Response = apiInstance.socialList()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling SocialApi#socialList")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SocialApi#socialList")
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

<a id="socialSync"></a>
# **socialSync**
> kotlin.Any socialSync(accountId, idempotencyKey)

Refresh a connected account now. It also refreshes hourly on its own.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = SocialApi()
val accountId : kotlin.String = accountId_example // kotlin.String | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.socialSync(accountId, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling SocialApi#socialSync")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SocialApi#socialSync")
    e.printStackTrace()
}
```

### Parameters
| **accountId** | **kotlin.String**|  | |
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

