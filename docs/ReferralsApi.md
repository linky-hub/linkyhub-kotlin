# ReferralsApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**referralsGet**](ReferralsApi.md#referralsGet) | **GET** /referrals | The creator’s own link for referring other creators to Linky Hub, with clicks and sign-ups. |


<a id="referralsGet"></a>
# **referralsGet**
> kotlin.Any referralsGet()

The creator’s own link for referring other creators to Linky Hub, with clicks and sign-ups.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = ReferralsApi()
try {
    val result : kotlin.Any = apiInstance.referralsGet()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ReferralsApi#referralsGet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ReferralsApi#referralsGet")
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

