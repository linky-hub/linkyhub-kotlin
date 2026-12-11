# PageSpecApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**pageSpecSchema**](PageSpecApi.md#pageSpecSchema) | **GET** /page-spec/schema | The page spec format (page-as-code) as JSON Schema: what pages.plan and pages.apply take and pages.export returns. |


<a id="pageSpecSchema"></a>
# **pageSpecSchema**
> kotlin.Any pageSpecSchema()

The page spec format (page-as-code) as JSON Schema: what pages.plan and pages.apply take and pages.export returns.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = PageSpecApi()
try {
    val result : kotlin.Any = apiInstance.pageSpecSchema()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling PageSpecApi#pageSpecSchema")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling PageSpecApi#pageSpecSchema")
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

