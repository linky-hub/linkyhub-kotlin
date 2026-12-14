# HooksApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**hooksList**](HooksApi.md#hooksList) | **GET** /hooks | Event subscriptions (REST hooks and Google Sheets) on this account. |
| [**hooksSubscribe**](HooksApi.md#hooksSubscribe) | **POST** /hooks | Subscribe an https URL to events; each delivery is a JSON POST signed with X-Linkyhub-Signature (sha256 HMAC of the body with the returned secret). Answer 410 to unsubscribe. Each event needs its read scope on the key. |
| [**hooksUnsubscribe**](HooksApi.md#hooksUnsubscribe) | **DELETE** /hooks/{hookId} | Remove an event subscription. |


<a id="hooksList"></a>
# **hooksList**
> PagesList200Response hooksList()

Event subscriptions (REST hooks and Google Sheets) on this account.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = HooksApi()
try {
    val result : PagesList200Response = apiInstance.hooksList()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling HooksApi#hooksList")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling HooksApi#hooksList")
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

<a id="hooksSubscribe"></a>
# **hooksSubscribe**
> kotlin.Any hooksSubscribe(hooksSubscribeRequest, idempotencyKey)

Subscribe an https URL to events; each delivery is a JSON POST signed with X-Linkyhub-Signature (sha256 HMAC of the body with the returned secret). Answer 410 to unsubscribe. Each event needs its read scope on the key.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = HooksApi()
val hooksSubscribeRequest : HooksSubscribeRequest =  // HooksSubscribeRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.hooksSubscribe(hooksSubscribeRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling HooksApi#hooksSubscribe")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling HooksApi#hooksSubscribe")
    e.printStackTrace()
}
```

### Parameters
| **hooksSubscribeRequest** | [**HooksSubscribeRequest**](HooksSubscribeRequest.md)|  | |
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

<a id="hooksUnsubscribe"></a>
# **hooksUnsubscribe**
> kotlin.Any hooksUnsubscribe(hookId, idempotencyKey)

Remove an event subscription.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = HooksApi()
val hookId : kotlin.String = hookId_example // kotlin.String | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.hooksUnsubscribe(hookId, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling HooksApi#hooksUnsubscribe")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling HooksApi#hooksUnsubscribe")
    e.printStackTrace()
}
```

### Parameters
| **hookId** | **kotlin.String**|  | |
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

