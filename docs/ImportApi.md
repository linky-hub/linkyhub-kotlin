# ImportApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**importApply**](ImportApi.md#importApply) | **POST** /import | Add reviewed links to the page as link blocks; replaceExisting first deletes every link block. |
| [**importPreview**](ImportApi.md#importPreview) | **POST** /import/preview | Read the links off a public Linktree, Beacons or bio.link page. Writes nothing. |


<a id="importApply"></a>
# **importApply**
> kotlin.Any importApply(importApplyRequest, idempotencyKey)

Add reviewed links to the page as link blocks; replaceExisting first deletes every link block.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = ImportApi()
val importApplyRequest : ImportApplyRequest =  // ImportApplyRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.importApply(importApplyRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ImportApi#importApply")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ImportApi#importApply")
    e.printStackTrace()
}
```

### Parameters
| **importApplyRequest** | [**ImportApplyRequest**](ImportApplyRequest.md)|  | |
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

<a id="importPreview"></a>
# **importPreview**
> kotlin.Any importPreview(importPreviewRequest, idempotencyKey)

Read the links off a public Linktree, Beacons or bio.link page. Writes nothing.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = ImportApi()
val importPreviewRequest : ImportPreviewRequest =  // ImportPreviewRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.importPreview(importPreviewRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ImportApi#importPreview")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ImportApi#importPreview")
    e.printStackTrace()
}
```

### Parameters
| **importPreviewRequest** | [**ImportPreviewRequest**](ImportPreviewRequest.md)|  | |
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

