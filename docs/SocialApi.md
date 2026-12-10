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
> kotlin.Any socialConnect(socialConnectRequest)

Connect a public profile by handle. It is synced once straight away; a handle that never resolves is refused.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = SocialApi()
val socialConnectRequest : SocialConnectRequest =  // SocialConnectRequest | 
try {
    val result : kotlin.Any = apiInstance.socialConnect(socialConnectRequest)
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
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **socialConnectRequest** | [**SocialConnectRequest**](SocialConnectRequest.md)|  | |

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
> kotlin.Any socialDisconnect(accountId)

Remove a connected account and its synced posts.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = SocialApi()
val accountId : kotlin.String = accountId_example // kotlin.String | 
try {
    val result : kotlin.Any = apiInstance.socialDisconnect(accountId)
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
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **accountId** | **kotlin.String**|  | |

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
> kotlin.Any socialSync(accountId)

Refresh a connected account now. It also refreshes hourly on its own.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = SocialApi()
val accountId : kotlin.String = accountId_example // kotlin.String | 
try {
    val result : kotlin.Any = apiInstance.socialSync(accountId)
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
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **accountId** | **kotlin.String**|  | |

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

