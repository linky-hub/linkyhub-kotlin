# BookingsApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**bookingsAvailabilityGet**](BookingsApi.md#bookingsAvailabilityGet) | **GET** /bookings/availability | The weekly windows booking blocks draw their slots from. |
| [**bookingsAvailabilitySet**](BookingsApi.md#bookingsAvailabilitySet) | **PUT** /bookings/availability | Replace the weekly availability. Minutes count from midnight in each rule’s time zone. |
| [**bookingsList**](BookingsApi.md#bookingsList) | **GET** /bookings | Upcoming and past bookings. Attendee details only with orders:read_customer. |


<a id="bookingsAvailabilityGet"></a>
# **bookingsAvailabilityGet**
> kotlin.Any bookingsAvailabilityGet()

The weekly windows booking blocks draw their slots from.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = BookingsApi()
try {
    val result : kotlin.Any = apiInstance.bookingsAvailabilityGet()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling BookingsApi#bookingsAvailabilityGet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling BookingsApi#bookingsAvailabilityGet")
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

<a id="bookingsAvailabilitySet"></a>
# **bookingsAvailabilitySet**
> kotlin.Any bookingsAvailabilitySet(bookingsAvailabilitySetRequest, idempotencyKey)

Replace the weekly availability. Minutes count from midnight in each rule’s time zone.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = BookingsApi()
val bookingsAvailabilitySetRequest : BookingsAvailabilitySetRequest =  // BookingsAvailabilitySetRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.bookingsAvailabilitySet(bookingsAvailabilitySetRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling BookingsApi#bookingsAvailabilitySet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling BookingsApi#bookingsAvailabilitySet")
    e.printStackTrace()
}
```

### Parameters
| **bookingsAvailabilitySetRequest** | [**BookingsAvailabilitySetRequest**](BookingsAvailabilitySetRequest.md)|  | |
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

<a id="bookingsList"></a>
# **bookingsList**
> PagesList200Response bookingsList(since)

Upcoming and past bookings. Attendee details only with orders:read_customer.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = BookingsApi()
val since : java.time.OffsetDateTime = 2013-10-20T19:20:30+01:00 // java.time.OffsetDateTime | 
try {
    val result : PagesList200Response = apiInstance.bookingsList(since)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling BookingsApi#bookingsList")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling BookingsApi#bookingsList")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **since** | **java.time.OffsetDateTime**|  | [optional] |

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

