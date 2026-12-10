# LessonsApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**lessonsCreate**](LessonsApi.md#lessonsCreate) | **POST** /products/{productId}/lessons | Add a lesson at the end. A digital download becomes a course. |
| [**lessonsDelete**](LessonsApi.md#lessonsDelete) | **DELETE** /lessons/{lessonId} | Delete a lesson. |
| [**lessonsList**](LessonsApi.md#lessonsList) | **GET** /products/{productId}/lessons | A course’s lessons, in order. |
| [**lessonsMove**](LessonsApi.md#lessonsMove) | **POST** /lessons/{lessonId}/move | Move a lesson between two others of the same course (null for either end). |
| [**lessonsUpdate**](LessonsApi.md#lessonsUpdate) | **PATCH** /lessons/{lessonId} | Change a lesson. Only the fields sent change; null clears body or video. |


<a id="lessonsCreate"></a>
# **lessonsCreate**
> kotlin.Any lessonsCreate(productId, lessonsCreateRequest)

Add a lesson at the end. A digital download becomes a course.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = LessonsApi()
val productId : kotlin.String = productId_example // kotlin.String | 
val lessonsCreateRequest : LessonsCreateRequest =  // LessonsCreateRequest | 
try {
    val result : kotlin.Any = apiInstance.lessonsCreate(productId, lessonsCreateRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling LessonsApi#lessonsCreate")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling LessonsApi#lessonsCreate")
    e.printStackTrace()
}
```

### Parameters
| **productId** | **kotlin.String**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **lessonsCreateRequest** | [**LessonsCreateRequest**](LessonsCreateRequest.md)|  | |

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

<a id="lessonsDelete"></a>
# **lessonsDelete**
> kotlin.Any lessonsDelete(lessonId)

Delete a lesson.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = LessonsApi()
val lessonId : kotlin.String = lessonId_example // kotlin.String | 
try {
    val result : kotlin.Any = apiInstance.lessonsDelete(lessonId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling LessonsApi#lessonsDelete")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling LessonsApi#lessonsDelete")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **lessonId** | **kotlin.String**|  | |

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

<a id="lessonsList"></a>
# **lessonsList**
> PagesList200Response lessonsList(productId)

A course’s lessons, in order.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = LessonsApi()
val productId : kotlin.String = productId_example // kotlin.String | 
try {
    val result : PagesList200Response = apiInstance.lessonsList(productId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling LessonsApi#lessonsList")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling LessonsApi#lessonsList")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **productId** | **kotlin.String**|  | |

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

<a id="lessonsMove"></a>
# **lessonsMove**
> kotlin.Any lessonsMove(lessonId, lessonsMoveRequest)

Move a lesson between two others of the same course (null for either end).

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = LessonsApi()
val lessonId : kotlin.String = lessonId_example // kotlin.String | 
val lessonsMoveRequest : LessonsMoveRequest =  // LessonsMoveRequest | 
try {
    val result : kotlin.Any = apiInstance.lessonsMove(lessonId, lessonsMoveRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling LessonsApi#lessonsMove")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling LessonsApi#lessonsMove")
    e.printStackTrace()
}
```

### Parameters
| **lessonId** | **kotlin.String**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **lessonsMoveRequest** | [**LessonsMoveRequest**](LessonsMoveRequest.md)|  | |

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

<a id="lessonsUpdate"></a>
# **lessonsUpdate**
> kotlin.Any lessonsUpdate(lessonId, lessonsUpdateRequest)

Change a lesson. Only the fields sent change; null clears body or video.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = LessonsApi()
val lessonId : kotlin.String = lessonId_example // kotlin.String | 
val lessonsUpdateRequest : LessonsUpdateRequest =  // LessonsUpdateRequest | 
try {
    val result : kotlin.Any = apiInstance.lessonsUpdate(lessonId, lessonsUpdateRequest)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling LessonsApi#lessonsUpdate")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling LessonsApi#lessonsUpdate")
    e.printStackTrace()
}
```

### Parameters
| **lessonId** | **kotlin.String**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **lessonsUpdateRequest** | [**LessonsUpdateRequest**](LessonsUpdateRequest.md)|  | |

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

