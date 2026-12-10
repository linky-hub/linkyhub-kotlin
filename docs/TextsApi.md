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
> kotlin.Any textsCreate(textsCreateRequest)

Draft a text broadcast to the text list.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = TextsApi()
val textsCreateRequest : TextsCreateRequest =  // TextsCreateRequest | 
try {
    val result : kotlin.Any = apiInstance.textsCreate(textsCreateRequest)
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
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **textsCreateRequest** | [**TextsCreateRequest**](TextsCreateRequest.md)|  | |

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
> kotlin.Any textsDelete(textId)

Delete a text broadcast that has not been sent. Sent ones stay as a record.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = TextsApi()
val textId : kotlin.String = textId_example // kotlin.String | 
try {
    val result : kotlin.Any = apiInstance.textsDelete(textId)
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
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **textId** | **kotlin.String**|  | |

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
> kotlin.Any textsMeasure(textsMeasureRequest)

How many SMS segments a message takes, before anything is saved.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = TextsApi()
val textsMeasureRequest : TextsMeasureRequest =  // TextsMeasureRequest | 
try {
    val result : kotlin.Any = apiInstance.textsMeasure(textsMeasureRequest)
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
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **textsMeasureRequest** | [**TextsMeasureRequest**](TextsMeasureRequest.md)|  | |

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
> kotlin.Any textsSend(textId)

Send a drafted text broadcast through Hermetica.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = TextsApi()
val textId : kotlin.String = textId_example // kotlin.String | 
try {
    val result : kotlin.Any = apiInstance.textsSend(textId)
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
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **textId** | **kotlin.String**|  | |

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
> kotlin.Any textsSubscribersCreate(textsSubscribersCreateRequest)

Add a phone number to the text list, recording the consent wording the person agreed to.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = TextsApi()
val textsSubscribersCreateRequest : TextsSubscribersCreateRequest =  // TextsSubscribersCreateRequest | 
try {
    val result : kotlin.Any = apiInstance.textsSubscribersCreate(textsSubscribersCreateRequest)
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
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **textsSubscribersCreateRequest** | [**TextsSubscribersCreateRequest**](TextsSubscribersCreateRequest.md)|  | |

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
> kotlin.Any textsSubscribersOptOut(textsSubscribersOptOutRequest)

Stop texting a number. Idempotent; the consent record is kept.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = TextsApi()
val textsSubscribersOptOutRequest : TextsSubscribersOptOutRequest =  // TextsSubscribersOptOutRequest | 
try {
    val result : kotlin.Any = apiInstance.textsSubscribersOptOut(textsSubscribersOptOutRequest)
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
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **textsSubscribersOptOutRequest** | [**TextsSubscribersOptOutRequest**](TextsSubscribersOptOutRequest.md)|  | |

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

