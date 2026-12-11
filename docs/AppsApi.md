# AppsApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**appsCreate**](AppsApi.md#appsCreate) | **POST** /apps | Register an OAuth app owned by this account. It starts in development. The response carries the client secret, once. |
| [**appsDelete**](AppsApi.md#appsDelete) | **DELETE** /apps/{appId} | Delete the app. Every token it holds stops working and every creator who connected it is disconnected. |
| [**appsGet**](AppsApi.md#appsGet) | **GET** /apps/{appId} | One of this account’s OAuth apps. |
| [**appsList**](AppsApi.md#appsList) | **GET** /apps | The OAuth apps this account registered, newest first, with client ids and redirect URIs. Never secrets. |
| [**appsRotateSecret**](AppsApi.md#appsRotateSecret) | **POST** /apps/{appId}/rotate-secret | A new client secret, returned once. The old one keeps working for 24 hours. |
| [**appsSubmit**](AppsApi.md#appsSubmit) | **POST** /apps/{appId}/submit | Ask Linky Hub to review the app. Once approved, any creator can connect it. |
| [**appsUpdate**](AppsApi.md#appsUpdate) | **PATCH** /apps/{appId} | Change an app’s listing and registration. Only the fields sent change; redirectUris and scopes replace the lists. |
| [**appsWebhookDelete**](AppsApi.md#appsWebhookDelete) | **DELETE** /apps/{appId}/webhook | Remove the app’s webhook. Deliveries stop. |
| [**appsWebhookGet**](AppsApi.md#appsWebhookGet) | **GET** /apps/{appId}/webhook | The app’s webhook: url, events, createdAt and lastDeliveryAt. Never the secret. 404 when none is set. |
| [**appsWebhookRotateSecret**](AppsApi.md#appsWebhookRotateSecret) | **POST** /apps/{appId}/webhook/rotate-secret | A new signing secret, returned once. Deliveries are signed with both secrets until previousSecretExpiresAt (24 hours). |
| [**appsWebhookSet**](AppsApi.md#appsWebhookSet) | **PUT** /apps/{appId}/webhook | Set the app’s one webhook URL and events (https on a public host). The signing secret (whsec_…) is returned only when the webhook is first created; it is null on later calls. |
| [**appsWebhookTest**](AppsApi.md#appsWebhookTest) | **POST** /apps/{appId}/webhook/test | Send one signed &#x60;ping&#x60; event to the webhook URL, about your own account. The answer describes the delivery attempt. |


<a id="appsCreate"></a>
# **appsCreate**
> kotlin.Any appsCreate(appsCreateRequest, idempotencyKey)

Register an OAuth app owned by this account. It starts in development. The response carries the client secret, once.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = AppsApi()
val appsCreateRequest : AppsCreateRequest =  // AppsCreateRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.appsCreate(appsCreateRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling AppsApi#appsCreate")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling AppsApi#appsCreate")
    e.printStackTrace()
}
```

### Parameters
| **appsCreateRequest** | [**AppsCreateRequest**](AppsCreateRequest.md)|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **idempotencyKey** | **kotlin.String**| A unique key per action (a UUID). A retry with the same key returns the first response (header &#x60;idempotent-replayed: true&#x60;) instead of running again; with a different request, a 409. Kept 24 hours. | [optional] |

### Return type

[**kotlin.Any**](kotlin.Any.md)

### Authorization


Configure personalKey:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a id="appsDelete"></a>
# **appsDelete**
> kotlin.Any appsDelete(appId, idempotencyKey)

Delete the app. Every token it holds stops working and every creator who connected it is disconnected.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = AppsApi()
val appId : kotlin.String = appId_example // kotlin.String | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.appsDelete(appId, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling AppsApi#appsDelete")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling AppsApi#appsDelete")
    e.printStackTrace()
}
```

### Parameters
| **appId** | **kotlin.String**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **idempotencyKey** | **kotlin.String**| A unique key per action (a UUID). A retry with the same key returns the first response (header &#x60;idempotent-replayed: true&#x60;) instead of running again; with a different request, a 409. Kept 24 hours. | [optional] |

### Return type

[**kotlin.Any**](kotlin.Any.md)

### Authorization


Configure personalKey:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a id="appsGet"></a>
# **appsGet**
> kotlin.Any appsGet(appId)

One of this account’s OAuth apps.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = AppsApi()
val appId : kotlin.String = appId_example // kotlin.String | 
try {
    val result : kotlin.Any = apiInstance.appsGet(appId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling AppsApi#appsGet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling AppsApi#appsGet")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **appId** | **kotlin.String**|  | |

### Return type

[**kotlin.Any**](kotlin.Any.md)

### Authorization


Configure personalKey:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a id="appsList"></a>
# **appsList**
> PagesList200Response appsList()

The OAuth apps this account registered, newest first, with client ids and redirect URIs. Never secrets.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = AppsApi()
try {
    val result : PagesList200Response = apiInstance.appsList()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling AppsApi#appsList")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling AppsApi#appsList")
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

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a id="appsRotateSecret"></a>
# **appsRotateSecret**
> kotlin.Any appsRotateSecret(appId, idempotencyKey)

A new client secret, returned once. The old one keeps working for 24 hours.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = AppsApi()
val appId : kotlin.String = appId_example // kotlin.String | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.appsRotateSecret(appId, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling AppsApi#appsRotateSecret")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling AppsApi#appsRotateSecret")
    e.printStackTrace()
}
```

### Parameters
| **appId** | **kotlin.String**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **idempotencyKey** | **kotlin.String**| A unique key per action (a UUID). A retry with the same key returns the first response (header &#x60;idempotent-replayed: true&#x60;) instead of running again; with a different request, a 409. Kept 24 hours. | [optional] |

### Return type

[**kotlin.Any**](kotlin.Any.md)

### Authorization


Configure personalKey:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a id="appsSubmit"></a>
# **appsSubmit**
> kotlin.Any appsSubmit(appId, idempotencyKey)

Ask Linky Hub to review the app. Once approved, any creator can connect it.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = AppsApi()
val appId : kotlin.String = appId_example // kotlin.String | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.appsSubmit(appId, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling AppsApi#appsSubmit")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling AppsApi#appsSubmit")
    e.printStackTrace()
}
```

### Parameters
| **appId** | **kotlin.String**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **idempotencyKey** | **kotlin.String**| A unique key per action (a UUID). A retry with the same key returns the first response (header &#x60;idempotent-replayed: true&#x60;) instead of running again; with a different request, a 409. Kept 24 hours. | [optional] |

### Return type

[**kotlin.Any**](kotlin.Any.md)

### Authorization


Configure personalKey:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a id="appsUpdate"></a>
# **appsUpdate**
> kotlin.Any appsUpdate(appId, appsUpdateRequest, idempotencyKey)

Change an app’s listing and registration. Only the fields sent change; redirectUris and scopes replace the lists.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = AppsApi()
val appId : kotlin.String = appId_example // kotlin.String | 
val appsUpdateRequest : AppsUpdateRequest =  // AppsUpdateRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.appsUpdate(appId, appsUpdateRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling AppsApi#appsUpdate")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling AppsApi#appsUpdate")
    e.printStackTrace()
}
```

### Parameters
| **appId** | **kotlin.String**|  | |
| **appsUpdateRequest** | [**AppsUpdateRequest**](AppsUpdateRequest.md)|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **idempotencyKey** | **kotlin.String**| A unique key per action (a UUID). A retry with the same key returns the first response (header &#x60;idempotent-replayed: true&#x60;) instead of running again; with a different request, a 409. Kept 24 hours. | [optional] |

### Return type

[**kotlin.Any**](kotlin.Any.md)

### Authorization


Configure personalKey:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a id="appsWebhookDelete"></a>
# **appsWebhookDelete**
> kotlin.Any appsWebhookDelete(appId, idempotencyKey)

Remove the app’s webhook. Deliveries stop.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = AppsApi()
val appId : kotlin.String = appId_example // kotlin.String | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.appsWebhookDelete(appId, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling AppsApi#appsWebhookDelete")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling AppsApi#appsWebhookDelete")
    e.printStackTrace()
}
```

### Parameters
| **appId** | **kotlin.String**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **idempotencyKey** | **kotlin.String**| A unique key per action (a UUID). A retry with the same key returns the first response (header &#x60;idempotent-replayed: true&#x60;) instead of running again; with a different request, a 409. Kept 24 hours. | [optional] |

### Return type

[**kotlin.Any**](kotlin.Any.md)

### Authorization


Configure personalKey:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a id="appsWebhookGet"></a>
# **appsWebhookGet**
> kotlin.Any appsWebhookGet(appId)

The app’s webhook: url, events, createdAt and lastDeliveryAt. Never the secret. 404 when none is set.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = AppsApi()
val appId : kotlin.String = appId_example // kotlin.String | 
try {
    val result : kotlin.Any = apiInstance.appsWebhookGet(appId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling AppsApi#appsWebhookGet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling AppsApi#appsWebhookGet")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **appId** | **kotlin.String**|  | |

### Return type

[**kotlin.Any**](kotlin.Any.md)

### Authorization


Configure personalKey:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a id="appsWebhookRotateSecret"></a>
# **appsWebhookRotateSecret**
> kotlin.Any appsWebhookRotateSecret(appId, idempotencyKey)

A new signing secret, returned once. Deliveries are signed with both secrets until previousSecretExpiresAt (24 hours).

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = AppsApi()
val appId : kotlin.String = appId_example // kotlin.String | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.appsWebhookRotateSecret(appId, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling AppsApi#appsWebhookRotateSecret")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling AppsApi#appsWebhookRotateSecret")
    e.printStackTrace()
}
```

### Parameters
| **appId** | **kotlin.String**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **idempotencyKey** | **kotlin.String**| A unique key per action (a UUID). A retry with the same key returns the first response (header &#x60;idempotent-replayed: true&#x60;) instead of running again; with a different request, a 409. Kept 24 hours. | [optional] |

### Return type

[**kotlin.Any**](kotlin.Any.md)

### Authorization


Configure personalKey:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a id="appsWebhookSet"></a>
# **appsWebhookSet**
> kotlin.Any appsWebhookSet(appId, appsWebhookSetRequest, idempotencyKey)

Set the app’s one webhook URL and events (https on a public host). The signing secret (whsec_…) is returned only when the webhook is first created; it is null on later calls.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = AppsApi()
val appId : kotlin.String = appId_example // kotlin.String | 
val appsWebhookSetRequest : AppsWebhookSetRequest =  // AppsWebhookSetRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.appsWebhookSet(appId, appsWebhookSetRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling AppsApi#appsWebhookSet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling AppsApi#appsWebhookSet")
    e.printStackTrace()
}
```

### Parameters
| **appId** | **kotlin.String**|  | |
| **appsWebhookSetRequest** | [**AppsWebhookSetRequest**](AppsWebhookSetRequest.md)|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **idempotencyKey** | **kotlin.String**| A unique key per action (a UUID). A retry with the same key returns the first response (header &#x60;idempotent-replayed: true&#x60;) instead of running again; with a different request, a 409. Kept 24 hours. | [optional] |

### Return type

[**kotlin.Any**](kotlin.Any.md)

### Authorization


Configure personalKey:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a id="appsWebhookTest"></a>
# **appsWebhookTest**
> kotlin.Any appsWebhookTest(appId, idempotencyKey)

Send one signed &#x60;ping&#x60; event to the webhook URL, about your own account. The answer describes the delivery attempt.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = AppsApi()
val appId : kotlin.String = appId_example // kotlin.String | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.appsWebhookTest(appId, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling AppsApi#appsWebhookTest")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling AppsApi#appsWebhookTest")
    e.printStackTrace()
}
```

### Parameters
| **appId** | **kotlin.String**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **idempotencyKey** | **kotlin.String**| A unique key per action (a UUID). A retry with the same key returns the first response (header &#x60;idempotent-replayed: true&#x60;) instead of running again; with a different request, a 409. Kept 24 hours. | [optional] |

### Return type

[**kotlin.Any**](kotlin.Any.md)

### Authorization


Configure personalKey:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

