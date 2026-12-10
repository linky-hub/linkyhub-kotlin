# PayoutsApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**payoutsGet**](PayoutsApi.md#payoutsGet) | **GET** /payouts | Whether the creator can take payments, and through what. Read only, always. |
| [**payoutsRefresh**](PayoutsApi.md#payoutsRefresh) | **POST** /payouts/refresh | Re-read payout status from Stripe and PayPal, then read it with payouts.get. Changes nothing else. |


<a id="payoutsGet"></a>
# **payoutsGet**
> kotlin.Any payoutsGet()

Whether the creator can take payments, and through what. Read only, always.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = PayoutsApi()
try {
    val result : kotlin.Any = apiInstance.payoutsGet()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling PayoutsApi#payoutsGet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling PayoutsApi#payoutsGet")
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

<a id="payoutsRefresh"></a>
# **payoutsRefresh**
> kotlin.Any payoutsRefresh()

Re-read payout status from Stripe and PayPal, then read it with payouts.get. Changes nothing else.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = PayoutsApi()
try {
    val result : kotlin.Any = apiInstance.payoutsRefresh()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling PayoutsApi#payoutsRefresh")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling PayoutsApi#payoutsRefresh")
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

