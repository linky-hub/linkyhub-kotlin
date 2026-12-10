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
> kotlin.Any variantsCreate(productId, productsCreateRequestVariantsInner)

Add a size, colour or other option. Buyers must then pick one at checkout.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = VariantsApi()
val productId : kotlin.String = productId_example // kotlin.String | 
val productsCreateRequestVariantsInner : ProductsCreateRequestVariantsInner =  // ProductsCreateRequestVariantsInner | 
try {
    val result : kotlin.Any = apiInstance.variantsCreate(productId, productsCreateRequestVariantsInner)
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
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **productsCreateRequestVariantsInner** | [**ProductsCreateRequestVariantsInner**](ProductsCreateRequestVariantsInner.md)|  | |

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
> kotlin.Any variantsDelete(variantId)

Delete a variant. Past orders keep their amounts.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = VariantsApi()
val variantId : kotlin.String = variantId_example // kotlin.String | 
try {
    val result : kotlin.Any = apiInstance.variantsDelete(variantId)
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
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **variantId** | **kotlin.String**|  | |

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
> kotlin.Any variantsInventory(variantId, inventorySetRequest)

Set one variant’s stock; null means untracked.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = VariantsApi()
val variantId : kotlin.String = variantId_example // kotlin.String | 
val inventorySetRequest : InventorySetRequest =  // InventorySetRequest | 
try {
    val result : kotlin.Any = apiInstance.variantsInventory(variantId, inventorySetRequest)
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
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **inventorySetRequest** | [**InventorySetRequest**](InventorySetRequest.md)|  | |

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
> kotlin.Any variantsUpdate(variantId, variantsUpdateRequest)

Change a variant’s name, SKU, price, stock, order or availability.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = VariantsApi()
val variantId : kotlin.String = variantId_example // kotlin.String | 
val variantsUpdateRequest : VariantsUpdateRequest =  // VariantsUpdateRequest | 
try {
    val result : kotlin.Any = apiInstance.variantsUpdate(variantId, variantsUpdateRequest)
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
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **variantsUpdateRequest** | [**VariantsUpdateRequest**](VariantsUpdateRequest.md)|  | |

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

