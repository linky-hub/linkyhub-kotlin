# ShopifyApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**shopifyConnect**](ShopifyApi.md#shopifyConnect) | **PUT** /shopify | Connect a Shopify store with a custom app’s Admin API token (paid plans), then call shopify.sync. |
| [**shopifyDisconnect**](ShopifyApi.md#shopifyDisconnect) | **DELETE** /shopify | Disconnect Shopify and delete the products it created. |
| [**shopifyGet**](ShopifyApi.md#shopifyGet) | **GET** /shopify | The connected Shopify store, if any, and how its last sync went. Never the token. |
| [**shopifySync**](ShopifyApi.md#shopifySync) | **POST** /shopify/sync | Pull the Shopify store’s products in, updating ones already synced. |


<a id="shopifyConnect"></a>
# **shopifyConnect**
> kotlin.Any shopifyConnect(shopifyConnectRequest, idempotencyKey)

Connect a Shopify store with a custom app’s Admin API token (paid plans), then call shopify.sync.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = ShopifyApi()
val shopifyConnectRequest : ShopifyConnectRequest =  // ShopifyConnectRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.shopifyConnect(shopifyConnectRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ShopifyApi#shopifyConnect")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ShopifyApi#shopifyConnect")
    e.printStackTrace()
}
```

### Parameters
| **shopifyConnectRequest** | [**ShopifyConnectRequest**](ShopifyConnectRequest.md)|  | |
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

<a id="shopifyDisconnect"></a>
# **shopifyDisconnect**
> kotlin.Any shopifyDisconnect(idempotencyKey)

Disconnect Shopify and delete the products it created.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = ShopifyApi()
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.shopifyDisconnect(idempotencyKey)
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
> kotlin.Any shopifySync(idempotencyKey)

Pull the Shopify store’s products in, updating ones already synced.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = ShopifyApi()
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.shopifySync(idempotencyKey)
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

