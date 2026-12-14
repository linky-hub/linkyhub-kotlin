# DraftsApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**draftsDiscard**](DraftsApi.md#draftsDiscard) | **DELETE** /pages/{pageId}/draft | Throw the draft away. The live page is unchanged. |
| [**draftsGet**](DraftsApi.md#draftsGet) | **GET** /pages/{pageId}/draft | The page’s unpublished draft (theme and blocks). With no draft, the live page, as the starting point for one; exists says which. |
| [**draftsPreview**](DraftsApi.md#draftsPreview) | **GET** /pages/{pageId}/draft/preview | A signed link that renders the draft (or the live page if there is none) for 24 hours. Anyone with the link can view it; it is never indexed. |
| [**draftsPublish**](DraftsApi.md#draftsPublish) | **POST** /pages/{pageId}/draft/publish | Copy the draft onto the live page in one step and clear it. The previous live page is saved as a revision (returned), so this can be undone. If the live page changed after the draft was started, answers 409 conflict with details { since, diff } (what changed live) and publishes nothing; send force: true to publish anyway. Does not change whether the page is online: see pages.publish. |
| [**draftsRevokePreviews**](DraftsApi.md#draftsRevokePreviews) | **POST** /pages/{pageId}/draft/preview/revoke | Revokes every preview link issued so far for this page; links made afterwards work as usual. |
| [**draftsSave**](DraftsApi.md#draftsSave) | **PUT** /pages/{pageId}/draft | Write the draft without touching the live page. Send theme, blocks, profile, seo or any mix; what you omit is kept from the current draft (or the live page). Blocks are the whole ordered list: keep an existing block by sending its id. Profile and seo are merged field by field and set on the live page when the draft is published (same shapes as page-as-code). |


<a id="draftsDiscard"></a>
# **draftsDiscard**
> kotlin.Any draftsDiscard(pageId, idempotencyKey)

Throw the draft away. The live page is unchanged.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = DraftsApi()
val pageId : kotlin.String = pageId_example // kotlin.String | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.draftsDiscard(pageId, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DraftsApi#draftsDiscard")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DraftsApi#draftsDiscard")
    e.printStackTrace()
}
```

### Parameters
| **pageId** | **kotlin.String**|  | |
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

<a id="draftsGet"></a>
# **draftsGet**
> kotlin.Any draftsGet(pageId)

The page’s unpublished draft (theme and blocks). With no draft, the live page, as the starting point for one; exists says which.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = DraftsApi()
val pageId : kotlin.String = pageId_example // kotlin.String | 
try {
    val result : kotlin.Any = apiInstance.draftsGet(pageId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DraftsApi#draftsGet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DraftsApi#draftsGet")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **pageId** | **kotlin.String**|  | |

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

<a id="draftsPreview"></a>
# **draftsPreview**
> kotlin.Any draftsPreview(pageId)

A signed link that renders the draft (or the live page if there is none) for 24 hours. Anyone with the link can view it; it is never indexed.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = DraftsApi()
val pageId : kotlin.String = pageId_example // kotlin.String | 
try {
    val result : kotlin.Any = apiInstance.draftsPreview(pageId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DraftsApi#draftsPreview")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DraftsApi#draftsPreview")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **pageId** | **kotlin.String**|  | |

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

<a id="draftsPublish"></a>
# **draftsPublish**
> kotlin.Any draftsPublish(pageId, draftsPublishRequest, idempotencyKey)

Copy the draft onto the live page in one step and clear it. The previous live page is saved as a revision (returned), so this can be undone. If the live page changed after the draft was started, answers 409 conflict with details { since, diff } (what changed live) and publishes nothing; send force: true to publish anyway. Does not change whether the page is online: see pages.publish.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = DraftsApi()
val pageId : kotlin.String = pageId_example // kotlin.String | 
val draftsPublishRequest : DraftsPublishRequest =  // DraftsPublishRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.draftsPublish(pageId, draftsPublishRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DraftsApi#draftsPublish")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DraftsApi#draftsPublish")
    e.printStackTrace()
}
```

### Parameters
| **pageId** | **kotlin.String**|  | |
| **draftsPublishRequest** | [**DraftsPublishRequest**](DraftsPublishRequest.md)|  | |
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

<a id="draftsRevokePreviews"></a>
# **draftsRevokePreviews**
> kotlin.Any draftsRevokePreviews(pageId, idempotencyKey)

Revokes every preview link issued so far for this page; links made afterwards work as usual.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = DraftsApi()
val pageId : kotlin.String = pageId_example // kotlin.String | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.draftsRevokePreviews(pageId, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DraftsApi#draftsRevokePreviews")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DraftsApi#draftsRevokePreviews")
    e.printStackTrace()
}
```

### Parameters
| **pageId** | **kotlin.String**|  | |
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

<a id="draftsSave"></a>
# **draftsSave**
> kotlin.Any draftsSave(pageId, draftsSaveRequest, idempotencyKey)

Write the draft without touching the live page. Send theme, blocks, profile, seo or any mix; what you omit is kept from the current draft (or the live page). Blocks are the whole ordered list: keep an existing block by sending its id. Profile and seo are merged field by field and set on the live page when the draft is published (same shapes as page-as-code).

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = DraftsApi()
val pageId : kotlin.String = pageId_example // kotlin.String | 
val draftsSaveRequest : DraftsSaveRequest =  // DraftsSaveRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.draftsSave(pageId, draftsSaveRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DraftsApi#draftsSave")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DraftsApi#draftsSave")
    e.printStackTrace()
}
```

### Parameters
| **pageId** | **kotlin.String**|  | |
| **draftsSaveRequest** | [**DraftsSaveRequest**](DraftsSaveRequest.md)|  | |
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

