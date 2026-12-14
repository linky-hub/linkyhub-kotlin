# SiteApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**siteCheck**](SiteApi.md#siteCheck) | **GET** /site/check | Fetches your saved site address like a visitor and reports what would break the proxied page: status, redirects leaving the path, Set-Cookie, canonical mismatch, a CSP that blocks Linky Hub assets, and whether two assets from the HTML load. |
| [**siteGet**](SiteApi.md#siteGet) | **GET** /site | Serving the page on your own site: its address there (the canonical) and ready-made setups. A proxy must send the &#x60;x-linkhub-proxy: 1&#x60; header. |
| [**siteProxySnippet**](SiteApi.md#siteProxySnippet) | **GET** /site/proxy-snippet | One ready-made proxy setup for serving the page at a path on your site: nginx, cloudflare-worker, vercel, next, caddy (or iframe). Serves /path and /path/ without a redirect, rewrites redirects, strips Cookie/Authorization and Set-Cookie, answers only on your host. |
| [**siteUpdate**](SiteApi.md#siteUpdate) | **PUT** /site | Set where the page lives on your own site (Pro); search engines are pointed there. An empty siteUrl clears it. |


<a id="siteCheck"></a>
# **siteCheck**
> kotlin.Any siteCheck(url)

Fetches your saved site address like a visitor and reports what would break the proxied page: status, redirects leaving the path, Set-Cookie, canonical mismatch, a CSP that blocks Linky Hub assets, and whether two assets from the HTML load.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = SiteApi()
val url : java.net.URI = url_example // java.net.URI | 
try {
    val result : kotlin.Any = apiInstance.siteCheck(url)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling SiteApi#siteCheck")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SiteApi#siteCheck")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **url** | **java.net.URI**|  | [optional] |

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

<a id="siteGet"></a>
# **siteGet**
> kotlin.Any siteGet(path, subpages)

Serving the page on your own site: its address there (the canonical) and ready-made setups. A proxy must send the &#x60;x-linkhub-proxy: 1&#x60; header.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = SiteApi()
val path : kotlin.String = path_example // kotlin.String | 
val subpages : kotlin.Boolean = true // kotlin.Boolean | 
try {
    val result : kotlin.Any = apiInstance.siteGet(path, subpages)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling SiteApi#siteGet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SiteApi#siteGet")
    e.printStackTrace()
}
```

### Parameters
| **path** | **kotlin.String**|  | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **subpages** | **kotlin.Boolean**|  | [optional] |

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

<a id="siteProxySnippet"></a>
# **siteProxySnippet**
> kotlin.Any siteProxySnippet(platform, path, host, subpages)

One ready-made proxy setup for serving the page at a path on your site: nginx, cloudflare-worker, vercel, next, caddy (or iframe). Serves /path and /path/ without a redirect, rewrites redirects, strips Cookie/Authorization and Set-Cookie, answers only on your host.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = SiteApi()
val platform : kotlin.String = platform_example // kotlin.String | 
val path : kotlin.String = path_example // kotlin.String | 
val host : kotlin.String = host_example // kotlin.String | 
val subpages : kotlin.Boolean = true // kotlin.Boolean | 
try {
    val result : kotlin.Any = apiInstance.siteProxySnippet(platform, path, host, subpages)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling SiteApi#siteProxySnippet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SiteApi#siteProxySnippet")
    e.printStackTrace()
}
```

### Parameters
| **platform** | **kotlin.String**|  | [enum: nginx, cloudflare-worker, vercel, next, caddy, iframe] |
| **path** | **kotlin.String**|  | [optional] |
| **host** | **kotlin.String**|  | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **subpages** | **kotlin.Boolean**|  | [optional] |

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

<a id="siteUpdate"></a>
# **siteUpdate**
> kotlin.Any siteUpdate(siteUpdateRequest, idempotencyKey)

Set where the page lives on your own site (Pro); search engines are pointed there. An empty siteUrl clears it.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = SiteApi()
val siteUpdateRequest : SiteUpdateRequest =  // SiteUpdateRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.siteUpdate(siteUpdateRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling SiteApi#siteUpdate")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling SiteApi#siteUpdate")
    e.printStackTrace()
}
```

### Parameters
| **siteUpdateRequest** | [**SiteUpdateRequest**](SiteUpdateRequest.md)|  | |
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

