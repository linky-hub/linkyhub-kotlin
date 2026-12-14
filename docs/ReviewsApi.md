# ReviewsApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**reviewsList**](ReviewsApi.md#reviewsList) | **GET** /reviews | Buyer reviews, newest first (100 at most). approved&#x3D;false lists those waiting for moderation. |
| [**reviewsModerate**](ReviewsApi.md#reviewsModerate) | **POST** /reviews/{reviewId} | Approve (shown on the product) or hide a review; delete removes it. |


<a id="reviewsList"></a>
# **reviewsList**
> PagesList200Response reviewsList(approved, productId)

Buyer reviews, newest first (100 at most). approved&#x3D;false lists those waiting for moderation.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = ReviewsApi()
val approved : kotlin.String = approved_example // kotlin.String | 
val productId : kotlin.String = productId_example // kotlin.String | 
try {
    val result : PagesList200Response = apiInstance.reviewsList(approved, productId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ReviewsApi#reviewsList")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ReviewsApi#reviewsList")
    e.printStackTrace()
}
```

### Parameters
| **approved** | **kotlin.String**|  | [optional] [enum: true, false] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **productId** | **kotlin.String**|  | [optional] |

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

<a id="reviewsModerate"></a>
# **reviewsModerate**
> kotlin.Any reviewsModerate(reviewId, reviewsModerateRequest, idempotencyKey)

Approve (shown on the product) or hide a review; delete removes it.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = ReviewsApi()
val reviewId : kotlin.String = reviewId_example // kotlin.String | 
val reviewsModerateRequest : ReviewsModerateRequest =  // ReviewsModerateRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.reviewsModerate(reviewId, reviewsModerateRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ReviewsApi#reviewsModerate")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ReviewsApi#reviewsModerate")
    e.printStackTrace()
}
```

### Parameters
| **reviewId** | **kotlin.String**|  | |
| **reviewsModerateRequest** | [**ReviewsModerateRequest**](ReviewsModerateRequest.md)|  | |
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

