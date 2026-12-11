# VariantsApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**variantsCreate**](VariantsApi.md#variantsCreate) | **POST** /products/{productId}/variants | Add a size, colour or other option. Buyers must then pick one at checkout. |
| [**variantsDelete**](VariantsApi.md#variantsDelete) | **DELETE** /variants/{variantId} | Delete a variant. Past orders keep their amounts. |
| [**variantsInventory**](VariantsApi.md#variantsInventory) | **PUT** /variants/{variantId}/inventory | Set one variant’s stock; null means untracked. |
| [**variantsUpdate**](VariantsApi.md#variantsUpdate) | **PATCH** /variants/{variantId} | Change a variant’s name, SKU, price, stock, order or availability. |


<a id="variantsCreate"></a>
# **variantsCreate**
> kotlin.Any variantsCreate(productId, productsCreateRequestVariantsInner, idempotencyKey)

Add a size, colour or other option. Buyers must then pick one at checkout.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = VariantsApi()
val productId : kotlin.String = productId_example // kotlin.String | 
val productsCreateRequestVariantsInner : ProductsCreateRequestVariantsInner =  // ProductsCreateRequestVariantsInner | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.variantsCreate(productId, productsCreateRequestVariantsInner, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling VariantsApi#variantsCreate")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling VariantsApi#variantsCreate")
    e.printStackTrace()
}
```

### Parameters
| **productId** | **kotlin.String**|  | |
| **productsCreateRequestVariantsInner** | [**ProductsCreateRequestVariantsInner**](ProductsCreateRequestVariantsInner.md)|  | |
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

<a id="variantsDelete"></a>
# **variantsDelete**
> kotlin.Any variantsDelete(variantId, idempotencyKey)

Delete a variant. Past orders keep their amounts.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = VariantsApi()
val variantId : kotlin.String = variantId_example // kotlin.String | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.variantsDelete(variantId, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling VariantsApi#variantsDelete")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling VariantsApi#variantsDelete")
    e.printStackTrace()
}
```

### Parameters
| **variantId** | **kotlin.String**|  | |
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

<a id="variantsInventory"></a>
# **variantsInventory**
> kotlin.Any variantsInventory(variantId, inventorySetRequest, idempotencyKey)

Set one variant’s stock; null means untracked.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = VariantsApi()
val variantId : kotlin.String = variantId_example // kotlin.String | 
val inventorySetRequest : InventorySetRequest =  // InventorySetRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.variantsInventory(variantId, inventorySetRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling VariantsApi#variantsInventory")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling VariantsApi#variantsInventory")
    e.printStackTrace()
}
```

### Parameters
| **variantId** | **kotlin.String**|  | |
| **inventorySetRequest** | [**InventorySetRequest**](InventorySetRequest.md)|  | |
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

<a id="variantsUpdate"></a>
# **variantsUpdate**
> kotlin.Any variantsUpdate(variantId, variantsUpdateRequest, idempotencyKey)

Change a variant’s name, SKU, price, stock, order or availability.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = VariantsApi()
val variantId : kotlin.String = variantId_example // kotlin.String | 
val variantsUpdateRequest : VariantsUpdateRequest =  // VariantsUpdateRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.variantsUpdate(variantId, variantsUpdateRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling VariantsApi#variantsUpdate")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling VariantsApi#variantsUpdate")
    e.printStackTrace()
}
```

### Parameters
| **variantId** | **kotlin.String**|  | |
| **variantsUpdateRequest** | [**VariantsUpdateRequest**](VariantsUpdateRequest.md)|  | |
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

