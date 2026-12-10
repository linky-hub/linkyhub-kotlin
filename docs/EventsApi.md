# EventsApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**eventsCancel**](EventsApi.md#eventsCancel) | **POST** /events/{eventId}/cancel | Mark an event cancelled. Use this instead of delete once people have registered. |
| [**eventsCreate**](EventsApi.md#eventsCreate) | **POST** /events | Create an event. Drafts are private until published. |
| [**eventsDelete**](EventsApi.md#eventsDelete) | **DELETE** /events/{eventId} | Delete an event. |
| [**eventsGet**](EventsApi.md#eventsGet) | **GET** /events/{eventId} | One event. |
| [**eventsList**](EventsApi.md#eventsList) | **GET** /events | Events with dates, capacity and how many registered. |
| [**eventsRegistrations**](EventsApi.md#eventsRegistrations) | **GET** /events/{eventId}/registrations | Who registered for an event, and who has been checked in. |
| [**eventsStatus**](EventsApi.md#eventsStatus) | **PUT** /events/{eventId}/status | Publish, go live, end or cancel an event, without resending its details. |
| [**eventsUpdate**](EventsApi.md#eventsUpdate) | **PUT** /events/{eventId} | Replace an event’s details. Registrants see the change immediately. |


<a id="eventsCancel"></a>
# **eventsCancel**
> kotlin.Any eventsCancel(eventId)

Mark an event cancelled. Use this instead of delete once people have registered.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = EventsApi()
val eventId : kotlin.String = eventId_example // kotlin.String | 
try {
    val result : kotlin.Any = apiInstance.eventsCancel(eventId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling EventsApi#eventsCancel")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling EventsApi#eventsCancel")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **eventId** | **kotlin.String**|  | |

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

<a id="eventsCreate"></a>
# **eventsCreate**
> kotlin.Any eventsCreate(eventsCreateRequest)

Create an event. Drafts are private until published.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = EventsApi()
val eventsCreateRequest : EventsCreateRequest =  // EventsCreateRequest | 
try {
    val result : kotlin.Any = apiInstance.eventsCreate(eventsCreateRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling EventsApi#eventsCreate")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling EventsApi#eventsCreate")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **eventsCreateRequest** | [**EventsCreateRequest**](EventsCreateRequest.md)|  | |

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

<a id="eventsDelete"></a>
# **eventsDelete**
> kotlin.Any eventsDelete(eventId)

Delete an event.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = EventsApi()
val eventId : kotlin.String = eventId_example // kotlin.String | 
try {
    val result : kotlin.Any = apiInstance.eventsDelete(eventId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling EventsApi#eventsDelete")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling EventsApi#eventsDelete")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **eventId** | **kotlin.String**|  | |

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

<a id="eventsGet"></a>
# **eventsGet**
> kotlin.Any eventsGet(eventId)

One event.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = EventsApi()
val eventId : kotlin.String = eventId_example // kotlin.String | 
try {
    val result : kotlin.Any = apiInstance.eventsGet(eventId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling EventsApi#eventsGet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling EventsApi#eventsGet")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **eventId** | **kotlin.String**|  | |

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

<a id="eventsList"></a>
# **eventsList**
> PagesList200Response eventsList()

Events with dates, capacity and how many registered.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = EventsApi()
try {
    val result : PagesList200Response = apiInstance.eventsList()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling EventsApi#eventsList")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling EventsApi#eventsList")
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

<a id="eventsRegistrations"></a>
# **eventsRegistrations**
> kotlin.Any eventsRegistrations(eventId)

Who registered for an event, and who has been checked in.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = EventsApi()
val eventId : kotlin.String = eventId_example // kotlin.String | 
try {
    val result : kotlin.Any = apiInstance.eventsRegistrations(eventId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling EventsApi#eventsRegistrations")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling EventsApi#eventsRegistrations")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **eventId** | **kotlin.String**|  | |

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

<a id="eventsStatus"></a>
# **eventsStatus**
> kotlin.Any eventsStatus(eventId, eventsStatusRequest)

Publish, go live, end or cancel an event, without resending its details.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = EventsApi()
val eventId : kotlin.String = eventId_example // kotlin.String | 
val eventsStatusRequest : EventsStatusRequest =  // EventsStatusRequest | 
try {
    val result : kotlin.Any = apiInstance.eventsStatus(eventId, eventsStatusRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling EventsApi#eventsStatus")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling EventsApi#eventsStatus")
    e.printStackTrace()
}
```

### Parameters
| **eventId** | **kotlin.String**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **eventsStatusRequest** | [**EventsStatusRequest**](EventsStatusRequest.md)|  | |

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

<a id="eventsUpdate"></a>
# **eventsUpdate**
> kotlin.Any eventsUpdate(eventId, eventsCreateRequest)

Replace an event’s details. Registrants see the change immediately.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = EventsApi()
val eventId : kotlin.String = eventId_example // kotlin.String | 
val eventsCreateRequest : EventsCreateRequest =  // EventsCreateRequest | 
try {
    val result : kotlin.Any = apiInstance.eventsUpdate(eventId, eventsCreateRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling EventsApi#eventsUpdate")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling EventsApi#eventsUpdate")
    e.printStackTrace()
}
```

### Parameters
| **eventId** | **kotlin.String**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **eventsCreateRequest** | [**EventsCreateRequest**](EventsCreateRequest.md)|  | |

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

