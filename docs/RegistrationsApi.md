# RegistrationsApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**registrationsAttendance**](RegistrationsApi.md#registrationsAttendance) | **PUT** /registrations/{registrationId}/attendance | Check someone in at the door, or undo it. |


<a id="registrationsAttendance"></a>
# **registrationsAttendance**
> kotlin.Any registrationsAttendance(registrationId, registrationsAttendanceRequest)

Check someone in at the door, or undo it.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = RegistrationsApi()
val registrationId : kotlin.String = registrationId_example // kotlin.String | 
val registrationsAttendanceRequest : RegistrationsAttendanceRequest =  // RegistrationsAttendanceRequest | 
try {
    val result : kotlin.Any = apiInstance.registrationsAttendance(registrationId, registrationsAttendanceRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling RegistrationsApi#registrationsAttendance")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling RegistrationsApi#registrationsAttendance")
    e.printStackTrace()
}
```

### Parameters
| **registrationId** | **kotlin.String**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **registrationsAttendanceRequest** | [**RegistrationsAttendanceRequest**](RegistrationsAttendanceRequest.md)|  | |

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

