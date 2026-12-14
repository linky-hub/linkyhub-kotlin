# QrApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**qrGet**](QrApi.md#qrGet) | **GET** /qr | An SVG QR code pointing at the creator’s page, in their colours and optionally with their avatar. |


<a id="qrGet"></a>
# **qrGet**
> kotlin.Any qrGet(foreground, background, size, logo, margin, track, utmMedium, shortLinkId)

An SVG QR code pointing at the creator’s page, in their colours and optionally with their avatar.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = QrApi()
val foreground : kotlin.String = foreground_example // kotlin.String | 
val background : kotlin.String = background_example // kotlin.String | 
val size : kotlin.Int = 56 // kotlin.Int | 
val logo : kotlin.Boolean = true // kotlin.Boolean | 
val margin : kotlin.Int = 56 // kotlin.Int | 
val track : kotlin.Boolean = true // kotlin.Boolean | 
val utmMedium : kotlin.String = utmMedium_example // kotlin.String | 
val shortLinkId : kotlin.String = shortLinkId_example // kotlin.String | 
try {
    val result : kotlin.Any = apiInstance.qrGet(foreground, background, size, logo, margin, track, utmMedium, shortLinkId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling QrApi#qrGet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling QrApi#qrGet")
    e.printStackTrace()
}
```

### Parameters
| **foreground** | **kotlin.String**|  | [optional] |
| **background** | **kotlin.String**|  | [optional] |
| **size** | **kotlin.Int**|  | [optional] |
| **logo** | **kotlin.Boolean**|  | [optional] |
| **margin** | **kotlin.Int**|  | [optional] |
| **track** | **kotlin.Boolean**|  | [optional] |
| **utmMedium** | **kotlin.String**|  | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **shortLinkId** | **kotlin.String**|  | [optional] |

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

