# HomeApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**homeGet**](HomeApi.md#homeGet) | **GET** /home | The dashboard home: page status, block and link counts, and the setup checklist. |


<a id="homeGet"></a>
# **homeGet**
> kotlin.Any homeGet()

The dashboard home: page status, block and link counts, and the setup checklist.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = HomeApi()
try {
    val result : kotlin.Any = apiInstance.homeGet()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling HomeApi#homeGet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling HomeApi#homeGet")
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

