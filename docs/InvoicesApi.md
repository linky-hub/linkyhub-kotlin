# InvoicesApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**invoicesCreate**](InvoicesApi.md#invoicesCreate) | **POST** /invoices | Create a one-line draft invoice. |
| [**invoicesDelete**](InvoicesApi.md#invoicesDelete) | **DELETE** /invoices/{invoiceId} | Delete a draft invoice. Anything sent is voided instead, so numbering stays continuous. |
| [**invoicesGet**](InvoicesApi.md#invoicesGet) | **GET** /invoices/{invoiceId} | One invoice in full: client, lines, tax, totals and dates. |
| [**invoicesList**](InvoicesApi.md#invoicesList) | **GET** /invoices | Invoices sent, and whether they were paid. |
| [**invoicesReplace**](InvoicesApi.md#invoicesReplace) | **PUT** /invoices/{invoiceId} | Rewrite a draft or sent invoice: client, lines, tax, notes, due date. Paid and void ones are fixed. |
| [**invoicesSend**](InvoicesApi.md#invoicesSend) | **POST** /invoices/{invoiceId}/send | Mark an invoice sent and email the client its link. |
| [**invoicesUpdate**](InvoicesApi.md#invoicesUpdate) | **PATCH** /invoices/{invoiceId} | Mark an invoice paid or void. |


<a id="invoicesCreate"></a>
# **invoicesCreate**
> kotlin.Any invoicesCreate(invoicesCreateRequest)

Create a one-line draft invoice.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = InvoicesApi()
val invoicesCreateRequest : InvoicesCreateRequest =  // InvoicesCreateRequest | 
try {
    val result : kotlin.Any = apiInstance.invoicesCreate(invoicesCreateRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling InvoicesApi#invoicesCreate")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling InvoicesApi#invoicesCreate")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **invoicesCreateRequest** | [**InvoicesCreateRequest**](InvoicesCreateRequest.md)|  | |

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

<a id="invoicesDelete"></a>
# **invoicesDelete**
> kotlin.Any invoicesDelete(invoiceId)

Delete a draft invoice. Anything sent is voided instead, so numbering stays continuous.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = InvoicesApi()
val invoiceId : kotlin.String = invoiceId_example // kotlin.String | 
try {
    val result : kotlin.Any = apiInstance.invoicesDelete(invoiceId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling InvoicesApi#invoicesDelete")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling InvoicesApi#invoicesDelete")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **invoiceId** | **kotlin.String**|  | |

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

<a id="invoicesGet"></a>
# **invoicesGet**
> kotlin.Any invoicesGet(invoiceId)

One invoice in full: client, lines, tax, totals and dates.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = InvoicesApi()
val invoiceId : kotlin.String = invoiceId_example // kotlin.String | 
try {
    val result : kotlin.Any = apiInstance.invoicesGet(invoiceId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling InvoicesApi#invoicesGet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling InvoicesApi#invoicesGet")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **invoiceId** | **kotlin.String**|  | |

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

<a id="invoicesList"></a>
# **invoicesList**
> PagesList200Response invoicesList()

Invoices sent, and whether they were paid.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = InvoicesApi()
try {
    val result : PagesList200Response = apiInstance.invoicesList()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling InvoicesApi#invoicesList")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling InvoicesApi#invoicesList")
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

<a id="invoicesReplace"></a>
# **invoicesReplace**
> kotlin.Any invoicesReplace(invoiceId, invoicesReplaceRequest)

Rewrite a draft or sent invoice: client, lines, tax, notes, due date. Paid and void ones are fixed.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = InvoicesApi()
val invoiceId : kotlin.String = invoiceId_example // kotlin.String | 
val invoicesReplaceRequest : InvoicesReplaceRequest =  // InvoicesReplaceRequest | 
try {
    val result : kotlin.Any = apiInstance.invoicesReplace(invoiceId, invoicesReplaceRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling InvoicesApi#invoicesReplace")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling InvoicesApi#invoicesReplace")
    e.printStackTrace()
}
```

### Parameters
| **invoiceId** | **kotlin.String**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **invoicesReplaceRequest** | [**InvoicesReplaceRequest**](InvoicesReplaceRequest.md)|  | |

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

<a id="invoicesSend"></a>
# **invoicesSend**
> kotlin.Any invoicesSend(invoiceId)

Mark an invoice sent and email the client its link.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = InvoicesApi()
val invoiceId : kotlin.String = invoiceId_example // kotlin.String | 
try {
    val result : kotlin.Any = apiInstance.invoicesSend(invoiceId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling InvoicesApi#invoicesSend")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling InvoicesApi#invoicesSend")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **invoiceId** | **kotlin.String**|  | |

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

<a id="invoicesUpdate"></a>
# **invoicesUpdate**
> kotlin.Any invoicesUpdate(invoiceId, invoicesUpdateRequest)

Mark an invoice paid or void.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = InvoicesApi()
val invoiceId : kotlin.String = invoiceId_example // kotlin.String | 
val invoicesUpdateRequest : InvoicesUpdateRequest =  // InvoicesUpdateRequest | 
try {
    val result : kotlin.Any = apiInstance.invoicesUpdate(invoiceId, invoicesUpdateRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling InvoicesApi#invoicesUpdate")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling InvoicesApi#invoicesUpdate")
    e.printStackTrace()
}
```

### Parameters
| **invoiceId** | **kotlin.String**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **invoicesUpdateRequest** | [**InvoicesUpdateRequest**](InvoicesUpdateRequest.md)|  | |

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

