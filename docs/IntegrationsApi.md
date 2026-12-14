# IntegrationsApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**integrationsDelete**](IntegrationsApi.md#integrationsDelete) | **DELETE** /integrations/{provider} | Disconnect a newsletter integration. |
| [**integrationsList**](IntegrationsApi.md#integrationsList) | **GET** /integrations | Newsletter tools new subscribers are copied to, with their last sync. Never the credentials. |
| [**integrationsSet**](IntegrationsApi.md#integrationsSet) | **PUT** /integrations/{provider} | Connect or replace a newsletter integration (paid plans). Webhooks must be https on a public host. |


<a id="integrationsDelete"></a>
# **integrationsDelete**
> kotlin.Any integrationsDelete(provider, idempotencyKey)

Disconnect a newsletter integration.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = IntegrationsApi()
val provider : kotlin.String = provider_example // kotlin.String | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.integrationsDelete(provider, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling IntegrationsApi#integrationsDelete")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling IntegrationsApi#integrationsDelete")
    e.printStackTrace()
}
```

### Parameters
| **provider** | **kotlin.String**|  | [enum: MAILCHIMP, CONVERTKIT, BEEHIIV, WEBHOOK, KLAVIYO, MAILERLITE, FLODESK] |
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

<a id="integrationsList"></a>
# **integrationsList**
> PagesList200Response integrationsList()

Newsletter tools new subscribers are copied to, with their last sync. Never the credentials.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = IntegrationsApi()
try {
    val result : PagesList200Response = apiInstance.integrationsList()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling IntegrationsApi#integrationsList")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling IntegrationsApi#integrationsList")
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

<a id="integrationsSet"></a>
# **integrationsSet**
> kotlin.Any integrationsSet(provider, integrationsSetRequest, idempotencyKey)

Connect or replace a newsletter integration (paid plans). Webhooks must be https on a public host.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = IntegrationsApi()
val provider : kotlin.String = provider_example // kotlin.String | 
val integrationsSetRequest : IntegrationsSetRequest =  // IntegrationsSetRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.integrationsSet(provider, integrationsSetRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling IntegrationsApi#integrationsSet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling IntegrationsApi#integrationsSet")
    e.printStackTrace()
}
```

### Parameters
| **provider** | **kotlin.String**|  | [enum: MAILCHIMP, CONVERTKIT, BEEHIIV, WEBHOOK, KLAVIYO, MAILERLITE, FLODESK] |
| **integrationsSetRequest** | [**IntegrationsSetRequest**](IntegrationsSetRequest.md)|  | |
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

