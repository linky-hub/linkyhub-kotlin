# DefaultApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**webhookEventRegistration**](DefaultApi.md#webhookEventRegistration) | **POST** /event.registration | Delivered by Atlas as &#x60;event.registration&#x60; to apps granted events:read. |
| [**webhookInventoryLow**](DefaultApi.md#webhookInventoryLow) | **POST** /inventory.low | Delivered by Atlas as &#x60;inventory.low&#x60; to apps granted products:read. |
| [**webhookLinkClicked**](DefaultApi.md#webhookLinkClicked) | **POST** /link.clicked | Delivered by Atlas as &#x60;link.clicked&#x60; to apps granted analytics:read. |
| [**webhookOrderFulfilled**](DefaultApi.md#webhookOrderFulfilled) | **POST** /order.fulfilled | Delivered by Atlas as &#x60;order.fulfilled&#x60; to apps granted orders:read. |
| [**webhookOrderPaid**](DefaultApi.md#webhookOrderPaid) | **POST** /order.paid | Delivered by Atlas as &#x60;order.paid&#x60; to apps granted orders:read. |
| [**webhookOrderRefunded**](DefaultApi.md#webhookOrderRefunded) | **POST** /order.refunded | Delivered by Atlas as &#x60;order.refunded&#x60; to apps granted orders:read. |
| [**webhookProductUpdated**](DefaultApi.md#webhookProductUpdated) | **POST** /product.updated | Delivered by Atlas as &#x60;product.updated&#x60; to apps granted products:read. |
| [**webhookSubscriberCreated**](DefaultApi.md#webhookSubscriberCreated) | **POST** /subscriber.created | Delivered by Atlas as &#x60;subscriber.created&#x60; to apps granted audience:read. |


<a id="webhookEventRegistration"></a>
# **webhookEventRegistration**
> webhookEventRegistration(webhookOrderPaidRequest)

Delivered by Atlas as &#x60;event.registration&#x60; to apps granted events:read.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = DefaultApi()
val webhookOrderPaidRequest : WebhookOrderPaidRequest =  // WebhookOrderPaidRequest | 
try {
    apiInstance.webhookEventRegistration(webhookOrderPaidRequest)
} catch (e: ClientException) {
    println("4xx response calling DefaultApi#webhookEventRegistration")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DefaultApi#webhookEventRegistration")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **webhookOrderPaidRequest** | [**WebhookOrderPaidRequest**](WebhookOrderPaidRequest.md)|  | [optional] |

### Return type

null (empty response body)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: Not defined

<a id="webhookInventoryLow"></a>
# **webhookInventoryLow**
> webhookInventoryLow(webhookOrderPaidRequest)

Delivered by Atlas as &#x60;inventory.low&#x60; to apps granted products:read.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = DefaultApi()
val webhookOrderPaidRequest : WebhookOrderPaidRequest =  // WebhookOrderPaidRequest | 
try {
    apiInstance.webhookInventoryLow(webhookOrderPaidRequest)
} catch (e: ClientException) {
    println("4xx response calling DefaultApi#webhookInventoryLow")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DefaultApi#webhookInventoryLow")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **webhookOrderPaidRequest** | [**WebhookOrderPaidRequest**](WebhookOrderPaidRequest.md)|  | [optional] |

### Return type

null (empty response body)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: Not defined

<a id="webhookLinkClicked"></a>
# **webhookLinkClicked**
> webhookLinkClicked(webhookOrderPaidRequest)

Delivered by Atlas as &#x60;link.clicked&#x60; to apps granted analytics:read.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = DefaultApi()
val webhookOrderPaidRequest : WebhookOrderPaidRequest =  // WebhookOrderPaidRequest | 
try {
    apiInstance.webhookLinkClicked(webhookOrderPaidRequest)
} catch (e: ClientException) {
    println("4xx response calling DefaultApi#webhookLinkClicked")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DefaultApi#webhookLinkClicked")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **webhookOrderPaidRequest** | [**WebhookOrderPaidRequest**](WebhookOrderPaidRequest.md)|  | [optional] |

### Return type

null (empty response body)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: Not defined

<a id="webhookOrderFulfilled"></a>
# **webhookOrderFulfilled**
> webhookOrderFulfilled(webhookOrderPaidRequest)

Delivered by Atlas as &#x60;order.fulfilled&#x60; to apps granted orders:read.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = DefaultApi()
val webhookOrderPaidRequest : WebhookOrderPaidRequest =  // WebhookOrderPaidRequest | 
try {
    apiInstance.webhookOrderFulfilled(webhookOrderPaidRequest)
} catch (e: ClientException) {
    println("4xx response calling DefaultApi#webhookOrderFulfilled")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DefaultApi#webhookOrderFulfilled")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **webhookOrderPaidRequest** | [**WebhookOrderPaidRequest**](WebhookOrderPaidRequest.md)|  | [optional] |

### Return type

null (empty response body)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: Not defined

<a id="webhookOrderPaid"></a>
# **webhookOrderPaid**
> webhookOrderPaid(webhookOrderPaidRequest)

Delivered by Atlas as &#x60;order.paid&#x60; to apps granted orders:read.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = DefaultApi()
val webhookOrderPaidRequest : WebhookOrderPaidRequest =  // WebhookOrderPaidRequest | 
try {
    apiInstance.webhookOrderPaid(webhookOrderPaidRequest)
} catch (e: ClientException) {
    println("4xx response calling DefaultApi#webhookOrderPaid")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DefaultApi#webhookOrderPaid")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **webhookOrderPaidRequest** | [**WebhookOrderPaidRequest**](WebhookOrderPaidRequest.md)|  | [optional] |

### Return type

null (empty response body)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: Not defined

<a id="webhookOrderRefunded"></a>
# **webhookOrderRefunded**
> webhookOrderRefunded(webhookOrderPaidRequest)

Delivered by Atlas as &#x60;order.refunded&#x60; to apps granted orders:read.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = DefaultApi()
val webhookOrderPaidRequest : WebhookOrderPaidRequest =  // WebhookOrderPaidRequest | 
try {
    apiInstance.webhookOrderRefunded(webhookOrderPaidRequest)
} catch (e: ClientException) {
    println("4xx response calling DefaultApi#webhookOrderRefunded")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DefaultApi#webhookOrderRefunded")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **webhookOrderPaidRequest** | [**WebhookOrderPaidRequest**](WebhookOrderPaidRequest.md)|  | [optional] |

### Return type

null (empty response body)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: Not defined

<a id="webhookProductUpdated"></a>
# **webhookProductUpdated**
> webhookProductUpdated(webhookOrderPaidRequest)

Delivered by Atlas as &#x60;product.updated&#x60; to apps granted products:read.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = DefaultApi()
val webhookOrderPaidRequest : WebhookOrderPaidRequest =  // WebhookOrderPaidRequest | 
try {
    apiInstance.webhookProductUpdated(webhookOrderPaidRequest)
} catch (e: ClientException) {
    println("4xx response calling DefaultApi#webhookProductUpdated")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DefaultApi#webhookProductUpdated")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **webhookOrderPaidRequest** | [**WebhookOrderPaidRequest**](WebhookOrderPaidRequest.md)|  | [optional] |

### Return type

null (empty response body)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: Not defined

<a id="webhookSubscriberCreated"></a>
# **webhookSubscriberCreated**
> webhookSubscriberCreated(webhookOrderPaidRequest)

Delivered by Atlas as &#x60;subscriber.created&#x60; to apps granted audience:read.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = DefaultApi()
val webhookOrderPaidRequest : WebhookOrderPaidRequest =  // WebhookOrderPaidRequest | 
try {
    apiInstance.webhookSubscriberCreated(webhookOrderPaidRequest)
} catch (e: ClientException) {
    println("4xx response calling DefaultApi#webhookSubscriberCreated")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling DefaultApi#webhookSubscriberCreated")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **webhookOrderPaidRequest** | [**WebhookOrderPaidRequest**](WebhookOrderPaidRequest.md)|  | [optional] |

### Return type

null (empty response body)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: Not defined

