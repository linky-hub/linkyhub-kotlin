# BroadcastsApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**broadcastsCancel**](BroadcastsApi.md#broadcastsCancel) | **POST** /broadcasts/{broadcastId}/cancel | Stop a broadcast that has not started going out. |
| [**broadcastsCreate**](BroadcastsApi.md#broadcastsCreate) | **POST** /broadcasts | Draft an email to the creator’s subscribers. Nothing is sent until it is scheduled. |
| [**broadcastsGet**](BroadcastsApi.md#broadcastsGet) | **GET** /broadcasts/{broadcastId} | One email broadcast with its message and delivery counts. |
| [**broadcastsList**](BroadcastsApi.md#broadcastsList) | **GET** /broadcasts | Email broadcasts, newest first, with delivery counts. |
| [**broadcastsSchedule**](BroadcastsApi.md#broadcastsSchedule) | **POST** /broadcasts/{broadcastId}/schedule | Send a broadcast now, or at a time. It goes to every subscribed address. |
| [**broadcastsTest**](BroadcastsApi.md#broadcastsTest) | **POST** /broadcasts/{broadcastId}/test | Email a broadcast to the creator’s own address only, marked as a test. |
| [**broadcastsUpdate**](BroadcastsApi.md#broadcastsUpdate) | **PATCH** /broadcasts/{broadcastId} | Rewrite a draft broadcast. Cancel a scheduled one first, as the dashboard does. |


<a id="broadcastsCancel"></a>
# **broadcastsCancel**
> kotlin.Any broadcastsCancel(broadcastId)

Stop a broadcast that has not started going out.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = BroadcastsApi()
val broadcastId : kotlin.String = broadcastId_example // kotlin.String | 
try {
    val result : kotlin.Any = apiInstance.broadcastsCancel(broadcastId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling BroadcastsApi#broadcastsCancel")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling BroadcastsApi#broadcastsCancel")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **broadcastId** | **kotlin.String**|  | |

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

<a id="broadcastsCreate"></a>
# **broadcastsCreate**
> kotlin.Any broadcastsCreate(broadcastsCreateRequest)

Draft an email to the creator’s subscribers. Nothing is sent until it is scheduled.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = BroadcastsApi()
val broadcastsCreateRequest : BroadcastsCreateRequest =  // BroadcastsCreateRequest | 
try {
    val result : kotlin.Any = apiInstance.broadcastsCreate(broadcastsCreateRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling BroadcastsApi#broadcastsCreate")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling BroadcastsApi#broadcastsCreate")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **broadcastsCreateRequest** | [**BroadcastsCreateRequest**](BroadcastsCreateRequest.md)|  | |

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

<a id="broadcastsGet"></a>
# **broadcastsGet**
> kotlin.Any broadcastsGet(broadcastId)

One email broadcast with its message and delivery counts.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = BroadcastsApi()
val broadcastId : kotlin.String = broadcastId_example // kotlin.String | 
try {
    val result : kotlin.Any = apiInstance.broadcastsGet(broadcastId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling BroadcastsApi#broadcastsGet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling BroadcastsApi#broadcastsGet")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **broadcastId** | **kotlin.String**|  | |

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

<a id="broadcastsList"></a>
# **broadcastsList**
> PagesList200Response broadcastsList()

Email broadcasts, newest first, with delivery counts.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = BroadcastsApi()
try {
    val result : PagesList200Response = apiInstance.broadcastsList()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling BroadcastsApi#broadcastsList")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling BroadcastsApi#broadcastsList")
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

<a id="broadcastsSchedule"></a>
# **broadcastsSchedule**
> kotlin.Any broadcastsSchedule(broadcastId, broadcastsScheduleRequest)

Send a broadcast now, or at a time. It goes to every subscribed address.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = BroadcastsApi()
val broadcastId : kotlin.String = broadcastId_example // kotlin.String | 
val broadcastsScheduleRequest : BroadcastsScheduleRequest =  // BroadcastsScheduleRequest | 
try {
    val result : kotlin.Any = apiInstance.broadcastsSchedule(broadcastId, broadcastsScheduleRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling BroadcastsApi#broadcastsSchedule")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling BroadcastsApi#broadcastsSchedule")
    e.printStackTrace()
}
```

### Parameters
| **broadcastId** | **kotlin.String**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **broadcastsScheduleRequest** | [**BroadcastsScheduleRequest**](BroadcastsScheduleRequest.md)|  | |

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

<a id="broadcastsTest"></a>
# **broadcastsTest**
> kotlin.Any broadcastsTest(broadcastId)

Email a broadcast to the creator’s own address only, marked as a test.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = BroadcastsApi()
val broadcastId : kotlin.String = broadcastId_example // kotlin.String | 
try {
    val result : kotlin.Any = apiInstance.broadcastsTest(broadcastId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling BroadcastsApi#broadcastsTest")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling BroadcastsApi#broadcastsTest")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **broadcastId** | **kotlin.String**|  | |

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

<a id="broadcastsUpdate"></a>
# **broadcastsUpdate**
> kotlin.Any broadcastsUpdate(broadcastId, broadcastsUpdateRequest)

Rewrite a draft broadcast. Cancel a scheduled one first, as the dashboard does.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = BroadcastsApi()
val broadcastId : kotlin.String = broadcastId_example // kotlin.String | 
val broadcastsUpdateRequest : BroadcastsUpdateRequest =  // BroadcastsUpdateRequest | 
try {
    val result : kotlin.Any = apiInstance.broadcastsUpdate(broadcastId, broadcastsUpdateRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling BroadcastsApi#broadcastsUpdate")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling BroadcastsApi#broadcastsUpdate")
    e.printStackTrace()
}
```

### Parameters
| **broadcastId** | **kotlin.String**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **broadcastsUpdateRequest** | [**BroadcastsUpdateRequest**](BroadcastsUpdateRequest.md)|  | |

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

