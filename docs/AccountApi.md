# AccountApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**accountExport**](AccountApi.md#accountExport) | **GET** /export | The full account export, as the dashboard download: no passwords, sessions or tokens. |


<a id="accountExport"></a>
# **accountExport**
> kotlin.Any accountExport()

The full account export, as the dashboard download: no passwords, sessions or tokens.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = AccountApi()
try {
    val result : kotlin.Any = apiInstance.accountExport()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling AccountApi#accountExport")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling AccountApi#accountExport")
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

