# PagesApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**pagesApplyTemplate**](PagesApi.md#pagesApplyTemplate) | **POST** /pages/{pageId}/template | Replace a page’s theme and blocks with a template’s. The old page is kept as a revision. |
| [**pagesList**](PagesApi.md#pagesList) | **GET** /pages | The creator’s pages and the blocks on each, in display order. |
| [**pagesLock**](PagesApi.md#pagesLock) | **PUT** /pages/{pageId}/lock | Password-protect a page. Omit password to change only the hint; null removes the lock. |
| [**pagesMain**](PagesApi.md#pagesMain) | **GET** /page | The main page in editing order, with its blocks and links. |
| [**pagesPublish**](PagesApi.md#pagesPublish) | **POST** /pages/{pageId}/publish | Put a page on the public internet. |
| [**pagesSettings**](PagesApi.md#pagesSettings) | **GET** /pages/{pageId}/settings | A page’s search title and description, custom CSS, branding, password lock and per-block audiences. |
| [**pagesTheme**](PagesApi.md#pagesTheme) | **PUT** /pages/{pageId}/theme | Replace a page’s theme: layout, colours, background and font, as pages.main returns it. |
| [**pagesUnpublish**](PagesApi.md#pagesUnpublish) | **POST** /pages/{pageId}/unpublish | Take a page offline. |
| [**pagesUpdate**](PagesApi.md#pagesUpdate) | **PATCH** /pages/{pageId} | Change a page’s search title and description, custom CSS (Pro), or hide Linky Hub branding (Pro). |


<a id="pagesApplyTemplate"></a>
# **pagesApplyTemplate**
> kotlin.Any pagesApplyTemplate(pageId, pagesApplyTemplateRequest)

Replace a page’s theme and blocks with a template’s. The old page is kept as a revision.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = PagesApi()
val pageId : kotlin.String = pageId_example // kotlin.String | 
val pagesApplyTemplateRequest : PagesApplyTemplateRequest =  // PagesApplyTemplateRequest | 
try {
    val result : kotlin.Any = apiInstance.pagesApplyTemplate(pageId, pagesApplyTemplateRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling PagesApi#pagesApplyTemplate")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling PagesApi#pagesApplyTemplate")
    e.printStackTrace()
}
```

### Parameters
| **pageId** | **kotlin.String**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **pagesApplyTemplateRequest** | [**PagesApplyTemplateRequest**](PagesApplyTemplateRequest.md)|  | |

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

<a id="pagesList"></a>
# **pagesList**
> PagesList200Response pagesList()

The creator’s pages and the blocks on each, in display order.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = PagesApi()
try {
    val result : PagesList200Response = apiInstance.pagesList()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling PagesApi#pagesList")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling PagesApi#pagesList")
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

<a id="pagesLock"></a>
# **pagesLock**
> kotlin.Any pagesLock(pageId, pagesLockRequest)

Password-protect a page. Omit password to change only the hint; null removes the lock.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = PagesApi()
val pageId : kotlin.String = pageId_example // kotlin.String | 
val pagesLockRequest : PagesLockRequest =  // PagesLockRequest | 
try {
    val result : kotlin.Any = apiInstance.pagesLock(pageId, pagesLockRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling PagesApi#pagesLock")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling PagesApi#pagesLock")
    e.printStackTrace()
}
```

### Parameters
| **pageId** | **kotlin.String**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **pagesLockRequest** | [**PagesLockRequest**](PagesLockRequest.md)|  | |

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

<a id="pagesMain"></a>
# **pagesMain**
> kotlin.Any pagesMain()

The main page in editing order, with its blocks and links.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = PagesApi()
try {
    val result : kotlin.Any = apiInstance.pagesMain()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling PagesApi#pagesMain")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling PagesApi#pagesMain")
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

<a id="pagesPublish"></a>
# **pagesPublish**
> kotlin.Any pagesPublish(pageId)

Put a page on the public internet.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = PagesApi()
val pageId : kotlin.String = pageId_example // kotlin.String | 
try {
    val result : kotlin.Any = apiInstance.pagesPublish(pageId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling PagesApi#pagesPublish")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling PagesApi#pagesPublish")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **pageId** | **kotlin.String**|  | |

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

<a id="pagesSettings"></a>
# **pagesSettings**
> kotlin.Any pagesSettings(pageId)

A page’s search title and description, custom CSS, branding, password lock and per-block audiences.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = PagesApi()
val pageId : kotlin.String = pageId_example // kotlin.String | 
try {
    val result : kotlin.Any = apiInstance.pagesSettings(pageId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling PagesApi#pagesSettings")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling PagesApi#pagesSettings")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **pageId** | **kotlin.String**|  | |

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

<a id="pagesTheme"></a>
# **pagesTheme**
> kotlin.Any pagesTheme(pageId, pagesThemeRequest)

Replace a page’s theme: layout, colours, background and font, as pages.main returns it.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = PagesApi()
val pageId : kotlin.String = pageId_example // kotlin.String | 
val pagesThemeRequest : PagesThemeRequest =  // PagesThemeRequest | 
try {
    val result : kotlin.Any = apiInstance.pagesTheme(pageId, pagesThemeRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling PagesApi#pagesTheme")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling PagesApi#pagesTheme")
    e.printStackTrace()
}
```

### Parameters
| **pageId** | **kotlin.String**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **pagesThemeRequest** | [**PagesThemeRequest**](PagesThemeRequest.md)|  | |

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

<a id="pagesUnpublish"></a>
# **pagesUnpublish**
> kotlin.Any pagesUnpublish(pageId)

Take a page offline.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = PagesApi()
val pageId : kotlin.String = pageId_example // kotlin.String | 
try {
    val result : kotlin.Any = apiInstance.pagesUnpublish(pageId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling PagesApi#pagesUnpublish")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling PagesApi#pagesUnpublish")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **pageId** | **kotlin.String**|  | |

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

<a id="pagesUpdate"></a>
# **pagesUpdate**
> kotlin.Any pagesUpdate(pageId, pagesUpdateRequest)

Change a page’s search title and description, custom CSS (Pro), or hide Linky Hub branding (Pro).

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = PagesApi()
val pageId : kotlin.String = pageId_example // kotlin.String | 
val pagesUpdateRequest : PagesUpdateRequest =  // PagesUpdateRequest | 
try {
    val result : kotlin.Any = apiInstance.pagesUpdate(pageId, pagesUpdateRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling PagesApi#pagesUpdate")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling PagesApi#pagesUpdate")
    e.printStackTrace()
}
```

### Parameters
| **pageId** | **kotlin.String**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **pagesUpdateRequest** | [**PagesUpdateRequest**](PagesUpdateRequest.md)|  | |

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

