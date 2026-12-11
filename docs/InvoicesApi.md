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
> kotlin.Any invoicesCreate(invoicesCreateRequest, idempotencyKey)

Create a one-line draft invoice.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = InvoicesApi()
val invoicesCreateRequest : InvoicesCreateRequest =  // InvoicesCreateRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.invoicesCreate(invoicesCreateRequest, idempotencyKey)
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
| **invoicesCreateRequest** | [**InvoicesCreateRequest**](InvoicesCreateRequest.md)|  | |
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

<a id="invoicesDelete"></a>
# **invoicesDelete**
> kotlin.Any invoicesDelete(invoiceId, idempotencyKey)

Delete a draft invoice. Anything sent is voided instead, so numbering stays continuous.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = InvoicesApi()
val invoiceId : kotlin.String = invoiceId_example // kotlin.String | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.invoicesDelete(invoiceId, idempotencyKey)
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
| **invoiceId** | **kotlin.String**|  | |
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
> kotlin.Any invoicesReplace(invoiceId, invoicesReplaceRequest, idempotencyKey)

Rewrite a draft or sent invoice: client, lines, tax, notes, due date. Paid and void ones are fixed.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = InvoicesApi()
val invoiceId : kotlin.String = invoiceId_example // kotlin.String | 
val invoicesReplaceRequest : InvoicesReplaceRequest =  // InvoicesReplaceRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.invoicesReplace(invoiceId, invoicesReplaceRequest, idempotencyKey)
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
| **invoicesReplaceRequest** | [**InvoicesReplaceRequest**](InvoicesReplaceRequest.md)|  | |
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

<a id="invoicesSend"></a>
# **invoicesSend**
> kotlin.Any invoicesSend(invoiceId, idempotencyKey)

Mark an invoice sent and email the client its link.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = InvoicesApi()
val invoiceId : kotlin.String = invoiceId_example // kotlin.String | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.invoicesSend(invoiceId, idempotencyKey)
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
| **invoiceId** | **kotlin.String**|  | |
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

<a id="invoicesUpdate"></a>
# **invoicesUpdate**
> kotlin.Any invoicesUpdate(invoiceId, invoicesUpdateRequest, idempotencyKey)

Mark an invoice paid or void.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = InvoicesApi()
val invoiceId : kotlin.String = invoiceId_example // kotlin.String | 
val invoicesUpdateRequest : InvoicesUpdateRequest =  // InvoicesUpdateRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.invoicesUpdate(invoiceId, invoicesUpdateRequest, idempotencyKey)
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
| **invoicesUpdateRequest** | [**InvoicesUpdateRequest**](InvoicesUpdateRequest.md)|  | |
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

