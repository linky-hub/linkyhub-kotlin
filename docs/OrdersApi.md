# OrdersApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**ordersFulfil**](OrdersApi.md#ordersFulfil) | **POST** /orders/{orderId}/fulfil | Mark a paid order fulfilled (shipped), with optional tracking. Calling it again replaces the tracking. |
| [**ordersGet**](OrdersApi.md#ordersGet) | **GET** /orders/{orderId} | One order. Buyer details only with orders:read_customer. |
| [**ordersGrantDownloads**](OrdersApi.md#ordersGrantDownloads) | **POST** /orders/{orderId}/grant-downloads | Give a buyer more downloads and a fresh 30-day window. |
| [**ordersList**](OrdersApi.md#ordersList) | **GET** /orders | Sales, newest first. Buyer details only with orders:read_customer. Paginated. |
| [**ordersRefund**](OrdersApi.md#ordersRefund) | **POST** /orders/{orderId}/refunds | Refund an order in full or in part, on the creator’s own payment account. Requires an Idempotency-Key header; repeating it returns the first refund instead of refunding again. |
| [**ordersRefunds**](OrdersApi.md#ordersRefunds) | **GET** /orders/{orderId}/refunds | Refunds issued against an order. |
| [**ordersResendReceipt**](OrdersApi.md#ordersResendReceipt) | **POST** /orders/{orderId}/resend-receipt | Email the buyer their receipt again. |


<a id="ordersFulfil"></a>
# **ordersFulfil**
> kotlin.Any ordersFulfil(orderId, ordersFulfilRequest, idempotencyKey)

Mark a paid order fulfilled (shipped), with optional tracking. Calling it again replaces the tracking.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = OrdersApi()
val orderId : kotlin.String = orderId_example // kotlin.String | 
val ordersFulfilRequest : OrdersFulfilRequest =  // OrdersFulfilRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.ordersFulfil(orderId, ordersFulfilRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling OrdersApi#ordersFulfil")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling OrdersApi#ordersFulfil")
    e.printStackTrace()
}
```

### Parameters
| **orderId** | **kotlin.String**|  | |
| **ordersFulfilRequest** | [**OrdersFulfilRequest**](OrdersFulfilRequest.md)|  | |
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

<a id="ordersGet"></a>
# **ordersGet**
> kotlin.Any ordersGet(orderId)

One order. Buyer details only with orders:read_customer.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = OrdersApi()
val orderId : kotlin.String = orderId_example // kotlin.String | 
try {
    val result : kotlin.Any = apiInstance.ordersGet(orderId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling OrdersApi#ordersGet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling OrdersApi#ordersGet")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **orderId** | **kotlin.String**|  | |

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

<a id="ordersGrantDownloads"></a>
# **ordersGrantDownloads**
> kotlin.Any ordersGrantDownloads(orderId, ordersGrantDownloadsRequest, idempotencyKey)

Give a buyer more downloads and a fresh 30-day window.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = OrdersApi()
val orderId : kotlin.String = orderId_example // kotlin.String | 
val ordersGrantDownloadsRequest : OrdersGrantDownloadsRequest =  // OrdersGrantDownloadsRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.ordersGrantDownloads(orderId, ordersGrantDownloadsRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling OrdersApi#ordersGrantDownloads")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling OrdersApi#ordersGrantDownloads")
    e.printStackTrace()
}
```

### Parameters
| **orderId** | **kotlin.String**|  | |
| **ordersGrantDownloadsRequest** | [**OrdersGrantDownloadsRequest**](OrdersGrantDownloadsRequest.md)|  | |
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

<a id="ordersList"></a>
# **ordersList**
> PagesList200Response ordersList(status, productId, since, updatedSince, limit, cursor)

Sales, newest first. Buyer details only with orders:read_customer. Paginated.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = OrdersApi()
val status : kotlin.String = status_example // kotlin.String | 
val productId : kotlin.String = productId_example // kotlin.String | 
val since : java.time.OffsetDateTime = 2013-10-20T19:20:30+01:00 // java.time.OffsetDateTime | 
val updatedSince : java.time.OffsetDateTime = 2013-10-20T19:20:30+01:00 // java.time.OffsetDateTime | 
val limit : kotlin.Int = 56 // kotlin.Int | 
val cursor : kotlin.String = cursor_example // kotlin.String | 
try {
    val result : PagesList200Response = apiInstance.ordersList(status, productId, since, updatedSince, limit, cursor)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling OrdersApi#ordersList")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling OrdersApi#ordersList")
    e.printStackTrace()
}
```

### Parameters
| **status** | **kotlin.String**|  | [optional] [enum: PENDING, PAID, FULFILLED, REFUNDED, PARTIALLY_REFUNDED, FAILED, CANCELED] |
| **productId** | **kotlin.String**|  | [optional] |
| **since** | **java.time.OffsetDateTime**|  | [optional] |
| **updatedSince** | **java.time.OffsetDateTime**|  | [optional] |
| **limit** | **kotlin.Int**|  | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **cursor** | **kotlin.String**|  | [optional] |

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

<a id="ordersRefund"></a>
# **ordersRefund**
> kotlin.Any ordersRefund(orderId, idempotencyKey, ordersRefundRequest)

Refund an order in full or in part, on the creator’s own payment account. Requires an Idempotency-Key header; repeating it returns the first refund instead of refunding again.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = OrdersApi()
val orderId : kotlin.String = orderId_example // kotlin.String | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | 
val ordersRefundRequest : OrdersRefundRequest =  // OrdersRefundRequest | 
try {
    val result : kotlin.Any = apiInstance.ordersRefund(orderId, idempotencyKey, ordersRefundRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling OrdersApi#ordersRefund")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling OrdersApi#ordersRefund")
    e.printStackTrace()
}
```

### Parameters
| **orderId** | **kotlin.String**|  | |
| **idempotencyKey** | **kotlin.String**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **ordersRefundRequest** | [**OrdersRefundRequest**](OrdersRefundRequest.md)|  | |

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

<a id="ordersRefunds"></a>
# **ordersRefunds**
> kotlin.Any ordersRefunds(orderId)

Refunds issued against an order.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = OrdersApi()
val orderId : kotlin.String = orderId_example // kotlin.String | 
try {
    val result : kotlin.Any = apiInstance.ordersRefunds(orderId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling OrdersApi#ordersRefunds")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling OrdersApi#ordersRefunds")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **orderId** | **kotlin.String**|  | |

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

<a id="ordersResendReceipt"></a>
# **ordersResendReceipt**
> kotlin.Any ordersResendReceipt(orderId, idempotencyKey)

Email the buyer their receipt again.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = OrdersApi()
val orderId : kotlin.String = orderId_example // kotlin.String | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.ordersResendReceipt(orderId, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling OrdersApi#ordersResendReceipt")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling OrdersApi#ordersResendReceipt")
    e.printStackTrace()
}
```

### Parameters
| **orderId** | **kotlin.String**|  | |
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

