# PrintOnDemandApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**printOnDemandDisconnect**](PrintOnDemandApi.md#printOnDemandDisconnect) | **DELETE** /print-on-demand | Disconnect the print provider and delete the products it created. |
| [**printOnDemandGet**](PrintOnDemandApi.md#printOnDemandGet) | **GET** /print-on-demand | The connected print provider, if any, and how its last sync went. Never the API key. |
| [**printOnDemandSync**](PrintOnDemandApi.md#printOnDemandSync) | **POST** /print-on-demand/sync | Pull the print provider’s catalogue into products, updating ones already synced. |


<a id="printOnDemandDisconnect"></a>
# **printOnDemandDisconnect**
> kotlin.Any printOnDemandDisconnect()

Disconnect the print provider and delete the products it created.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = PrintOnDemandApi()
try {
    val result : kotlin.Any = apiInstance.printOnDemandDisconnect()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling PrintOnDemandApi#printOnDemandDisconnect")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling PrintOnDemandApi#printOnDemandDisconnect")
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

<a id="printOnDemandGet"></a>
# **printOnDemandGet**
> kotlin.Any printOnDemandGet()

The connected print provider, if any, and how its last sync went. Never the API key.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = PrintOnDemandApi()
try {
    val result : kotlin.Any = apiInstance.printOnDemandGet()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling PrintOnDemandApi#printOnDemandGet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling PrintOnDemandApi#printOnDemandGet")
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

<a id="printOnDemandSync"></a>
# **printOnDemandSync**
> kotlin.Any printOnDemandSync()

Pull the print provider’s catalogue into products, updating ones already synced.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = PrintOnDemandApi()
try {
    val result : kotlin.Any = apiInstance.printOnDemandSync()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling PrintOnDemandApi#printOnDemandSync")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling PrintOnDemandApi#printOnDemandSync")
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

