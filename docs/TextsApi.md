# TextsApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**textsCreate**](TextsApi.md#textsCreate) | **POST** /texts | Draft a text broadcast to the text list. |
| [**textsDelete**](TextsApi.md#textsDelete) | **DELETE** /texts/{textId} | Delete a text broadcast that has not been sent. Sent ones stay as a record. |
| [**textsList**](TextsApi.md#textsList) | **GET** /texts | Text broadcasts, newest first (up to 50), with segments and delivery counts. |
| [**textsMeasure**](TextsApi.md#textsMeasure) | **POST** /texts/measure | How many SMS segments a message takes, before anything is saved. |
| [**textsSend**](TextsApi.md#textsSend) | **POST** /texts/{textId}/send | Send a drafted text broadcast through Hermetica. |
| [**textsSubscribersCreate**](TextsApi.md#textsSubscribersCreate) | **POST** /texts/subscribers | Add a phone number to the text list, recording the consent wording the person agreed to. |
| [**textsSubscribersList**](TextsApi.md#textsSubscribersList) | **GET** /texts/subscribers | The text list, newest first (up to 500), with when and how each person consented. |
| [**textsSubscribersOptOut**](TextsApi.md#textsSubscribersOptOut) | **POST** /texts/subscribers/opt-out | Stop texting a number. Idempotent; the consent record is kept. |


<a id="textsCreate"></a>
# **textsCreate**
> kotlin.Any textsCreate(textsCreateRequest, idempotencyKey)

Draft a text broadcast to the text list.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = TextsApi()
val textsCreateRequest : TextsCreateRequest =  // TextsCreateRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.textsCreate(textsCreateRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling TextsApi#textsCreate")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling TextsApi#textsCreate")
    e.printStackTrace()
}
```

### Parameters
| **textsCreateRequest** | [**TextsCreateRequest**](TextsCreateRequest.md)|  | |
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

<a id="textsDelete"></a>
# **textsDelete**
> kotlin.Any textsDelete(textId, idempotencyKey)

Delete a text broadcast that has not been sent. Sent ones stay as a record.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = TextsApi()
val textId : kotlin.String = textId_example // kotlin.String | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.textsDelete(textId, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling TextsApi#textsDelete")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling TextsApi#textsDelete")
    e.printStackTrace()
}
```

### Parameters
| **textId** | **kotlin.String**|  | |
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

<a id="textsList"></a>
# **textsList**
> PagesList200Response textsList()

Text broadcasts, newest first (up to 50), with segments and delivery counts.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = TextsApi()
try {
    val result : PagesList200Response = apiInstance.textsList()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling TextsApi#textsList")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling TextsApi#textsList")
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

<a id="textsMeasure"></a>
# **textsMeasure**
> kotlin.Any textsMeasure(textsMeasureRequest, idempotencyKey)

How many SMS segments a message takes, before anything is saved.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = TextsApi()
val textsMeasureRequest : TextsMeasureRequest =  // TextsMeasureRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.textsMeasure(textsMeasureRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling TextsApi#textsMeasure")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling TextsApi#textsMeasure")
    e.printStackTrace()
}
```

### Parameters
| **textsMeasureRequest** | [**TextsMeasureRequest**](TextsMeasureRequest.md)|  | |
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

<a id="textsSend"></a>
# **textsSend**
> kotlin.Any textsSend(textId, idempotencyKey)

Send a drafted text broadcast through Hermetica.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = TextsApi()
val textId : kotlin.String = textId_example // kotlin.String | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.textsSend(textId, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling TextsApi#textsSend")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling TextsApi#textsSend")
    e.printStackTrace()
}
```

### Parameters
| **textId** | **kotlin.String**|  | |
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

<a id="textsSubscribersCreate"></a>
# **textsSubscribersCreate**
> kotlin.Any textsSubscribersCreate(textsSubscribersCreateRequest, idempotencyKey)

Add a phone number to the text list, recording the consent wording the person agreed to.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = TextsApi()
val textsSubscribersCreateRequest : TextsSubscribersCreateRequest =  // TextsSubscribersCreateRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.textsSubscribersCreate(textsSubscribersCreateRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling TextsApi#textsSubscribersCreate")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling TextsApi#textsSubscribersCreate")
    e.printStackTrace()
}
```

### Parameters
| **textsSubscribersCreateRequest** | [**TextsSubscribersCreateRequest**](TextsSubscribersCreateRequest.md)|  | |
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

<a id="textsSubscribersList"></a>
# **textsSubscribersList**
> PagesList200Response textsSubscribersList()

The text list, newest first (up to 500), with when and how each person consented.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = TextsApi()
try {
    val result : PagesList200Response = apiInstance.textsSubscribersList()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling TextsApi#textsSubscribersList")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling TextsApi#textsSubscribersList")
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

<a id="textsSubscribersOptOut"></a>
# **textsSubscribersOptOut**
> kotlin.Any textsSubscribersOptOut(textsSubscribersOptOutRequest, idempotencyKey)

Stop texting a number. Idempotent; the consent record is kept.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = TextsApi()
val textsSubscribersOptOutRequest : TextsSubscribersOptOutRequest =  // TextsSubscribersOptOutRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.textsSubscribersOptOut(textsSubscribersOptOutRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling TextsApi#textsSubscribersOptOut")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling TextsApi#textsSubscribersOptOut")
    e.printStackTrace()
}
```

### Parameters
| **textsSubscribersOptOutRequest** | [**TextsSubscribersOptOutRequest**](TextsSubscribersOptOutRequest.md)|  | |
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

