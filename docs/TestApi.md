# TestApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**testOrdersCreate**](TestApi.md#testOrdersCreate) | **POST** /test/orders | Test mode: create a PAID order flagged test:true on the creator’s product and fire order.paid. Only for an app in development acting for its owner, or a personal API key. No money moves, the buyer is never emailed, and test orders are left out of earnings, analytics, payouts and salesCount. |
| [**testOrdersRefund**](TestApi.md#testOrdersRefund) | **POST** /test/orders/{orderId}/refunds | Refund a test order in full or in part. Nothing goes through Stripe; the order is marked refunded and order.refunded fires. Idempotency-Key is optional here. Real orders use POST /orders/{orderId}/refunds. |


<a id="testOrdersCreate"></a>
# **testOrdersCreate**
> kotlin.Any testOrdersCreate(testOrdersCreateRequest, idempotencyKey)

Test mode: create a PAID order flagged test:true on the creator’s product and fire order.paid. Only for an app in development acting for its owner, or a personal API key. No money moves, the buyer is never emailed, and test orders are left out of earnings, analytics, payouts and salesCount.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = TestApi()
val testOrdersCreateRequest : TestOrdersCreateRequest =  // TestOrdersCreateRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.testOrdersCreate(testOrdersCreateRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling TestApi#testOrdersCreate")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling TestApi#testOrdersCreate")
    e.printStackTrace()
}
```

### Parameters
| **testOrdersCreateRequest** | [**TestOrdersCreateRequest**](TestOrdersCreateRequest.md)|  | |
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

<a id="testOrdersRefund"></a>
# **testOrdersRefund**
> kotlin.Any testOrdersRefund(orderId, ordersRefundRequest, idempotencyKey)

Refund a test order in full or in part. Nothing goes through Stripe; the order is marked refunded and order.refunded fires. Idempotency-Key is optional here. Real orders use POST /orders/{orderId}/refunds.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = TestApi()
val orderId : kotlin.String = orderId_example // kotlin.String | 
val ordersRefundRequest : OrdersRefundRequest =  // OrdersRefundRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.testOrdersRefund(orderId, ordersRefundRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling TestApi#testOrdersRefund")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling TestApi#testOrdersRefund")
    e.printStackTrace()
}
```

### Parameters
| **orderId** | **kotlin.String**|  | |
| **ordersRefundRequest** | [**OrdersRefundRequest**](OrdersRefundRequest.md)|  | |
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

