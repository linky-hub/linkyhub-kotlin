# LinksApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**linksCreate**](LinksApi.md#linksCreate) | **POST** /links | Create a short link to a public URL. The slug is generated unless given. |
| [**linksDelete**](LinksApi.md#linksDelete) | **DELETE** /links/{linkId} | Delete a short link. Anyone following it afterwards gets a 404. |
| [**linksList**](LinksApi.md#linksList) | **GET** /links | Short links with click counts, and how many the plan allows. |
| [**linksUpdate**](LinksApi.md#linksUpdate) | **PATCH** /links/{linkId} | Change where a short link points, its title, or switch it off. |


<a id="linksCreate"></a>
# **linksCreate**
> kotlin.Any linksCreate(linksCreateRequest)

Create a short link to a public URL. The slug is generated unless given.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = LinksApi()
val linksCreateRequest : LinksCreateRequest =  // LinksCreateRequest | 
try {
    val result : kotlin.Any = apiInstance.linksCreate(linksCreateRequest)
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
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **linksCreateRequest** | [**LinksCreateRequest**](LinksCreateRequest.md)|  | |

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
> kotlin.Any linksDelete(linkId)

Delete a short link. Anyone following it afterwards gets a 404.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = LinksApi()
val linkId : kotlin.String = linkId_example // kotlin.String | 
try {
    val result : kotlin.Any = apiInstance.linksDelete(linkId)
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
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **linkId** | **kotlin.String**|  | |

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

<a id="linksUpdate"></a>
# **linksUpdate**
> kotlin.Any linksUpdate(linkId, linksUpdateRequest)

Change where a short link points, its title, or switch it off.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = LinksApi()
val linkId : kotlin.String = linkId_example // kotlin.String | 
val linksUpdateRequest : LinksUpdateRequest =  // LinksUpdateRequest | 
try {
    val result : kotlin.Any = apiInstance.linksUpdate(linkId, linksUpdateRequest)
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
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **linksUpdateRequest** | [**LinksUpdateRequest**](LinksUpdateRequest.md)|  | |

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

