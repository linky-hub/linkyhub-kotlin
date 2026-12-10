# AffiliatesApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**affiliatesList**](AffiliatesApi.md#affiliatesList) | **GET** /affiliates | People promoting the creator, their sales and what they are owed. |
| [**affiliatesMarkPaid**](AffiliatesApi.md#affiliatesMarkPaid) | **POST** /affiliates/{affiliateId}/mark-paid | Record that what an affiliate is owed has been paid. A bookkeeping mark; no money moves. |
| [**affiliatesProgramGet**](AffiliatesApi.md#affiliatesProgramGet) | **GET** /affiliates/program | The creator’s affiliate programme terms, or null if they have never run one. |
| [**affiliatesProgramSet**](AffiliatesApi.md#affiliatesProgramSet) | **PUT** /affiliates/program | Start, change or pause the affiliate programme. Past sales keep the rate they earned at. |
| [**affiliatesUpdate**](AffiliatesApi.md#affiliatesUpdate) | **PATCH** /affiliates/{affiliateId} | Approve, reject or suspend an affiliate. |


<a id="affiliatesList"></a>
# **affiliatesList**
> PagesList200Response affiliatesList()

People promoting the creator, their sales and what they are owed.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = AffiliatesApi()
try {
    val result : PagesList200Response = apiInstance.affiliatesList()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling AffiliatesApi#affiliatesList")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling AffiliatesApi#affiliatesList")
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

<a id="affiliatesMarkPaid"></a>
# **affiliatesMarkPaid**
> kotlin.Any affiliatesMarkPaid(affiliateId)

Record that what an affiliate is owed has been paid. A bookkeeping mark; no money moves.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = AffiliatesApi()
val affiliateId : kotlin.String = affiliateId_example // kotlin.String | 
try {
    val result : kotlin.Any = apiInstance.affiliatesMarkPaid(affiliateId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling AffiliatesApi#affiliatesMarkPaid")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling AffiliatesApi#affiliatesMarkPaid")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **affiliateId** | **kotlin.String**|  | |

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

<a id="affiliatesProgramGet"></a>
# **affiliatesProgramGet**
> kotlin.Any affiliatesProgramGet()

The creator’s affiliate programme terms, or null if they have never run one.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = AffiliatesApi()
try {
    val result : kotlin.Any = apiInstance.affiliatesProgramGet()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling AffiliatesApi#affiliatesProgramGet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling AffiliatesApi#affiliatesProgramGet")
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

<a id="affiliatesProgramSet"></a>
# **affiliatesProgramSet**
> kotlin.Any affiliatesProgramSet(affiliatesProgramSetRequest)

Start, change or pause the affiliate programme. Past sales keep the rate they earned at.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = AffiliatesApi()
val affiliatesProgramSetRequest : AffiliatesProgramSetRequest =  // AffiliatesProgramSetRequest | 
try {
    val result : kotlin.Any = apiInstance.affiliatesProgramSet(affiliatesProgramSetRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling AffiliatesApi#affiliatesProgramSet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling AffiliatesApi#affiliatesProgramSet")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **affiliatesProgramSetRequest** | [**AffiliatesProgramSetRequest**](AffiliatesProgramSetRequest.md)|  | |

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

<a id="affiliatesUpdate"></a>
# **affiliatesUpdate**
> kotlin.Any affiliatesUpdate(affiliateId, affiliatesUpdateRequest)

Approve, reject or suspend an affiliate.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = AffiliatesApi()
val affiliateId : kotlin.String = affiliateId_example // kotlin.String | 
val affiliatesUpdateRequest : AffiliatesUpdateRequest =  // AffiliatesUpdateRequest | 
try {
    val result : kotlin.Any = apiInstance.affiliatesUpdate(affiliateId, affiliatesUpdateRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling AffiliatesApi#affiliatesUpdate")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling AffiliatesApi#affiliatesUpdate")
    e.printStackTrace()
}
```

### Parameters
| **affiliateId** | **kotlin.String**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **affiliatesUpdateRequest** | [**AffiliatesUpdateRequest**](AffiliatesUpdateRequest.md)|  | |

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

