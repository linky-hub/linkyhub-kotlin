# LinksApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**linksCreate**](LinksApi.md#linksCreate) | **POST** /links | Create a short link to a public URL. The slug is generated unless given. |
| [**linksDelete**](LinksApi.md#linksDelete) | **DELETE** /links/{linkId} | Delete a short link. Anyone following it afterwards gets a 404. |
| [**linksList**](LinksApi.md#linksList) | **GET** /links | Short links with click counts, and how many the plan allows. |
| [**linksOptions**](LinksApi.md#linksOptions) | **PATCH** /links/{linkId}/options | Expiry fallback URL, per-device and per-country destinations, and a password (null clears each). |
| [**linksStats**](LinksApi.md#linksStats) | **GET** /links/{linkId}/stats | A short link over a range: daily clicks and unique clickers, and clicks by country, device, source and campaign. |
| [**linksUpdate**](LinksApi.md#linksUpdate) | **PATCH** /links/{linkId} | Change where a short link points, its title, or switch it off. |


<a id="linksCreate"></a>
# **linksCreate**
> kotlin.Any linksCreate(linksCreateRequest, idempotencyKey)

Create a short link to a public URL. The slug is generated unless given.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = LinksApi()
val linksCreateRequest : LinksCreateRequest =  // LinksCreateRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.linksCreate(linksCreateRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling LinksApi#linksCreate")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling LinksApi#linksCreate")
    e.printStackTrace()
}
```

### Parameters
| **linksCreateRequest** | [**LinksCreateRequest**](LinksCreateRequest.md)|  | |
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

<a id="linksDelete"></a>
# **linksDelete**
> kotlin.Any linksDelete(linkId, idempotencyKey)

Delete a short link. Anyone following it afterwards gets a 404.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = LinksApi()
val linkId : kotlin.String = linkId_example // kotlin.String | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.linksDelete(linkId, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling LinksApi#linksDelete")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling LinksApi#linksDelete")
    e.printStackTrace()
}
```

### Parameters
| **linkId** | **kotlin.String**|  | |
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

<a id="linksList"></a>
# **linksList**
> PagesList200Response linksList()

Short links with click counts, and how many the plan allows.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = LinksApi()
try {
    val result : PagesList200Response = apiInstance.linksList()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling LinksApi#linksList")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling LinksApi#linksList")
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

<a id="linksOptions"></a>
# **linksOptions**
> kotlin.Any linksOptions(linkId, linksOptionsRequest, idempotencyKey)

Expiry fallback URL, per-device and per-country destinations, and a password (null clears each).

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = LinksApi()
val linkId : kotlin.String = linkId_example // kotlin.String | 
val linksOptionsRequest : LinksOptionsRequest =  // LinksOptionsRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.linksOptions(linkId, linksOptionsRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling LinksApi#linksOptions")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling LinksApi#linksOptions")
    e.printStackTrace()
}
```

### Parameters
| **linkId** | **kotlin.String**|  | |
| **linksOptionsRequest** | [**LinksOptionsRequest**](LinksOptionsRequest.md)|  | |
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

<a id="linksStats"></a>
# **linksStats**
> kotlin.Any linksStats(linkId, range)

A short link over a range: daily clicks and unique clickers, and clicks by country, device, source and campaign.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = LinksApi()
val linkId : kotlin.String = linkId_example // kotlin.String | 
val range : kotlin.String = range_example // kotlin.String | 
try {
    val result : kotlin.Any = apiInstance.linksStats(linkId, range)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling LinksApi#linksStats")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling LinksApi#linksStats")
    e.printStackTrace()
}
```

### Parameters
| **linkId** | **kotlin.String**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **range** | **kotlin.String**|  | [optional] [enum: 7d, 30d, 90d, 365d] |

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

<a id="linksUpdate"></a>
# **linksUpdate**
> kotlin.Any linksUpdate(linkId, linksUpdateRequest, idempotencyKey)

Change where a short link points, its title, or switch it off.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = LinksApi()
val linkId : kotlin.String = linkId_example // kotlin.String | 
val linksUpdateRequest : LinksUpdateRequest =  // LinksUpdateRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.linksUpdate(linkId, linksUpdateRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling LinksApi#linksUpdate")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling LinksApi#linksUpdate")
    e.printStackTrace()
}
```

### Parameters
| **linkId** | **kotlin.String**|  | |
| **linksUpdateRequest** | [**LinksUpdateRequest**](LinksUpdateRequest.md)|  | |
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

