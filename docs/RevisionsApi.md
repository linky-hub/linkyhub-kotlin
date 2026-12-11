# RevisionsApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**revisionsDiff**](RevisionsApi.md#revisionsDiff) | **GET** /pages/{pageId}/revisions/{revisionId}/diff | What restoring this revision would change: theme keys with before/after, blocks added, removed, changed (which fields) and whether the order differs. |
| [**revisionsGet**](RevisionsApi.md#revisionsGet) | **GET** /pages/{pageId}/revisions/{revisionId} | One revision: its theme and blocks. |
| [**revisionsList**](RevisionsApi.md#revisionsList) | **GET** /pages/{pageId}/revisions | Saved versions of the page, newest first: taken on publish, before a template, import, restore or draft publish. |
| [**revisionsRestore**](RevisionsApi.md#revisionsRestore) | **POST** /pages/{pageId}/revisions/{revisionId}/restore | Put a revision back on the live page (saving the current one as a revision first), or into the draft with toDraft. |


<a id="revisionsDiff"></a>
# **revisionsDiff**
> kotlin.Any revisionsDiff(pageId, revisionId, against)

What restoring this revision would change: theme keys with before/after, blocks added, removed, changed (which fields) and whether the order differs.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = RevisionsApi()
val pageId : kotlin.String = pageId_example // kotlin.String | 
val revisionId : kotlin.String = revisionId_example // kotlin.String | 
val against : kotlin.String = against_example // kotlin.String | 
try {
    val result : kotlin.Any = apiInstance.revisionsDiff(pageId, revisionId, against)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling RevisionsApi#revisionsDiff")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling RevisionsApi#revisionsDiff")
    e.printStackTrace()
}
```

### Parameters
| **pageId** | **kotlin.String**|  | |
| **revisionId** | **kotlin.String**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **against** | **kotlin.String**|  | [optional] |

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

<a id="revisionsGet"></a>
# **revisionsGet**
> kotlin.Any revisionsGet(pageId, revisionId)

One revision: its theme and blocks.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = RevisionsApi()
val pageId : kotlin.String = pageId_example // kotlin.String | 
val revisionId : kotlin.String = revisionId_example // kotlin.String | 
try {
    val result : kotlin.Any = apiInstance.revisionsGet(pageId, revisionId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling RevisionsApi#revisionsGet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling RevisionsApi#revisionsGet")
    e.printStackTrace()
}
```

### Parameters
| **pageId** | **kotlin.String**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **revisionId** | **kotlin.String**|  | |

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

<a id="revisionsList"></a>
# **revisionsList**
> PagesList200Response revisionsList(pageId, limit)

Saved versions of the page, newest first: taken on publish, before a template, import, restore or draft publish.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = RevisionsApi()
val pageId : kotlin.String = pageId_example // kotlin.String | 
val limit : kotlin.Int = 56 // kotlin.Int | 
try {
    val result : PagesList200Response = apiInstance.revisionsList(pageId, limit)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling RevisionsApi#revisionsList")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling RevisionsApi#revisionsList")
    e.printStackTrace()
}
```

### Parameters
| **pageId** | **kotlin.String**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **limit** | **kotlin.Int**|  | [optional] |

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

<a id="revisionsRestore"></a>
# **revisionsRestore**
> kotlin.Any revisionsRestore(pageId, revisionId, revisionsRestoreRequest, idempotencyKey)

Put a revision back on the live page (saving the current one as a revision first), or into the draft with toDraft.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = RevisionsApi()
val pageId : kotlin.String = pageId_example // kotlin.String | 
val revisionId : kotlin.String = revisionId_example // kotlin.String | 
val revisionsRestoreRequest : RevisionsRestoreRequest =  // RevisionsRestoreRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.revisionsRestore(pageId, revisionId, revisionsRestoreRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling RevisionsApi#revisionsRestore")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling RevisionsApi#revisionsRestore")
    e.printStackTrace()
}
```

### Parameters
| **pageId** | **kotlin.String**|  | |
| **revisionId** | **kotlin.String**|  | |
| **revisionsRestoreRequest** | [**RevisionsRestoreRequest**](RevisionsRestoreRequest.md)|  | |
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

