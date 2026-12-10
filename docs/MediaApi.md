# MediaApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**mediaUpload**](MediaApi.md#mediaUpload) | **POST** /media | Upload an image (multipart, part \&quot;file\&quot;) and get a URL for product images or block settings. |


<a id="mediaUpload"></a>
# **mediaUpload**
> kotlin.Any mediaUpload(file)

Upload an image (multipart, part \&quot;file\&quot;) and get a URL for product images or block settings.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = MediaApi()
val file : kotlin.String = file_example // kotlin.String | 
try {
    val result : kotlin.Any = apiInstance.mediaUpload(file)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling MediaApi#mediaUpload")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling MediaApi#mediaUpload")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **file** | **kotlin.String**|  | |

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

