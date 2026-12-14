# PagesApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**pagesApply**](PagesApi.md#pagesApply) | **POST** /pages/{pageId}/apply | Make the page match a spec in one transaction, keeping the old page as a revision (draft: true writes blocks, theme, profile and SEO to the draft and returns previewUrl and draftUpdatedAt; site and settings are live-only and come back in warnings). Applying the same spec twice changes nothing. |
| [**pagesApplyTemplate**](PagesApi.md#pagesApplyTemplate) | **POST** /pages/{pageId}/template | Replace a page’s theme and blocks with a template’s (mode full, the default), or only its design (mode themeOnly). The old page is kept as a revision. |
| [**pagesClickWebhookGet**](PagesApi.md#pagesClickWebhookGet) | **GET** /pages/{pageId}/click-webhook | The page’s outgoing click webhook: its URL, and the secret masked (null when none). |
| [**pagesClickWebhookRotate**](PagesApi.md#pagesClickWebhookRotate) | **POST** /pages/{pageId}/click-webhook/rotate | Replace the click webhook’s secret; the new one is returned once and the old one stops working. |
| [**pagesClickWebhookSet**](PagesApi.md#pagesClickWebhookSet) | **PUT** /pages/{pageId}/click-webhook | Send link clicks on this page to your URL, batched (POST JSON {event:\&quot;link.clicked\&quot;, events:[{pageId, blockId, blockKey, url, referrer, country, device, ts}]}), signed Standard Webhooks style (webhook-id, webhook-timestamp, webhook-signature: v1,&lt;base64 HMAC-SHA256 of id.timestamp.body&gt;; reject timestamps over 5 minutes off). The body-only x-linkyhub-signature: sha256&#x3D;&lt;hex&gt; is deprecated. A new secret is returned in full once; null url removes the webhook. |
| [**pagesClickWebhookTest**](PagesApi.md#pagesClickWebhookTest) | **POST** /pages/{pageId}/click-webhook/test | Send one sample signed link.clicked batch to the webhook now and report the HTTP status it got. |
| [**pagesExport**](PagesApi.md#pagesExport) | **GET** /pages/{pageId}/export | The live page as a spec. Blocks without a key are given one (&#x60;link-1&#x60;, …) and it is saved, so applying the export changes nothing. |
| [**pagesList**](PagesApi.md#pagesList) | **GET** /pages | The creator’s pages and the blocks on each, in display order. |
| [**pagesLock**](PagesApi.md#pagesLock) | **PUT** /pages/{pageId}/lock | Password-protect a page. Omit password to change only the hint; null removes the lock. |
| [**pagesMain**](PagesApi.md#pagesMain) | **GET** /page | The main page in editing order, with its blocks and links. |
| [**pagesMotion**](PagesApi.md#pagesMotion) | **PUT** /pages/{pageId}/motion | Page motion: level (none, subtle, full; reduced-motion visitors always get none), reveal blocks on scroll, scroll progress bar, a skippable intro, a desktop cursor (dot, ring, glow, emoji), a cursor trail and a light/dark switch. Replaces the whole set; omitted keys are off. |
| [**pagesPlan**](PagesApi.md#pagesPlan) | **POST** /pages/{pageId}/plan | What applying a spec would change, block by block (matched by key), without changing anything. 422 lists every invalid path. |
| [**pagesPublish**](PagesApi.md#pagesPublish) | **POST** /pages/{pageId}/publish | Put a page on the public internet. |
| [**pagesRender**](PagesApi.md#pagesRender) | **GET** /pages/{pageId}/render | The page as an image (PNG or WebP bytes; over MCP, image content): draft or live, at a viewport width, full height or cropped, light or dark. A still frame: no motion, animated backgrounds as a representative frame, embeds as their poster. Rendered server-side without a browser; cached for a day per page version and parameters. Rate-limited on cache misses. |
| [**pagesResponsive**](PagesApi.md#pagesResponsive) | **PUT** /pages/{pageId}/responsive | Theme per device (mobile &lt; 768px ≤ desktop): a different background (type, colour, image, video, config), type scale (nameSize, bodySize, buttonSize, headingSize, bioSize, captionSize, headingWeight, headingLetterSpacing, lineHeight, letterSpacing) and content maxWidth. Replaces the whole overlay; {} clears it. Applied with CSS, so cached pages are right on first paint. |
| [**pagesSettings**](PagesApi.md#pagesSettings) | **GET** /pages/{pageId}/settings | A page’s search title and description, custom CSS, branding, password lock and per-block audiences. |
| [**pagesTheme**](PagesApi.md#pagesTheme) | **PUT** /pages/{pageId}/theme | Replace a page’s theme: layout, colours, background and font, as pages.main returns it. |
| [**pagesUnpublish**](PagesApi.md#pagesUnpublish) | **POST** /pages/{pageId}/unpublish | Take a page offline. |
| [**pagesUpdate**](PagesApi.md#pagesUpdate) | **PATCH** /pages/{pageId} | Change a page’s search title, description and share image (ogImageUrl), link defaults (rel/SEO, direct vs tracked routing, UTM template), custom CSS (Pro), or hide Linky Hub branding (Pro). |


<a id="pagesApply"></a>
# **pagesApply**
> kotlin.Any pagesApply(pageId, pagesApplyRequest, idempotencyKey)

Make the page match a spec in one transaction, keeping the old page as a revision (draft: true writes blocks, theme, profile and SEO to the draft and returns previewUrl and draftUpdatedAt; site and settings are live-only and come back in warnings). Applying the same spec twice changes nothing.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = PagesApi()
val pageId : kotlin.String = pageId_example // kotlin.String | 
val pagesApplyRequest : PagesApplyRequest =  // PagesApplyRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.pagesApply(pageId, pagesApplyRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling PagesApi#pagesApply")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling PagesApi#pagesApply")
    e.printStackTrace()
}
```

### Parameters
| **pageId** | **kotlin.String**|  | |
| **pagesApplyRequest** | [**PagesApplyRequest**](PagesApplyRequest.md)|  | |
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

<a id="pagesApplyTemplate"></a>
# **pagesApplyTemplate**
> kotlin.Any pagesApplyTemplate(pageId, pagesApplyTemplateRequest, idempotencyKey)

Replace a page’s theme and blocks with a template’s (mode full, the default), or only its design (mode themeOnly). The old page is kept as a revision.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = PagesApi()
val pageId : kotlin.String = pageId_example // kotlin.String | 
val pagesApplyTemplateRequest : PagesApplyTemplateRequest =  // PagesApplyTemplateRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.pagesApplyTemplate(pageId, pagesApplyTemplateRequest, idempotencyKey)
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
| **pagesApplyTemplateRequest** | [**PagesApplyTemplateRequest**](PagesApplyTemplateRequest.md)|  | |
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

<a id="pagesClickWebhookGet"></a>
# **pagesClickWebhookGet**
> kotlin.Any pagesClickWebhookGet(pageId)

The page’s outgoing click webhook: its URL, and the secret masked (null when none).

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = PagesApi()
val pageId : kotlin.String = pageId_example // kotlin.String | 
try {
    val result : kotlin.Any = apiInstance.pagesClickWebhookGet(pageId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling PagesApi#pagesClickWebhookGet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling PagesApi#pagesClickWebhookGet")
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

<a id="pagesClickWebhookRotate"></a>
# **pagesClickWebhookRotate**
> kotlin.Any pagesClickWebhookRotate(pageId, idempotencyKey)

Replace the click webhook’s secret; the new one is returned once and the old one stops working.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = PagesApi()
val pageId : kotlin.String = pageId_example // kotlin.String | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.pagesClickWebhookRotate(pageId, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling PagesApi#pagesClickWebhookRotate")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling PagesApi#pagesClickWebhookRotate")
    e.printStackTrace()
}
```

### Parameters
| **pageId** | **kotlin.String**|  | |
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

<a id="pagesClickWebhookSet"></a>
# **pagesClickWebhookSet**
> kotlin.Any pagesClickWebhookSet(pageId, pagesClickWebhookSetRequest, idempotencyKey)

Send link clicks on this page to your URL, batched (POST JSON {event:\&quot;link.clicked\&quot;, events:[{pageId, blockId, blockKey, url, referrer, country, device, ts}]}), signed Standard Webhooks style (webhook-id, webhook-timestamp, webhook-signature: v1,&lt;base64 HMAC-SHA256 of id.timestamp.body&gt;; reject timestamps over 5 minutes off). The body-only x-linkyhub-signature: sha256&#x3D;&lt;hex&gt; is deprecated. A new secret is returned in full once; null url removes the webhook.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = PagesApi()
val pageId : kotlin.String = pageId_example // kotlin.String | 
val pagesClickWebhookSetRequest : PagesClickWebhookSetRequest =  // PagesClickWebhookSetRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.pagesClickWebhookSet(pageId, pagesClickWebhookSetRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling PagesApi#pagesClickWebhookSet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling PagesApi#pagesClickWebhookSet")
    e.printStackTrace()
}
```

### Parameters
| **pageId** | **kotlin.String**|  | |
| **pagesClickWebhookSetRequest** | [**PagesClickWebhookSetRequest**](PagesClickWebhookSetRequest.md)|  | |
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

<a id="pagesClickWebhookTest"></a>
# **pagesClickWebhookTest**
> kotlin.Any pagesClickWebhookTest(pageId, idempotencyKey)

Send one sample signed link.clicked batch to the webhook now and report the HTTP status it got.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = PagesApi()
val pageId : kotlin.String = pageId_example // kotlin.String | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.pagesClickWebhookTest(pageId, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling PagesApi#pagesClickWebhookTest")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling PagesApi#pagesClickWebhookTest")
    e.printStackTrace()
}
```

### Parameters
| **pageId** | **kotlin.String**|  | |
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

<a id="pagesExport"></a>
# **pagesExport**
> kotlin.Any pagesExport(pageId)

The live page as a spec. Blocks without a key are given one (&#x60;link-1&#x60;, …) and it is saved, so applying the export changes nothing.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = PagesApi()
val pageId : kotlin.String = pageId_example // kotlin.String | 
try {
    val result : kotlin.Any = apiInstance.pagesExport(pageId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling PagesApi#pagesExport")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling PagesApi#pagesExport")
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
> kotlin.Any pagesLock(pageId, pagesLockRequest, idempotencyKey)

Password-protect a page. Omit password to change only the hint; null removes the lock.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = PagesApi()
val pageId : kotlin.String = pageId_example // kotlin.String | 
val pagesLockRequest : PagesLockRequest =  // PagesLockRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.pagesLock(pageId, pagesLockRequest, idempotencyKey)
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
| **pagesLockRequest** | [**PagesLockRequest**](PagesLockRequest.md)|  | |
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

<a id="pagesMotion"></a>
# **pagesMotion**
> kotlin.Any pagesMotion(pageId, pagesMotionRequest, idempotencyKey)

Page motion: level (none, subtle, full; reduced-motion visitors always get none), reveal blocks on scroll, scroll progress bar, a skippable intro, a desktop cursor (dot, ring, glow, emoji), a cursor trail and a light/dark switch. Replaces the whole set; omitted keys are off.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = PagesApi()
val pageId : kotlin.String = pageId_example // kotlin.String | 
val pagesMotionRequest : PagesMotionRequest =  // PagesMotionRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.pagesMotion(pageId, pagesMotionRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling PagesApi#pagesMotion")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling PagesApi#pagesMotion")
    e.printStackTrace()
}
```

### Parameters
| **pageId** | **kotlin.String**|  | |
| **pagesMotionRequest** | [**PagesMotionRequest**](PagesMotionRequest.md)|  | |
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

<a id="pagesPlan"></a>
# **pagesPlan**
> kotlin.Any pagesPlan(pageId, pagesPlanRequest, idempotencyKey)

What applying a spec would change, block by block (matched by key), without changing anything. 422 lists every invalid path.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = PagesApi()
val pageId : kotlin.String = pageId_example // kotlin.String | 
val pagesPlanRequest : PagesPlanRequest =  // PagesPlanRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.pagesPlan(pageId, pagesPlanRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling PagesApi#pagesPlan")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling PagesApi#pagesPlan")
    e.printStackTrace()
}
```

### Parameters
| **pageId** | **kotlin.String**|  | |
| **pagesPlanRequest** | [**PagesPlanRequest**](PagesPlanRequest.md)|  | |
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

<a id="pagesPublish"></a>
# **pagesPublish**
> kotlin.Any pagesPublish(pageId, idempotencyKey)

Put a page on the public internet.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = PagesApi()
val pageId : kotlin.String = pageId_example // kotlin.String | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.pagesPublish(pageId, idempotencyKey)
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
| **pageId** | **kotlin.String**|  | |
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

<a id="pagesRender"></a>
# **pagesRender**
> kotlin.Any pagesRender(pageId, draft, width, height, scheme, format, freeze)

The page as an image (PNG or WebP bytes; over MCP, image content): draft or live, at a viewport width, full height or cropped, light or dark. A still frame: no motion, animated backgrounds as a representative frame, embeds as their poster. Rendered server-side without a browser; cached for a day per page version and parameters. Rate-limited on cache misses.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = PagesApi()
val pageId : kotlin.String = pageId_example // kotlin.String | 
val draft : kotlin.Boolean = true // kotlin.Boolean | 
val width : kotlin.Int = 56 // kotlin.Int | 
val height : kotlin.Int = 56 // kotlin.Int | 
val scheme : kotlin.String = scheme_example // kotlin.String | 
val format : kotlin.String = format_example // kotlin.String | 
val freeze : kotlin.Boolean = true // kotlin.Boolean | 
try {
    val result : kotlin.Any = apiInstance.pagesRender(pageId, draft, width, height, scheme, format, freeze)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling PagesApi#pagesRender")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling PagesApi#pagesRender")
    e.printStackTrace()
}
```

### Parameters
| **pageId** | **kotlin.String**|  | |
| **draft** | **kotlin.Boolean**|  | [optional] |
| **width** | **kotlin.Int**|  | [optional] |
| **height** | **kotlin.Int**|  | [optional] |
| **scheme** | **kotlin.String**|  | [optional] [enum: light, dark] |
| **format** | **kotlin.String**|  | [optional] [enum: png, webp] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **freeze** | **kotlin.Boolean**|  | [optional] |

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

<a id="pagesResponsive"></a>
# **pagesResponsive**
> kotlin.Any pagesResponsive(pageId, pagesResponsiveRequest, idempotencyKey)

Theme per device (mobile &lt; 768px ≤ desktop): a different background (type, colour, image, video, config), type scale (nameSize, bodySize, buttonSize, headingSize, bioSize, captionSize, headingWeight, headingLetterSpacing, lineHeight, letterSpacing) and content maxWidth. Replaces the whole overlay; {} clears it. Applied with CSS, so cached pages are right on first paint.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = PagesApi()
val pageId : kotlin.String = pageId_example // kotlin.String | 
val pagesResponsiveRequest : PagesResponsiveRequest =  // PagesResponsiveRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.pagesResponsive(pageId, pagesResponsiveRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling PagesApi#pagesResponsive")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling PagesApi#pagesResponsive")
    e.printStackTrace()
}
```

### Parameters
| **pageId** | **kotlin.String**|  | |
| **pagesResponsiveRequest** | [**PagesResponsiveRequest**](PagesResponsiveRequest.md)|  | |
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
> kotlin.Any pagesTheme(pageId, pagesThemeRequest, idempotencyKey)

Replace a page’s theme: layout, colours, background and font, as pages.main returns it.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = PagesApi()
val pageId : kotlin.String = pageId_example // kotlin.String | 
val pagesThemeRequest : PagesThemeRequest =  // PagesThemeRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.pagesTheme(pageId, pagesThemeRequest, idempotencyKey)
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
| **pagesThemeRequest** | [**PagesThemeRequest**](PagesThemeRequest.md)|  | |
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

<a id="pagesUnpublish"></a>
# **pagesUnpublish**
> kotlin.Any pagesUnpublish(pageId, idempotencyKey)

Take a page offline.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = PagesApi()
val pageId : kotlin.String = pageId_example // kotlin.String | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.pagesUnpublish(pageId, idempotencyKey)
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
| **pageId** | **kotlin.String**|  | |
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

<a id="pagesUpdate"></a>
# **pagesUpdate**
> kotlin.Any pagesUpdate(pageId, pagesUpdateRequest, idempotencyKey)

Change a page’s search title, description and share image (ogImageUrl), link defaults (rel/SEO, direct vs tracked routing, UTM template), custom CSS (Pro), or hide Linky Hub branding (Pro).

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = PagesApi()
val pageId : kotlin.String = pageId_example // kotlin.String | 
val pagesUpdateRequest : PagesUpdateRequest =  // PagesUpdateRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.pagesUpdate(pageId, pagesUpdateRequest, idempotencyKey)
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
| **pagesUpdateRequest** | [**PagesUpdateRequest**](PagesUpdateRequest.md)|  | |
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

