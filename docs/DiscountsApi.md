# DiscountsApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**discountsCreate**](DiscountsApi.md#discountsCreate) | **POST** /discounts | Create a code buyers enter at checkout. Live immediately; it costs the creator real money. |
| [**discountsDelete**](DiscountsApi.md#discountsDelete) | **DELETE** /discounts/{discountId} | Delete a code. Orders that used it keep their price. |
| [**discountsList**](DiscountsApi.md#discountsList) | **GET** /discounts | Discount codes, what they take off, and how often they were used. |
| [**discountsUpdate**](DiscountsApi.md#discountsUpdate) | **PATCH** /discounts/{discountId} | Switch a code on or off. |


<a id="discountsCreate"></a>
# **discountsCreate**
> kotlin.Any discountsCreate(discountsCreateRequest, idempotencyKey)

Create a code buyers enter at checkout. Live immediately; it costs the creator real money.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = DiscountsApi()
val discountsCreateRequest : DiscountsCreateRequest =  // DiscountsCreateRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.discountsCreate(discountsCreateRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DiscountsApi#discountsCreate")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DiscountsApi#discountsCreate")
    e.printStackTrace()
}
```

### Parameters
| **discountsCreateRequest** | [**DiscountsCreateRequest**](DiscountsCreateRequest.md)|  | |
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

<a id="discountsDelete"></a>
# **discountsDelete**
> kotlin.Any discountsDelete(discountId, idempotencyKey)

Delete a code. Orders that used it keep their price.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = DiscountsApi()
val discountId : kotlin.String = discountId_example // kotlin.String | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.discountsDelete(discountId, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DiscountsApi#discountsDelete")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DiscountsApi#discountsDelete")
    e.printStackTrace()
}
```

### Parameters
| **discountId** | **kotlin.String**|  | |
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

<a id="discountsList"></a>
# **discountsList**
> PagesList200Response discountsList()

Discount codes, what they take off, and how often they were used.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = DiscountsApi()
try {
    val result : PagesList200Response = apiInstance.discountsList()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DiscountsApi#discountsList")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DiscountsApi#discountsList")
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

<a id="discountsUpdate"></a>
# **discountsUpdate**
> kotlin.Any discountsUpdate(discountId, discountsUpdateRequest, idempotencyKey)

Switch a code on or off.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = DiscountsApi()
val discountId : kotlin.String = discountId_example // kotlin.String | 
val discountsUpdateRequest : DiscountsUpdateRequest =  // DiscountsUpdateRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.discountsUpdate(discountId, discountsUpdateRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DiscountsApi#discountsUpdate")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DiscountsApi#discountsUpdate")
    e.printStackTrace()
}
```

### Parameters
| **discountId** | **kotlin.String**|  | |
| **discountsUpdateRequest** | [**DiscountsUpdateRequest**](DiscountsUpdateRequest.md)|  | |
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

