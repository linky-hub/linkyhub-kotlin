# FormsApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**formsList**](FormsApi.md#formsList) | **GET** /forms | FORM blocks on the creator’s pages, each with its number of saved answers. |
| [**formsSubmissionsAnswer**](FormsApi.md#formsSubmissionsAnswer) | **POST** /form-submissions/{submissionId}/answer | Answer a question sent through an ASK block. Emails the asker the first time when the block has emailAnswers on; public shows it under the block when publishAnswers is on. Answering a paid question (paid.enabled) stops its auto-refund clock. |
| [**formsSubmissionsDelete**](FormsApi.md#formsSubmissionsDelete) | **DELETE** /form-submissions/{submissionId} | Delete one saved form answer. |
| [**formsSubmissionsList**](FormsApi.md#formsSubmissionsList) | **GET** /forms/{blockId}/submissions | Answers saved by a FORM block, newest first. data holds each answer keyed by field label. |


<a id="formsList"></a>
# **formsList**
> PagesList200Response formsList()

FORM blocks on the creator’s pages, each with its number of saved answers.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = FormsApi()
try {
    val result : PagesList200Response = apiInstance.formsList()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling FormsApi#formsList")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling FormsApi#formsList")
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

<a id="formsSubmissionsAnswer"></a>
# **formsSubmissionsAnswer**
> kotlin.Any formsSubmissionsAnswer(submissionId, formsSubmissionsAnswerRequest, idempotencyKey)

Answer a question sent through an ASK block. Emails the asker the first time when the block has emailAnswers on; public shows it under the block when publishAnswers is on. Answering a paid question (paid.enabled) stops its auto-refund clock.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = FormsApi()
val submissionId : kotlin.String = submissionId_example // kotlin.String | 
val formsSubmissionsAnswerRequest : FormsSubmissionsAnswerRequest =  // FormsSubmissionsAnswerRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.formsSubmissionsAnswer(submissionId, formsSubmissionsAnswerRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling FormsApi#formsSubmissionsAnswer")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling FormsApi#formsSubmissionsAnswer")
    e.printStackTrace()
}
```

### Parameters
| **submissionId** | **kotlin.String**|  | |
| **formsSubmissionsAnswerRequest** | [**FormsSubmissionsAnswerRequest**](FormsSubmissionsAnswerRequest.md)|  | |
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

<a id="formsSubmissionsDelete"></a>
# **formsSubmissionsDelete**
> kotlin.Any formsSubmissionsDelete(submissionId, idempotencyKey)

Delete one saved form answer.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = FormsApi()
val submissionId : kotlin.String = submissionId_example // kotlin.String | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.formsSubmissionsDelete(submissionId, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling FormsApi#formsSubmissionsDelete")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling FormsApi#formsSubmissionsDelete")
    e.printStackTrace()
}
```

### Parameters
| **submissionId** | **kotlin.String**|  | |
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

<a id="formsSubmissionsList"></a>
# **formsSubmissionsList**
> PagesList200Response formsSubmissionsList(blockId, limit, cursor)

Answers saved by a FORM block, newest first. data holds each answer keyed by field label.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = FormsApi()
val blockId : kotlin.String = blockId_example // kotlin.String | 
val limit : kotlin.Int = 56 // kotlin.Int | 
val cursor : kotlin.String = cursor_example // kotlin.String | 
try {
    val result : PagesList200Response = apiInstance.formsSubmissionsList(blockId, limit, cursor)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling FormsApi#formsSubmissionsList")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling FormsApi#formsSubmissionsList")
    e.printStackTrace()
}
```

### Parameters
| **blockId** | **kotlin.String**|  | |
| **limit** | **kotlin.Int**|  | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **cursor** | **kotlin.String**|  | [optional] |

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

