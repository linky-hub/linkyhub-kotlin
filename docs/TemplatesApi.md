# TemplatesApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**templatesList**](TemplatesApi.md#templatesList) | **GET** /templates | Templates that can be applied to a page, with a preview of each and whether the plan allows it. |
| [**templatesSubmissions**](TemplatesApi.md#templatesSubmissions) | **GET** /templates/submissions | Templates the creator has submitted to the gallery, and where each is in review. |
| [**templatesSubmit**](TemplatesApi.md#templatesSubmit) | **POST** /templates/submissions | Submit the page’s layout and look to the template gallery. Links and text are stripped first. |
| [**templatesWithdraw**](TemplatesApi.md#templatesWithdraw) | **DELETE** /templates/submissions/{templateId} | Withdraw a submission that is still waiting for review. |


<a id="templatesList"></a>
# **templatesList**
> PagesList200Response templatesList()

Templates that can be applied to a page, with a preview of each and whether the plan allows it.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = TemplatesApi()
try {
    val result : PagesList200Response = apiInstance.templatesList()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling TemplatesApi#templatesList")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling TemplatesApi#templatesList")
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

<a id="templatesSubmissions"></a>
# **templatesSubmissions**
> kotlin.Any templatesSubmissions()

Templates the creator has submitted to the gallery, and where each is in review.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = TemplatesApi()
try {
    val result : kotlin.Any = apiInstance.templatesSubmissions()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling TemplatesApi#templatesSubmissions")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling TemplatesApi#templatesSubmissions")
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

<a id="templatesSubmit"></a>
# **templatesSubmit**
> kotlin.Any templatesSubmit(templatesSubmitRequest, idempotencyKey)

Submit the page’s layout and look to the template gallery. Links and text are stripped first.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = TemplatesApi()
val templatesSubmitRequest : TemplatesSubmitRequest =  // TemplatesSubmitRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.templatesSubmit(templatesSubmitRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling TemplatesApi#templatesSubmit")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling TemplatesApi#templatesSubmit")
    e.printStackTrace()
}
```

### Parameters
| **templatesSubmitRequest** | [**TemplatesSubmitRequest**](TemplatesSubmitRequest.md)|  | |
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

<a id="templatesWithdraw"></a>
# **templatesWithdraw**
> kotlin.Any templatesWithdraw(templateId, idempotencyKey)

Withdraw a submission that is still waiting for review.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = TemplatesApi()
val templateId : kotlin.String = templateId_example // kotlin.String | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.templatesWithdraw(templateId, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling TemplatesApi#templatesWithdraw")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling TemplatesApi#templatesWithdraw")
    e.printStackTrace()
}
```

### Parameters
| **templateId** | **kotlin.String**|  | |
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

