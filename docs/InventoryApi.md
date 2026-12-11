# InventoryApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**inventorySet**](InventoryApi.md#inventorySet) | **PUT** /products/{productId}/inventory | Set a product’s stock. 0 marks it sold out; null means unlimited. |


<a id="inventorySet"></a>
# **inventorySet**
> kotlin.Any inventorySet(productId, inventorySetRequest, idempotencyKey)

Set a product’s stock. 0 marks it sold out; null means unlimited.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = InventoryApi()
val productId : kotlin.String = productId_example // kotlin.String | 
val inventorySetRequest : InventorySetRequest =  // InventorySetRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.inventorySet(productId, inventorySetRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling InventoryApi#inventorySet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling InventoryApi#inventorySet")
    e.printStackTrace()
}
```

### Parameters
| **productId** | **kotlin.String**|  | |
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

