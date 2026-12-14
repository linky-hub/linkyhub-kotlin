# ProfileApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**profileAvatarDelete**](ProfileApi.md#profileAvatarDelete) | **DELETE** /me/avatar | Remove the avatar. |
| [**profileAvatarUpload**](ProfileApi.md#profileAvatarUpload) | **POST** /me/avatar | Replace the avatar (multipart, part \&quot;file\&quot;; ≤8 MB; 10 avatar uploads an hour). |
| [**profileGet**](ProfileApi.md#profileGet) | **GET** /me | The creator this token acts for: id, username, display name, avatar and public URL. Never their email. |
| [**profileSettingsGet**](ProfileApi.md#profileSettingsGet) | **GET** /me/settings | Everything on the settings screen except sign-in: profile, social links, timezone, language and plan. |
| [**profileSettingsUpdate**](ProfileApi.md#profileSettingsUpdate) | **PATCH** /me/settings | Change the timezone or language. Name, bio and social links are PATCH /me. |
| [**profileUpdate**](ProfileApi.md#profileUpdate) | **PATCH** /me | Change the display name, bio or social links. Social links replace the whole set. |
| [**profileUsernameCheck**](ProfileApi.md#profileUsernameCheck) | **GET** /me/username | Whether a username is valid and free for this creator. |
| [**profileUsernameUpdate**](ProfileApi.md#profileUsernameUpdate) | **PUT** /me/username | Change the username. The page moves to the new address and old links to it stop working. |


<a id="profileAvatarDelete"></a>
# **profileAvatarDelete**
> kotlin.Any profileAvatarDelete(idempotencyKey)

Remove the avatar.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = ProfileApi()
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.profileAvatarDelete(idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ProfileApi#profileAvatarDelete")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ProfileApi#profileAvatarDelete")
    e.printStackTrace()
}
```

### Parameters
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

<a id="profileAvatarUpload"></a>
# **profileAvatarUpload**
> kotlin.Any profileAvatarUpload(file, idempotencyKey)

Replace the avatar (multipart, part \&quot;file\&quot;; ≤8 MB; 10 avatar uploads an hour).

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = ProfileApi()
val file : kotlin.String = file_example // kotlin.String | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.profileAvatarUpload(file, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ProfileApi#profileAvatarUpload")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ProfileApi#profileAvatarUpload")
    e.printStackTrace()
}
```

### Parameters
| **file** | **kotlin.String**|  | |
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

 - **Content-Type**: multipart/form-data
 - **Accept**: application/json

<a id="profileGet"></a>
# **profileGet**
> ProfileGet200Response profileGet()

The creator this token acts for: id, username, display name, avatar and public URL. Never their email.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = ProfileApi()
try {
    val result : ProfileGet200Response = apiInstance.profileGet()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ProfileApi#profileGet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ProfileApi#profileGet")
    e.printStackTrace()
}
```

### Parameters
This endpoint does not need any parameter.

### Return type

[**ProfileGet200Response**](ProfileGet200Response.md)

### Authorization


Configure personalKey:
    ApiClient.accessToken = ""
Configure atlas:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a id="profileSettingsGet"></a>
# **profileSettingsGet**
> kotlin.Any profileSettingsGet()

Everything on the settings screen except sign-in: profile, social links, timezone, language and plan.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = ProfileApi()
try {
    val result : kotlin.Any = apiInstance.profileSettingsGet()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ProfileApi#profileSettingsGet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ProfileApi#profileSettingsGet")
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

<a id="profileSettingsUpdate"></a>
# **profileSettingsUpdate**
> kotlin.Any profileSettingsUpdate(profileSettingsUpdateRequest, idempotencyKey)

Change the timezone or language. Name, bio and social links are PATCH /me.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = ProfileApi()
val profileSettingsUpdateRequest : ProfileSettingsUpdateRequest =  // ProfileSettingsUpdateRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.profileSettingsUpdate(profileSettingsUpdateRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ProfileApi#profileSettingsUpdate")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ProfileApi#profileSettingsUpdate")
    e.printStackTrace()
}
```

### Parameters
| **profileSettingsUpdateRequest** | [**ProfileSettingsUpdateRequest**](ProfileSettingsUpdateRequest.md)|  | |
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

<a id="profileUpdate"></a>
# **profileUpdate**
> kotlin.Any profileUpdate(profileUpdateRequest, idempotencyKey)

Change the display name, bio or social links. Social links replace the whole set.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = ProfileApi()
val profileUpdateRequest : ProfileUpdateRequest =  // ProfileUpdateRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.profileUpdate(profileUpdateRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ProfileApi#profileUpdate")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ProfileApi#profileUpdate")
    e.printStackTrace()
}
```

### Parameters
| **profileUpdateRequest** | [**ProfileUpdateRequest**](ProfileUpdateRequest.md)|  | |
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

<a id="profileUsernameCheck"></a>
# **profileUsernameCheck**
> kotlin.Any profileUsernameCheck(username)

Whether a username is valid and free for this creator.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = ProfileApi()
val username : kotlin.String = username_example // kotlin.String | 
try {
    val result : kotlin.Any = apiInstance.profileUsernameCheck(username)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ProfileApi#profileUsernameCheck")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ProfileApi#profileUsernameCheck")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **username** | **kotlin.String**|  | |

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

<a id="profileUsernameUpdate"></a>
# **profileUsernameUpdate**
> kotlin.Any profileUsernameUpdate(profileUsernameUpdateRequest, idempotencyKey)

Change the username. The page moves to the new address and old links to it stop working.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = ProfileApi()
val profileUsernameUpdateRequest : ProfileUsernameUpdateRequest =  // ProfileUsernameUpdateRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.profileUsernameUpdate(profileUsernameUpdateRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ProfileApi#profileUsernameUpdate")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ProfileApi#profileUsernameUpdate")
    e.printStackTrace()
}
```

### Parameters
| **profileUsernameUpdateRequest** | [**ProfileUsernameUpdateRequest**](ProfileUsernameUpdateRequest.md)|  | |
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

