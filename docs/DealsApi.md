# DealsApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**dealsCreate**](DealsApi.md#dealsCreate) | **POST** /deals | Start tracking a brand deal. |
| [**dealsDelete**](DealsApi.md#dealsDelete) | **DELETE** /deals/{dealId} | Delete a deal. An invoice raised from it stays. |
| [**dealsGet**](DealsApi.md#dealsGet) | **GET** /deals/{dealId} | One brand deal with its contact, deliverables and every note. |
| [**dealsInvoice**](DealsApi.md#dealsInvoice) | **POST** /deals/{dealId}/invoice | Raise a draft invoice from a deal’s brand, contact, value and deliverables. Once per deal. |
| [**dealsList**](DealsApi.md#dealsList) | **GET** /deals | Brand deals, their stage and value. |
| [**dealsNotesCreate**](DealsApi.md#dealsNotesCreate) | **POST** /deals/{dealId}/notes | Add a note to a deal. |
| [**dealsReplace**](DealsApi.md#dealsReplace) | **PUT** /deals/{dealId} | Rewrite a deal’s details. Omitted optional fields are cleared; stage is kept unless sent. |
| [**dealsUpdate**](DealsApi.md#dealsUpdate) | **PATCH** /deals/{dealId} | Move a deal to another stage. |


<a id="dealsCreate"></a>
# **dealsCreate**
> kotlin.Any dealsCreate(dealsCreateRequest, idempotencyKey)

Start tracking a brand deal.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = DealsApi()
val dealsCreateRequest : DealsCreateRequest =  // DealsCreateRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.dealsCreate(dealsCreateRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DealsApi#dealsCreate")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DealsApi#dealsCreate")
    e.printStackTrace()
}
```

### Parameters
| **dealsCreateRequest** | [**DealsCreateRequest**](DealsCreateRequest.md)|  | |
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

<a id="dealsDelete"></a>
# **dealsDelete**
> kotlin.Any dealsDelete(dealId, idempotencyKey)

Delete a deal. An invoice raised from it stays.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = DealsApi()
val dealId : kotlin.String = dealId_example // kotlin.String | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.dealsDelete(dealId, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DealsApi#dealsDelete")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DealsApi#dealsDelete")
    e.printStackTrace()
}
```

### Parameters
| **dealId** | **kotlin.String**|  | |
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

<a id="dealsGet"></a>
# **dealsGet**
> kotlin.Any dealsGet(dealId)

One brand deal with its contact, deliverables and every note.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = DealsApi()
val dealId : kotlin.String = dealId_example // kotlin.String | 
try {
    val result : kotlin.Any = apiInstance.dealsGet(dealId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DealsApi#dealsGet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DealsApi#dealsGet")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **dealId** | **kotlin.String**|  | |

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

<a id="dealsInvoice"></a>
# **dealsInvoice**
> kotlin.Any dealsInvoice(dealId, idempotencyKey)

Raise a draft invoice from a deal’s brand, contact, value and deliverables. Once per deal.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = DealsApi()
val dealId : kotlin.String = dealId_example // kotlin.String | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.dealsInvoice(dealId, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DealsApi#dealsInvoice")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DealsApi#dealsInvoice")
    e.printStackTrace()
}
```

### Parameters
| **dealId** | **kotlin.String**|  | |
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

<a id="dealsList"></a>
# **dealsList**
> PagesList200Response dealsList()

Brand deals, their stage and value.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = DealsApi()
try {
    val result : PagesList200Response = apiInstance.dealsList()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DealsApi#dealsList")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DealsApi#dealsList")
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

<a id="dealsNotesCreate"></a>
# **dealsNotesCreate**
> kotlin.Any dealsNotesCreate(dealId, dealsNotesCreateRequest, idempotencyKey)

Add a note to a deal.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = DealsApi()
val dealId : kotlin.String = dealId_example // kotlin.String | 
val dealsNotesCreateRequest : DealsNotesCreateRequest =  // DealsNotesCreateRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.dealsNotesCreate(dealId, dealsNotesCreateRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DealsApi#dealsNotesCreate")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DealsApi#dealsNotesCreate")
    e.printStackTrace()
}
```

### Parameters
| **dealId** | **kotlin.String**|  | |
| **dealsNotesCreateRequest** | [**DealsNotesCreateRequest**](DealsNotesCreateRequest.md)|  | |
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

<a id="dealsReplace"></a>
# **dealsReplace**
> kotlin.Any dealsReplace(dealId, dealsReplaceRequest, idempotencyKey)

Rewrite a deal’s details. Omitted optional fields are cleared; stage is kept unless sent.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = DealsApi()
val dealId : kotlin.String = dealId_example // kotlin.String | 
val dealsReplaceRequest : DealsReplaceRequest =  // DealsReplaceRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.dealsReplace(dealId, dealsReplaceRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DealsApi#dealsReplace")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DealsApi#dealsReplace")
    e.printStackTrace()
}
```

### Parameters
| **dealId** | **kotlin.String**|  | |
| **dealsReplaceRequest** | [**DealsReplaceRequest**](DealsReplaceRequest.md)|  | |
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

<a id="dealsUpdate"></a>
# **dealsUpdate**
> kotlin.Any dealsUpdate(dealId, dealsUpdateRequest, idempotencyKey)

Move a deal to another stage.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = DealsApi()
val dealId : kotlin.String = dealId_example // kotlin.String | 
val dealsUpdateRequest : DealsUpdateRequest =  // DealsUpdateRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.dealsUpdate(dealId, dealsUpdateRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DealsApi#dealsUpdate")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DealsApi#dealsUpdate")
    e.printStackTrace()
}
```

### Parameters
| **dealId** | **kotlin.String**|  | |
| **dealsUpdateRequest** | [**DealsUpdateRequest**](DealsUpdateRequest.md)|  | |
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

