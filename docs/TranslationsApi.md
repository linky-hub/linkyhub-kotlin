# TranslationsApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**translationsDelete**](TranslationsApi.md#translationsDelete) | **DELETE** /page/translations/{locale} | Delete a translation. |
| [**translationsGetBlock**](TranslationsApi.md#translationsGetBlock) | **GET** /page/translations/{locale}/blocks/{blockId} | One block’s override in one language, with the keys it may hold: text, media (URL/image swaps) and list items by index (e.g. FAQ items[i].question). |
| [**translationsList**](TranslationsApi.md#translationsList) | **GET** /page/translations | The main page’s language, its translations, which settings of each block are translatable, and the supported languages. |
| [**translationsSave**](TranslationsApi.md#translationsSave) | **PUT** /page/translations/{locale} | Create or change a translation. Only fields sent are changed; isPublished adds it to the language switcher. |
| [**translationsSetBlock**](TranslationsApi.md#translationsSetBlock) | **PUT** /page/translations/{locale}/blocks/{blockId} | Replace one block’s override in one language: translated text, swapped URLs/images (kept only if the block still validates), list items by index ({ items: [{ question, answer }] }), and _hidden: true to hide the block in that language. null removes it. Creates the translation unpublished if needed. |
| [**translationsSetDefault**](TranslationsApi.md#translationsSetDefault) | **PUT** /page/locale | Set the language the main page is written in. |


<a id="translationsDelete"></a>
# **translationsDelete**
> kotlin.Any translationsDelete(locale, idempotencyKey)

Delete a translation.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = TranslationsApi()
val locale : kotlin.String = locale_example // kotlin.String | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.translationsDelete(locale, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling TranslationsApi#translationsDelete")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling TranslationsApi#translationsDelete")
    e.printStackTrace()
}
```

### Parameters
| **locale** | **kotlin.String**|  | |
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

<a id="translationsGetBlock"></a>
# **translationsGetBlock**
> kotlin.Any translationsGetBlock(locale, blockId)

One block’s override in one language, with the keys it may hold: text, media (URL/image swaps) and list items by index (e.g. FAQ items[i].question).

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = TranslationsApi()
val locale : kotlin.String = locale_example // kotlin.String | 
val blockId : kotlin.String = blockId_example // kotlin.String | 
try {
    val result : kotlin.Any = apiInstance.translationsGetBlock(locale, blockId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling TranslationsApi#translationsGetBlock")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling TranslationsApi#translationsGetBlock")
    e.printStackTrace()
}
```

### Parameters
| **locale** | **kotlin.String**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **blockId** | **kotlin.String**|  | |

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

<a id="translationsList"></a>
# **translationsList**
> PagesList200Response translationsList()

The main page’s language, its translations, which settings of each block are translatable, and the supported languages.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = TranslationsApi()
try {
    val result : PagesList200Response = apiInstance.translationsList()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling TranslationsApi#translationsList")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling TranslationsApi#translationsList")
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

<a id="translationsSave"></a>
# **translationsSave**
> kotlin.Any translationsSave(locale, translationsSaveRequest, idempotencyKey)

Create or change a translation. Only fields sent are changed; isPublished adds it to the language switcher.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = TranslationsApi()
val locale : kotlin.String = locale_example // kotlin.String | 
val translationsSaveRequest : TranslationsSaveRequest =  // TranslationsSaveRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.translationsSave(locale, translationsSaveRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling TranslationsApi#translationsSave")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling TranslationsApi#translationsSave")
    e.printStackTrace()
}
```

### Parameters
| **locale** | **kotlin.String**|  | |
| **translationsSaveRequest** | [**TranslationsSaveRequest**](TranslationsSaveRequest.md)|  | |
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

<a id="translationsSetBlock"></a>
# **translationsSetBlock**
> kotlin.Any translationsSetBlock(locale, blockId, translationsSetBlockRequest, idempotencyKey)

Replace one block’s override in one language: translated text, swapped URLs/images (kept only if the block still validates), list items by index ({ items: [{ question, answer }] }), and _hidden: true to hide the block in that language. null removes it. Creates the translation unpublished if needed.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = TranslationsApi()
val locale : kotlin.String = locale_example // kotlin.String | 
val blockId : kotlin.String = blockId_example // kotlin.String | 
val translationsSetBlockRequest : TranslationsSetBlockRequest =  // TranslationsSetBlockRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.translationsSetBlock(locale, blockId, translationsSetBlockRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling TranslationsApi#translationsSetBlock")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling TranslationsApi#translationsSetBlock")
    e.printStackTrace()
}
```

### Parameters
| **locale** | **kotlin.String**|  | |
| **blockId** | **kotlin.String**|  | |
| **translationsSetBlockRequest** | [**TranslationsSetBlockRequest**](TranslationsSetBlockRequest.md)|  | |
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

<a id="translationsSetDefault"></a>
# **translationsSetDefault**
> kotlin.Any translationsSetDefault(translationsSetDefaultRequest, idempotencyKey)

Set the language the main page is written in.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = TranslationsApi()
val translationsSetDefaultRequest : TranslationsSetDefaultRequest =  // TranslationsSetDefaultRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.translationsSetDefault(translationsSetDefaultRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling TranslationsApi#translationsSetDefault")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling TranslationsApi#translationsSetDefault")
    e.printStackTrace()
}
```

### Parameters
| **translationsSetDefaultRequest** | [**TranslationsSetDefaultRequest**](TranslationsSetDefaultRequest.md)|  | |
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

