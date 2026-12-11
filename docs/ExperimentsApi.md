# ExperimentsApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**experimentsCreate**](ExperimentsApi.md#experimentsCreate) | **POST** /experiments | Start an A/B test on a block (stopped until started). Both variants begin as the block’s current settings. |
| [**experimentsDelete**](ExperimentsApi.md#experimentsDelete) | **DELETE** /experiments/{experimentId} | Delete a test and its numbers. The block keeps its current settings. |
| [**experimentsList**](ExperimentsApi.md#experimentsList) | **GET** /experiments | A/B tests on the main page, each variant with impressions, conversions and rate. |
| [**experimentsPromote**](ExperimentsApi.md#experimentsPromote) | **POST** /experiments/{experimentId}/promote | Make a variant the block’s real settings and stop the test. |
| [**experimentsStart**](ExperimentsApi.md#experimentsStart) | **POST** /experiments/{experimentId}/start | Start (or resume) showing the variants to visitors. |
| [**experimentsStop**](ExperimentsApi.md#experimentsStop) | **POST** /experiments/{experimentId}/stop | Stop the test; every visitor sees the block as it is. |
| [**experimentsUpdateVariant**](ExperimentsApi.md#experimentsUpdateVariant) | **PATCH** /experiments/variants/{variantId} | Change a variant’s block settings and its share of traffic. |


<a id="experimentsCreate"></a>
# **experimentsCreate**
> kotlin.Any experimentsCreate(experimentsCreateRequest, idempotencyKey)

Start an A/B test on a block (stopped until started). Both variants begin as the block’s current settings.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = ExperimentsApi()
val experimentsCreateRequest : ExperimentsCreateRequest =  // ExperimentsCreateRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.experimentsCreate(experimentsCreateRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ExperimentsApi#experimentsCreate")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ExperimentsApi#experimentsCreate")
    e.printStackTrace()
}
```

### Parameters
| **experimentsCreateRequest** | [**ExperimentsCreateRequest**](ExperimentsCreateRequest.md)|  | |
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

<a id="experimentsDelete"></a>
# **experimentsDelete**
> kotlin.Any experimentsDelete(experimentId, idempotencyKey)

Delete a test and its numbers. The block keeps its current settings.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = ExperimentsApi()
val experimentId : kotlin.String = experimentId_example // kotlin.String | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.experimentsDelete(experimentId, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ExperimentsApi#experimentsDelete")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ExperimentsApi#experimentsDelete")
    e.printStackTrace()
}
```

### Parameters
| **experimentId** | **kotlin.String**|  | |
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

<a id="experimentsList"></a>
# **experimentsList**
> PagesList200Response experimentsList()

A/B tests on the main page, each variant with impressions, conversions and rate.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = ExperimentsApi()
try {
    val result : PagesList200Response = apiInstance.experimentsList()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ExperimentsApi#experimentsList")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ExperimentsApi#experimentsList")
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

<a id="experimentsPromote"></a>
# **experimentsPromote**
> kotlin.Any experimentsPromote(experimentId, experimentsPromoteRequest, idempotencyKey)

Make a variant the block’s real settings and stop the test.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = ExperimentsApi()
val experimentId : kotlin.String = experimentId_example // kotlin.String | 
val experimentsPromoteRequest : ExperimentsPromoteRequest =  // ExperimentsPromoteRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.experimentsPromote(experimentId, experimentsPromoteRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ExperimentsApi#experimentsPromote")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ExperimentsApi#experimentsPromote")
    e.printStackTrace()
}
```

### Parameters
| **experimentId** | **kotlin.String**|  | |
| **experimentsPromoteRequest** | [**ExperimentsPromoteRequest**](ExperimentsPromoteRequest.md)|  | |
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

<a id="experimentsStart"></a>
# **experimentsStart**
> kotlin.Any experimentsStart(experimentId, idempotencyKey)

Start (or resume) showing the variants to visitors.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = ExperimentsApi()
val experimentId : kotlin.String = experimentId_example // kotlin.String | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.experimentsStart(experimentId, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ExperimentsApi#experimentsStart")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ExperimentsApi#experimentsStart")
    e.printStackTrace()
}
```

### Parameters
| **experimentId** | **kotlin.String**|  | |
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

<a id="experimentsStop"></a>
# **experimentsStop**
> kotlin.Any experimentsStop(experimentId, idempotencyKey)

Stop the test; every visitor sees the block as it is.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = ExperimentsApi()
val experimentId : kotlin.String = experimentId_example // kotlin.String | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.experimentsStop(experimentId, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ExperimentsApi#experimentsStop")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ExperimentsApi#experimentsStop")
    e.printStackTrace()
}
```

### Parameters
| **experimentId** | **kotlin.String**|  | |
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

<a id="experimentsUpdateVariant"></a>
# **experimentsUpdateVariant**
> kotlin.Any experimentsUpdateVariant(variantId, experimentsUpdateVariantRequest, idempotencyKey)

Change a variant’s block settings and its share of traffic.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = ExperimentsApi()
val variantId : kotlin.String = variantId_example // kotlin.String | 
val experimentsUpdateVariantRequest : ExperimentsUpdateVariantRequest =  // ExperimentsUpdateVariantRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.experimentsUpdateVariant(variantId, experimentsUpdateVariantRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ExperimentsApi#experimentsUpdateVariant")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ExperimentsApi#experimentsUpdateVariant")
    e.printStackTrace()
}
```

### Parameters
| **variantId** | **kotlin.String**|  | |
| **experimentsUpdateVariantRequest** | [**ExperimentsUpdateVariantRequest**](ExperimentsUpdateVariantRequest.md)|  | |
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

