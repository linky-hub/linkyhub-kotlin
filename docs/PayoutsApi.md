# PayoutsApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**payoutsGet**](PayoutsApi.md#payoutsGet) | **GET** /payouts | Whether the creator can take payments, and through what. Read only, always. |
| [**payoutsPaypalDisconnect**](PayoutsApi.md#payoutsPaypalDisconnect) | **DELETE** /payouts/paypal | Stop taking PayPal payments. Personal API keys only. |
| [**payoutsPaypalOnboarding**](PayoutsApi.md#payoutsPaypalOnboarding) | **POST** /payouts/paypal/onboarding | A PayPal onboarding link to take PayPal payments. Open it in a browser. Personal API keys only. |
| [**payoutsRefresh**](PayoutsApi.md#payoutsRefresh) | **POST** /payouts/refresh | Re-read payout status from Stripe and PayPal, then read it with payouts.get. Changes nothing else. |
| [**payoutsStripeDashboard**](PayoutsApi.md#payoutsStripeDashboard) | **POST** /payouts/stripe/dashboard-link | A one-time sign-in link to the creator’s Stripe Express dashboard. Personal API keys only. |
| [**payoutsStripeOnboarding**](PayoutsApi.md#payoutsStripeOnboarding) | **POST** /payouts/stripe/onboarding | A one-time Stripe onboarding link to set up or finish card payouts. Open it in a browser. Personal API keys only. |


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

<a id="payoutsPaypalDisconnect"></a>
# **payoutsPaypalDisconnect**
> kotlin.Any payoutsPaypalDisconnect(idempotencyKey)

Stop taking PayPal payments. Personal API keys only.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = PayoutsApi()
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.payoutsPaypalDisconnect(idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling PayoutsApi#payoutsPaypalDisconnect")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling PayoutsApi#payoutsPaypalDisconnect")
    e.printStackTrace()
}
```

### Parameters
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

<a id="payoutsPaypalOnboarding"></a>
# **payoutsPaypalOnboarding**
> PayoutsStripeOnboarding200Response payoutsPaypalOnboarding(idempotencyKey)

A PayPal onboarding link to take PayPal payments. Open it in a browser. Personal API keys only.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = PayoutsApi()
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : PayoutsStripeOnboarding200Response = apiInstance.payoutsPaypalOnboarding(idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling PayoutsApi#payoutsPaypalOnboarding")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling PayoutsApi#payoutsPaypalOnboarding")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **idempotencyKey** | **kotlin.String**| A unique key per action (a UUID). A retry with the same key returns the first response (header &#x60;idempotent-replayed: true&#x60;) instead of running again; with a different request, a 409. Kept 24 hours. | [optional] |

### Return type

[**PayoutsStripeOnboarding200Response**](PayoutsStripeOnboarding200Response.md)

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
> kotlin.Any payoutsRefresh(idempotencyKey)

Re-read payout status from Stripe and PayPal, then read it with payouts.get. Changes nothing else.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = PayoutsApi()
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.payoutsRefresh(idempotencyKey)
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

<a id="payoutsStripeDashboard"></a>
# **payoutsStripeDashboard**
> PayoutsStripeOnboarding200Response payoutsStripeDashboard(idempotencyKey)

A one-time sign-in link to the creator’s Stripe Express dashboard. Personal API keys only.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = PayoutsApi()
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : PayoutsStripeOnboarding200Response = apiInstance.payoutsStripeDashboard(idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling PayoutsApi#payoutsStripeDashboard")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling PayoutsApi#payoutsStripeDashboard")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **idempotencyKey** | **kotlin.String**| A unique key per action (a UUID). A retry with the same key returns the first response (header &#x60;idempotent-replayed: true&#x60;) instead of running again; with a different request, a 409. Kept 24 hours. | [optional] |

### Return type

[**PayoutsStripeOnboarding200Response**](PayoutsStripeOnboarding200Response.md)

### Authorization


Configure personalKey:
    ApiClient.accessToken = ""
Configure atlas:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a id="payoutsStripeOnboarding"></a>
# **payoutsStripeOnboarding**
> PayoutsStripeOnboarding200Response payoutsStripeOnboarding(idempotencyKey)

A one-time Stripe onboarding link to set up or finish card payouts. Open it in a browser. Personal API keys only.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = PayoutsApi()
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : PayoutsStripeOnboarding200Response = apiInstance.payoutsStripeOnboarding(idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling PayoutsApi#payoutsStripeOnboarding")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling PayoutsApi#payoutsStripeOnboarding")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **idempotencyKey** | **kotlin.String**| A unique key per action (a UUID). A retry with the same key returns the first response (header &#x60;idempotent-replayed: true&#x60;) instead of running again; with a different request, a 409. Kept 24 hours. | [optional] |

### Return type

[**PayoutsStripeOnboarding200Response**](PayoutsStripeOnboarding200Response.md)

### Authorization


Configure personalKey:
    ApiClient.accessToken = ""
Configure atlas:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

