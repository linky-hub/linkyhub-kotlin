# DomainsApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**domainsCreate**](DomainsApi.md#domainsCreate) | **POST** /domains | Connect a custom domain (Pro). Returns the TXT token to publish; then call domains.verify. |
| [**domainsDelete**](DomainsApi.md#domainsDelete) | **DELETE** /domains/{domainId} | Disconnect a custom domain. The page stays at its Linky Hub address. |
| [**domainsList**](DomainsApi.md#domainsList) | **GET** /domains | Custom domains, their status, and the DNS records each one needs. |
| [**domainsVerify**](DomainsApi.md#domainsVerify) | **POST** /domains/{domainId}/verify | Check the domain’s TXT and CNAME records and advance its status. |


<a id="domainsCreate"></a>
# **domainsCreate**
> kotlin.Any domainsCreate(domainsCreateRequest)

Connect a custom domain (Pro). Returns the TXT token to publish; then call domains.verify.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = DomainsApi()
val domainsCreateRequest : DomainsCreateRequest =  // DomainsCreateRequest | 
try {
    val result : kotlin.Any = apiInstance.domainsCreate(domainsCreateRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DomainsApi#domainsCreate")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DomainsApi#domainsCreate")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **domainsCreateRequest** | [**DomainsCreateRequest**](DomainsCreateRequest.md)|  | |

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

<a id="domainsDelete"></a>
# **domainsDelete**
> kotlin.Any domainsDelete(domainId)

Disconnect a custom domain. The page stays at its Linky Hub address.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = DomainsApi()
val domainId : kotlin.String = domainId_example // kotlin.String | 
try {
    val result : kotlin.Any = apiInstance.domainsDelete(domainId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DomainsApi#domainsDelete")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DomainsApi#domainsDelete")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **domainId** | **kotlin.String**|  | |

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

<a id="domainsList"></a>
# **domainsList**
> PagesList200Response domainsList()

Custom domains, their status, and the DNS records each one needs.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = DomainsApi()
try {
    val result : PagesList200Response = apiInstance.domainsList()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DomainsApi#domainsList")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DomainsApi#domainsList")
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

<a id="domainsVerify"></a>
# **domainsVerify**
> kotlin.Any domainsVerify(domainId)

Check the domain’s TXT and CNAME records and advance its status.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = DomainsApi()
val domainId : kotlin.String = domainId_example // kotlin.String | 
try {
    val result : kotlin.Any = apiInstance.domainsVerify(domainId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling DomainsApi#domainsVerify")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DomainsApi#domainsVerify")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **domainId** | **kotlin.String**|  | |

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

