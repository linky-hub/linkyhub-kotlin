# MediaApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**mediaFonts**](MediaApi.md#mediaFonts) | **POST** /media/fonts | Upload a custom font (Pro; multipart part \&quot;file\&quot;; WOFF2, WOFF, TTF or OTF, ≤2 MB; 10 font uploads an hour; rebuilt and stored as WOFF2). Use the url in theme.typography.customFonts. |
| [**mediaUpload**](MediaApi.md#mediaUpload) | **POST** /media | Upload an image or SVG icon (multipart, part \&quot;file\&quot;; images ≤8 MB, SVG ≤100 KB, sanitised) and get a URL for product images or block settings. |
| [**mediaVideos**](MediaApi.md#mediaVideos) | **POST** /media/videos | Upload a video (Pro) for a video background or block: multipart part \&quot;file\&quot;, or the raw bytes with Content-Type: video/mp4|video/webm|video/quicktime and options in the query (≤200 MB either way, streamed to disk; 10 video uploads an hour). MP4, MOV or WebM in; out comes a web-ready H.264 MP4 (faststart, longest side &#x60;width&#x60;, default 720) and a WebP poster. Optional start, duration (≤120 s), mute. |


<a id="mediaFonts"></a>
# **mediaFonts**
> kotlin.Any mediaFonts(file, idempotencyKey, family)

Upload a custom font (Pro; multipart part \&quot;file\&quot;; WOFF2, WOFF, TTF or OTF, ≤2 MB; 10 font uploads an hour; rebuilt and stored as WOFF2). Use the url in theme.typography.customFonts.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = MediaApi()
val file : kotlin.String = file_example // kotlin.String | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
val family : kotlin.String = family_example // kotlin.String | Echoed back, for customFonts.
try {
    val result : kotlin.Any = apiInstance.mediaFonts(file, idempotencyKey, family)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling MediaApi#mediaFonts")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling MediaApi#mediaFonts")
    e.printStackTrace()
}
```

### Parameters
| **file** | **kotlin.String**|  | |
| **idempotencyKey** | **kotlin.String**| A unique key per action (a UUID). A retry with the same key returns the first response (header &#x60;idempotent-replayed: true&#x60;) instead of running again; with a different request, a 409. Kept 24 hours. | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **family** | **kotlin.String**| Echoed back, for customFonts. | [optional] |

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

<a id="mediaUpload"></a>
# **mediaUpload**
> kotlin.Any mediaUpload(file, idempotencyKey)

Upload an image or SVG icon (multipart, part \&quot;file\&quot;; images ≤8 MB, SVG ≤100 KB, sanitised) and get a URL for product images or block settings.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = MediaApi()
val file : kotlin.String = file_example // kotlin.String | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.mediaUpload(file, idempotencyKey)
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

<a id="mediaVideos"></a>
# **mediaVideos**
> kotlin.Any mediaVideos(file, idempotencyKey, width, start, duration, mute)

Upload a video (Pro) for a video background or block: multipart part \&quot;file\&quot;, or the raw bytes with Content-Type: video/mp4|video/webm|video/quicktime and options in the query (≤200 MB either way, streamed to disk; 10 video uploads an hour). MP4, MOV or WebM in; out comes a web-ready H.264 MP4 (faststart, longest side &#x60;width&#x60;, default 720) and a WebP poster. Optional start, duration (≤120 s), mute.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = MediaApi()
val file : kotlin.String = file_example // kotlin.String | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
val width : kotlin.Int = 56 // kotlin.Int | Longest side of the output in px (default 720).
val start : java.math.BigDecimal = 8.14 // java.math.BigDecimal | Seconds to skip from the start.
val duration : java.math.BigDecimal = 8.14 // java.math.BigDecimal | Seconds to keep (max 120).
val mute : kotlin.Boolean = true // kotlin.Boolean | Drop the audio track.
try {
    val result : kotlin.Any = apiInstance.mediaVideos(file, idempotencyKey, width, start, duration, mute)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling MediaApi#mediaVideos")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling MediaApi#mediaVideos")
    e.printStackTrace()
}
```

### Parameters
| **file** | **kotlin.String**|  | |
| **idempotencyKey** | **kotlin.String**| A unique key per action (a UUID). A retry with the same key returns the first response (header &#x60;idempotent-replayed: true&#x60;) instead of running again; with a different request, a 409. Kept 24 hours. | [optional] |
| **width** | **kotlin.Int**| Longest side of the output in px (default 720). | [optional] |
| **start** | **java.math.BigDecimal**| Seconds to skip from the start. | [optional] |
| **duration** | **java.math.BigDecimal**| Seconds to keep (max 120). | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **mute** | **kotlin.Boolean**| Drop the audio track. | [optional] |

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

