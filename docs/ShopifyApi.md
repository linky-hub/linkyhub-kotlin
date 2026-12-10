# ShopifyApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**shopifyDisconnect**](ShopifyApi.md#shopifyDisconnect) | **DELETE** /shopify | Disconnect Shopify and delete the products it created. |
| [**shopifyGet**](ShopifyApi.md#shopifyGet) | **GET** /shopify | The connected Shopify store, if any, and how its last sync went. Never the token. |
| [**shopifySync**](ShopifyApi.md#shopifySync) | **POST** /shopify/sync | Pull the Shopify store’s products in, updating ones already synced. |


<a id="shopifyDisconnect"></a>
# **shopifyDisconnect**
> kotlin.Any shopifyDisconnect()

Disconnect Shopify and delete the products it created.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = ShopifyApi()
try {
    val result : kotlin.Any = apiInstance.shopifyDisconnect()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ShopifyApi#shopifyDisconnect")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ShopifyApi#shopifyDisconnect")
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

<a id="shopifyGet"></a>
# **shopifyGet**
> kotlin.Any shopifyGet()

The connected Shopify store, if any, and how its last sync went. Never the token.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = ShopifyApi()
try {
    val result : kotlin.Any = apiInstance.shopifyGet()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ShopifyApi#shopifyGet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ShopifyApi#shopifyGet")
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

<a id="shopifySync"></a>
# **shopifySync**
> kotlin.Any shopifySync()

Pull the Shopify store’s products in, updating ones already synced.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = ShopifyApi()
try {
    val result : kotlin.Any = apiInstance.shopifySync()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ShopifyApi#shopifySync")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ShopifyApi#shopifySync")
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

