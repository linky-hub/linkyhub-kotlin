# TranslationsApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**translationsDelete**](TranslationsApi.md#translationsDelete) | **DELETE** /page/translations/{locale} | Delete a translation. |
| [**translationsList**](TranslationsApi.md#translationsList) | **GET** /page/translations | The main page’s language, its translations, which settings of each block are translatable, and the supported languages. |
| [**translationsSave**](TranslationsApi.md#translationsSave) | **PUT** /page/translations/{locale} | Create or change a translation. Only fields sent are changed; isPublished adds it to the language switcher. |
| [**translationsSetDefault**](TranslationsApi.md#translationsSetDefault) | **PUT** /page/locale | Set the language the main page is written in. |


<a id="translationsDelete"></a>
# **translationsDelete**
> kotlin.Any translationsDelete(locale)

Delete a translation.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = TranslationsApi()
val locale : kotlin.String = locale_example // kotlin.String | 
try {
    val result : kotlin.Any = apiInstance.translationsDelete(locale)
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
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **locale** | **kotlin.String**|  | |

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
> kotlin.Any translationsSave(locale, translationsSaveRequest)

Create or change a translation. Only fields sent are changed; isPublished adds it to the language switcher.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = TranslationsApi()
val locale : kotlin.String = locale_example // kotlin.String | 
val translationsSaveRequest : TranslationsSaveRequest =  // TranslationsSaveRequest | 
try {
    val result : kotlin.Any = apiInstance.translationsSave(locale, translationsSaveRequest)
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
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **translationsSaveRequest** | [**TranslationsSaveRequest**](TranslationsSaveRequest.md)|  | |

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
> kotlin.Any translationsSetDefault(translationsSetDefaultRequest)

Set the language the main page is written in.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = TranslationsApi()
val translationsSetDefaultRequest : TranslationsSetDefaultRequest =  // TranslationsSetDefaultRequest | 
try {
    val result : kotlin.Any = apiInstance.translationsSetDefault(translationsSetDefaultRequest)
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
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **translationsSetDefaultRequest** | [**TranslationsSetDefaultRequest**](TranslationsSetDefaultRequest.md)|  | |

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

