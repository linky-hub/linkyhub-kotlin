# ProductsApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**productsCreate**](ProductsApi.md#productsCreate) | **POST** /products | Create a product, and the block that sells it, with optional images and variants. Live immediately. An optional Idempotency-Key header makes a retry return the first product (kept 24 hours). |
| [**productsDelete**](ProductsApi.md#productsDelete) | **DELETE** /products/{productId} | Delete a product that has never sold, and its block. Sold products can only be deactivated. |
| [**productsFilesAdd**](ProductsApi.md#productsFilesAdd) | **POST** /products/{productId}/files | Attach a file buyers receive after paying (multipart, part \&quot;file\&quot;; ≤500 MB). |
| [**productsFilesDelete**](ProductsApi.md#productsFilesDelete) | **DELETE** /products/{productId}/files/{assetId} | Remove a delivered file. Buyers who already downloaded it keep their copy. |
| [**productsGet**](ProductsApi.md#productsGet) | **GET** /products/{productId} | One product in full, with its images and variants. |
| [**productsList**](ProductsApi.md#productsList) | **GET** /products | Products, newest first, with prices, images, variants, stock and sales. Paginated. |
| [**productsMakeCourse**](ProductsApi.md#productsMakeCourse) | **POST** /products/{productId}/course | Turn a product into a course, so buyers get its lessons. |
| [**productsUpdate**](ProductsApi.md#productsUpdate) | **PATCH** /products/{productId} | Change a product. Only the fields sent change; images replace the whole gallery. |


<a id="productsCreate"></a>
# **productsCreate**
> ProductsList200ResponseDataInner productsCreate(productsCreateRequest, idempotencyKey)

Create a product, and the block that sells it, with optional images and variants. Live immediately. An optional Idempotency-Key header makes a retry return the first product (kept 24 hours).

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = ProductsApi()
val productsCreateRequest : ProductsCreateRequest =  // ProductsCreateRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | Repeating it within 24 hours returns the first product; with a different body, a 409.
try {
    val result : ProductsList200ResponseDataInner = apiInstance.productsCreate(productsCreateRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ProductsApi#productsCreate")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ProductsApi#productsCreate")
    e.printStackTrace()
}
```

### Parameters
| **productsCreateRequest** | [**ProductsCreateRequest**](ProductsCreateRequest.md)|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **idempotencyKey** | **kotlin.String**| Repeating it within 24 hours returns the first product; with a different body, a 409. | [optional] |

### Return type

[**ProductsList200ResponseDataInner**](ProductsList200ResponseDataInner.md)

### Authorization


Configure personalKey:
    ApiClient.accessToken = ""
Configure atlas:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a id="productsDelete"></a>
# **productsDelete**
> kotlin.Any productsDelete(productId, idempotencyKey)

Delete a product that has never sold, and its block. Sold products can only be deactivated.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = ProductsApi()
val productId : kotlin.String = productId_example // kotlin.String | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.productsDelete(productId, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ProductsApi#productsDelete")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ProductsApi#productsDelete")
    e.printStackTrace()
}
```

### Parameters
| **productId** | **kotlin.String**|  | |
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

<a id="productsFilesAdd"></a>
# **productsFilesAdd**
> kotlin.Any productsFilesAdd(productId, file, idempotencyKey)

Attach a file buyers receive after paying (multipart, part \&quot;file\&quot;; ≤500 MB).

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = ProductsApi()
val productId : kotlin.String = productId_example // kotlin.String | 
val file : kotlin.String = file_example // kotlin.String | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.productsFilesAdd(productId, file, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ProductsApi#productsFilesAdd")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ProductsApi#productsFilesAdd")
    e.printStackTrace()
}
```

### Parameters
| **productId** | **kotlin.String**|  | |
| **file** | **kotlin.String**|  | |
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

 - **Content-Type**: multipart/form-data
 - **Accept**: application/json

<a id="productsFilesDelete"></a>
# **productsFilesDelete**
> kotlin.Any productsFilesDelete(productId, assetId, idempotencyKey)

Remove a delivered file. Buyers who already downloaded it keep their copy.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = ProductsApi()
val productId : kotlin.String = productId_example // kotlin.String | 
val assetId : kotlin.String = assetId_example // kotlin.String | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.productsFilesDelete(productId, assetId, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ProductsApi#productsFilesDelete")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ProductsApi#productsFilesDelete")
    e.printStackTrace()
}
```

### Parameters
| **productId** | **kotlin.String**|  | |
| **assetId** | **kotlin.String**|  | |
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

<a id="productsGet"></a>
# **productsGet**
> ProductsList200ResponseDataInner productsGet(productId)

One product in full, with its images and variants.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = ProductsApi()
val productId : kotlin.String = productId_example // kotlin.String | 
try {
    val result : ProductsList200ResponseDataInner = apiInstance.productsGet(productId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ProductsApi#productsGet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ProductsApi#productsGet")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **productId** | **kotlin.String**|  | |

### Return type

[**ProductsList200ResponseDataInner**](ProductsList200ResponseDataInner.md)

### Authorization


Configure personalKey:
    ApiClient.accessToken = ""
Configure atlas:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a id="productsList"></a>
# **productsList**
> ProductsList200Response productsList(limit, cursor, updatedSince, externalId)

Products, newest first, with prices, images, variants, stock and sales. Paginated.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = ProductsApi()
val limit : kotlin.Int = 56 // kotlin.Int | 
val cursor : kotlin.String = cursor_example // kotlin.String | 
val updatedSince : java.time.OffsetDateTime = 2013-10-20T19:20:30+01:00 // java.time.OffsetDateTime | 
val externalId : kotlin.String = externalId_example // kotlin.String | 
try {
    val result : ProductsList200Response = apiInstance.productsList(limit, cursor, updatedSince, externalId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ProductsApi#productsList")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ProductsApi#productsList")
    e.printStackTrace()
}
```

### Parameters
| **limit** | **kotlin.Int**|  | [optional] |
| **cursor** | **kotlin.String**|  | [optional] |
| **updatedSince** | **java.time.OffsetDateTime**|  | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **externalId** | **kotlin.String**|  | [optional] |

### Return type

[**ProductsList200Response**](ProductsList200Response.md)

### Authorization


Configure personalKey:
    ApiClient.accessToken = ""
Configure atlas:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a id="productsMakeCourse"></a>
# **productsMakeCourse**
> kotlin.Any productsMakeCourse(productId, idempotencyKey)

Turn a product into a course, so buyers get its lessons.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = ProductsApi()
val productId : kotlin.String = productId_example // kotlin.String | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.productsMakeCourse(productId, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ProductsApi#productsMakeCourse")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ProductsApi#productsMakeCourse")
    e.printStackTrace()
}
```

### Parameters
| **productId** | **kotlin.String**|  | |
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

<a id="productsUpdate"></a>
# **productsUpdate**
> ProductsList200ResponseDataInner productsUpdate(productId, productsUpdateRequest, idempotencyKey)

Change a product. Only the fields sent change; images replace the whole gallery.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = ProductsApi()
val productId : kotlin.String = productId_example // kotlin.String | 
val productsUpdateRequest : ProductsUpdateRequest =  // ProductsUpdateRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : ProductsList200ResponseDataInner = apiInstance.productsUpdate(productId, productsUpdateRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ProductsApi#productsUpdate")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ProductsApi#productsUpdate")
    e.printStackTrace()
}
```

### Parameters
| **productId** | **kotlin.String**|  | |
| **productsUpdateRequest** | [**ProductsUpdateRequest**](ProductsUpdateRequest.md)|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **idempotencyKey** | **kotlin.String**| A unique key per action (a UUID). A retry with the same key returns the first response (header &#x60;idempotent-replayed: true&#x60;) instead of running again; with a different request, a 409. Kept 24 hours. | [optional] |

### Return type

[**ProductsList200ResponseDataInner**](ProductsList200ResponseDataInner.md)

### Authorization


Configure personalKey:
    ApiClient.accessToken = ""
Configure atlas:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

