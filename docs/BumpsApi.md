# BumpsApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**bumpsCreate**](BumpsApi.md#bumpsCreate) | **POST** /bumps | Offer one of the creator’s products as a checkout add-on. |
| [**bumpsDelete**](BumpsApi.md#bumpsDelete) | **DELETE** /bumps/{bumpId} | Delete an order bump. |
| [**bumpsList**](BumpsApi.md#bumpsList) | **GET** /bumps | Order bumps: discounted add-ons offered at checkout. |
| [**bumpsUpdate**](BumpsApi.md#bumpsUpdate) | **PATCH** /bumps/{bumpId} | Switch an order bump on or off. |


<a id="bumpsCreate"></a>
# **bumpsCreate**
> kotlin.Any bumpsCreate(bumpsCreateRequest, idempotencyKey)

Offer one of the creator’s products as a checkout add-on.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = BumpsApi()
val bumpsCreateRequest : BumpsCreateRequest =  // BumpsCreateRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.bumpsCreate(bumpsCreateRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling BumpsApi#bumpsCreate")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling BumpsApi#bumpsCreate")
    e.printStackTrace()
}
```

### Parameters
| **bumpsCreateRequest** | [**BumpsCreateRequest**](BumpsCreateRequest.md)|  | |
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

<a id="bumpsDelete"></a>
# **bumpsDelete**
> kotlin.Any bumpsDelete(bumpId, idempotencyKey)

Delete an order bump.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = BumpsApi()
val bumpId : kotlin.String = bumpId_example // kotlin.String | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.bumpsDelete(bumpId, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling BumpsApi#bumpsDelete")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling BumpsApi#bumpsDelete")
    e.printStackTrace()
}
```

### Parameters
| **bumpId** | **kotlin.String**|  | |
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

<a id="bumpsList"></a>
# **bumpsList**
> PagesList200Response bumpsList()

Order bumps: discounted add-ons offered at checkout.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = BumpsApi()
try {
    val result : PagesList200Response = apiInstance.bumpsList()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling BumpsApi#bumpsList")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling BumpsApi#bumpsList")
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

<a id="bumpsUpdate"></a>
# **bumpsUpdate**
> kotlin.Any bumpsUpdate(bumpId, discountsUpdateRequest, idempotencyKey)

Switch an order bump on or off.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = BumpsApi()
val bumpId : kotlin.String = bumpId_example // kotlin.String | 
val discountsUpdateRequest : DiscountsUpdateRequest =  // DiscountsUpdateRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.bumpsUpdate(bumpId, discountsUpdateRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling BumpsApi#bumpsUpdate")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling BumpsApi#bumpsUpdate")
    e.printStackTrace()
}
```

### Parameters
| **bumpId** | **kotlin.String**|  | |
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

