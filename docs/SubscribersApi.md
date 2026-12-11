# SubscribersApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**subscribersDelete**](SubscribersApi.md#subscribersDelete) | **DELETE** /subscribers/{subscriberId} | Remove someone from the email list. |
| [**subscribersExport**](SubscribersApi.md#subscribersExport) | **GET** /subscribers/export | The whole email list as CSV text, oldest first. Paid plans; three a day, shared with the dashboard. |
| [**subscribersList**](SubscribersApi.md#subscribersList) | **GET** /subscribers | Email subscribers, 50 a page, optionally searched by email or name. |


<a id="subscribersDelete"></a>
# **subscribersDelete**
> kotlin.Any subscribersDelete(subscriberId, idempotencyKey)

Remove someone from the email list.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = SubscribersApi()
val subscriberId : kotlin.String = subscriberId_example // kotlin.String | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.subscribersDelete(subscriberId, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling SubscribersApi#subscribersDelete")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SubscribersApi#subscribersDelete")
    e.printStackTrace()
}
```

### Parameters
| **subscriberId** | **kotlin.String**|  | |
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

<a id="subscribersExport"></a>
# **subscribersExport**
> kotlin.Any subscribersExport()

The whole email list as CSV text, oldest first. Paid plans; three a day, shared with the dashboard.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = SubscribersApi()
try {
    val result : kotlin.Any = apiInstance.subscribersExport()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling SubscribersApi#subscribersExport")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SubscribersApi#subscribersExport")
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

<a id="subscribersList"></a>
# **subscribersList**
> PagesList200Response subscribersList(page, search)

Email subscribers, 50 a page, optionally searched by email or name.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = SubscribersApi()
val page : kotlin.Int = 56 // kotlin.Int | 
val search : kotlin.String = search_example // kotlin.String | 
try {
    val result : PagesList200Response = apiInstance.subscribersList(page, search)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling SubscribersApi#subscribersList")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SubscribersApi#subscribersList")
    e.printStackTrace()
}
```

### Parameters
| **page** | **kotlin.Int**|  | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **search** | **kotlin.String**|  | [optional] |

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

