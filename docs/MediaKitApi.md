# MediaKitApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**mediaKitGet**](MediaKitApi.md#mediaKitGet) | **GET** /media-kit | The media kit: its copy, which numbers it shows, whether it is published, and its private link. |
| [**mediaKitRotateLink**](MediaKitApi.md#mediaKitRotateLink) | **POST** /media-kit/rotate-link | Give the media kit a new private link. Links already sent stop working. |
| [**mediaKitUpdate**](MediaKitApi.md#mediaKitUpdate) | **PUT** /media-kit | Replace the media kit’s copy and switches. Publishing it needs a paid plan. |


<a id="mediaKitGet"></a>
# **mediaKitGet**
> kotlin.Any mediaKitGet()

The media kit: its copy, which numbers it shows, whether it is published, and its private link.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = MediaKitApi()
try {
    val result : kotlin.Any = apiInstance.mediaKitGet()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling MediaKitApi#mediaKitGet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling MediaKitApi#mediaKitGet")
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

<a id="mediaKitRotateLink"></a>
# **mediaKitRotateLink**
> kotlin.Any mediaKitRotateLink(idempotencyKey)

Give the media kit a new private link. Links already sent stop working.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = MediaKitApi()
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.mediaKitRotateLink(idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling MediaKitApi#mediaKitRotateLink")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling MediaKitApi#mediaKitRotateLink")
    e.printStackTrace()
}
```

### Parameters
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

<a id="mediaKitUpdate"></a>
# **mediaKitUpdate**
> kotlin.Any mediaKitUpdate(mediaKitUpdateRequest, idempotencyKey)

Replace the media kit’s copy and switches. Publishing it needs a paid plan.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = MediaKitApi()
val mediaKitUpdateRequest : MediaKitUpdateRequest =  // MediaKitUpdateRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.mediaKitUpdate(mediaKitUpdateRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling MediaKitApi#mediaKitUpdate")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling MediaKitApi#mediaKitUpdate")
    e.printStackTrace()
}
```

### Parameters
| **mediaKitUpdateRequest** | [**MediaKitUpdateRequest**](MediaKitUpdateRequest.md)|  | |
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

