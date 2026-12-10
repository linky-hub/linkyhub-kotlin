# ImportApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**importApply**](ImportApi.md#importApply) | **POST** /import | Add reviewed links to the page as link blocks; replaceExisting first deletes every link block. |
| [**importPreview**](ImportApi.md#importPreview) | **POST** /import/preview | Read the links off a public Linktree, Beacons or bio.link page. Writes nothing. |


<a id="importApply"></a>
# **importApply**
> kotlin.Any importApply(importApplyRequest)

Add reviewed links to the page as link blocks; replaceExisting first deletes every link block.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = ImportApi()
val importApplyRequest : ImportApplyRequest =  // ImportApplyRequest | 
try {
    val result : kotlin.Any = apiInstance.importApply(importApplyRequest)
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
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **importApplyRequest** | [**ImportApplyRequest**](ImportApplyRequest.md)|  | |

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
> kotlin.Any importPreview(importPreviewRequest)

Read the links off a public Linktree, Beacons or bio.link page. Writes nothing.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = ImportApi()
val importPreviewRequest : ImportPreviewRequest =  // ImportPreviewRequest | 
try {
    val result : kotlin.Any = apiInstance.importPreview(importPreviewRequest)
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
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **importPreviewRequest** | [**ImportPreviewRequest**](ImportPreviewRequest.md)|  | |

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

