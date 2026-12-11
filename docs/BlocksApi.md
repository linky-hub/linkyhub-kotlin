# BlocksApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**blocksAudience**](BlocksApi.md#blocksAudience) | **PUT** /blocks/{blockId}/audience | Show a block only to some countries or devices. Empty lists show it to everyone. |
| [**blocksConnectChat**](BlocksApi.md#blocksConnectChat) | **POST** /blocks/{blockId}/chat | Turn on a CHAT block by setting up the creator’s live chat. Replies are read in the Linky Hub dashboard. |
| [**blocksCreate**](BlocksApi.md#blocksCreate) | **POST** /pages/{pageId}/blocks | Add a block to a page, after another block or at the end. Visible as soon as the page is published. |
| [**blocksDelete**](BlocksApi.md#blocksDelete) | **DELETE** /blocks/{blockId} | Remove a block. A product block takes its product with it. |
| [**blocksDuplicate**](BlocksApi.md#blocksDuplicate) | **POST** /blocks/{blockId}/duplicate | Copy a block, placing the copy straight after it. |
| [**blocksMove**](BlocksApi.md#blocksMove) | **POST** /blocks/{blockId}/move | Move a block between two others. Positions are computed here; never send one. |
| [**blocksPassword**](BlocksApi.md#blocksPassword) | **PUT** /blocks/{blockId}/password | Put a password on a link block, or null to remove it. |
| [**blocksStyle**](BlocksApi.md#blocksStyle) | **PUT** /blocks/{blockId}/style | Override one block’s look, for any block type: text, background, button, accent and border colours, radius, padding, font and an animation preset; device shows it on mobile or desktop only; responsive holds per-device settings overrides (e.g. { desktop: { layout: \&quot;grid2\&quot; } }) checked against the block’s schema. null clears it. |
| [**blocksTypes**](BlocksApi.md#blocksTypes) | **GET** /block-types | Every block type: what it is for, whether it needs Pro, whether a page can hold more than one, its settings as JSON Schema (with defaults) and the editor fields that set them. |
| [**blocksUpdate**](BlocksApi.md#blocksUpdate) | **PATCH** /blocks/{blockId} | Change a block’s settings, hide or show it, or schedule when it is visible. |


<a id="blocksAudience"></a>
# **blocksAudience**
> kotlin.Any blocksAudience(blockId, blocksAudienceRequest, idempotencyKey)

Show a block only to some countries or devices. Empty lists show it to everyone.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = BlocksApi()
val blockId : kotlin.String = blockId_example // kotlin.String | 
val blocksAudienceRequest : BlocksAudienceRequest =  // BlocksAudienceRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.blocksAudience(blockId, blocksAudienceRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling BlocksApi#blocksAudience")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling BlocksApi#blocksAudience")
    e.printStackTrace()
}
```

### Parameters
| **blockId** | **kotlin.String**|  | |
| **blocksAudienceRequest** | [**BlocksAudienceRequest**](BlocksAudienceRequest.md)|  | |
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

<a id="blocksConnectChat"></a>
# **blocksConnectChat**
> kotlin.Any blocksConnectChat(blockId, idempotencyKey)

Turn on a CHAT block by setting up the creator’s live chat. Replies are read in the Linky Hub dashboard.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = BlocksApi()
val blockId : kotlin.String = blockId_example // kotlin.String | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.blocksConnectChat(blockId, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling BlocksApi#blocksConnectChat")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling BlocksApi#blocksConnectChat")
    e.printStackTrace()
}
```

### Parameters
| **blockId** | **kotlin.String**|  | |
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

<a id="blocksCreate"></a>
# **blocksCreate**
> kotlin.Any blocksCreate(pageId, blocksCreateRequest, idempotencyKey)

Add a block to a page, after another block or at the end. Visible as soon as the page is published.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = BlocksApi()
val pageId : kotlin.String = pageId_example // kotlin.String | 
val blocksCreateRequest : BlocksCreateRequest =  // BlocksCreateRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.blocksCreate(pageId, blocksCreateRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling BlocksApi#blocksCreate")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling BlocksApi#blocksCreate")
    e.printStackTrace()
}
```

### Parameters
| **pageId** | **kotlin.String**|  | |
| **blocksCreateRequest** | [**BlocksCreateRequest**](BlocksCreateRequest.md)|  | |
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

<a id="blocksDelete"></a>
# **blocksDelete**
> kotlin.Any blocksDelete(blockId, idempotencyKey)

Remove a block. A product block takes its product with it.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = BlocksApi()
val blockId : kotlin.String = blockId_example // kotlin.String | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.blocksDelete(blockId, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling BlocksApi#blocksDelete")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling BlocksApi#blocksDelete")
    e.printStackTrace()
}
```

### Parameters
| **blockId** | **kotlin.String**|  | |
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

<a id="blocksDuplicate"></a>
# **blocksDuplicate**
> kotlin.Any blocksDuplicate(blockId, idempotencyKey)

Copy a block, placing the copy straight after it.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = BlocksApi()
val blockId : kotlin.String = blockId_example // kotlin.String | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.blocksDuplicate(blockId, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling BlocksApi#blocksDuplicate")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling BlocksApi#blocksDuplicate")
    e.printStackTrace()
}
```

### Parameters
| **blockId** | **kotlin.String**|  | |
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

<a id="blocksMove"></a>
# **blocksMove**
> kotlin.Any blocksMove(blockId, blocksMoveRequest, idempotencyKey)

Move a block between two others. Positions are computed here; never send one.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = BlocksApi()
val blockId : kotlin.String = blockId_example // kotlin.String | 
val blocksMoveRequest : BlocksMoveRequest =  // BlocksMoveRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.blocksMove(blockId, blocksMoveRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling BlocksApi#blocksMove")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling BlocksApi#blocksMove")
    e.printStackTrace()
}
```

### Parameters
| **blockId** | **kotlin.String**|  | |
| **blocksMoveRequest** | [**BlocksMoveRequest**](BlocksMoveRequest.md)|  | |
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

<a id="blocksPassword"></a>
# **blocksPassword**
> kotlin.Any blocksPassword(blockId, blocksPasswordRequest, idempotencyKey)

Put a password on a link block, or null to remove it.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = BlocksApi()
val blockId : kotlin.String = blockId_example // kotlin.String | 
val blocksPasswordRequest : BlocksPasswordRequest =  // BlocksPasswordRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.blocksPassword(blockId, blocksPasswordRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling BlocksApi#blocksPassword")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling BlocksApi#blocksPassword")
    e.printStackTrace()
}
```

### Parameters
| **blockId** | **kotlin.String**|  | |
| **blocksPasswordRequest** | [**BlocksPasswordRequest**](BlocksPasswordRequest.md)|  | |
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

<a id="blocksStyle"></a>
# **blocksStyle**
> kotlin.Any blocksStyle(blockId, blocksStyleRequest, idempotencyKey)

Override one block’s look, for any block type: text, background, button, accent and border colours, radius, padding, font and an animation preset; device shows it on mobile or desktop only; responsive holds per-device settings overrides (e.g. { desktop: { layout: \&quot;grid2\&quot; } }) checked against the block’s schema. null clears it.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = BlocksApi()
val blockId : kotlin.String = blockId_example // kotlin.String | 
val blocksStyleRequest : BlocksStyleRequest =  // BlocksStyleRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.blocksStyle(blockId, blocksStyleRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling BlocksApi#blocksStyle")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling BlocksApi#blocksStyle")
    e.printStackTrace()
}
```

### Parameters
| **blockId** | **kotlin.String**|  | |
| **blocksStyleRequest** | [**BlocksStyleRequest**](BlocksStyleRequest.md)|  | |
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

<a id="blocksTypes"></a>
# **blocksTypes**
> kotlin.Any blocksTypes()

Every block type: what it is for, whether it needs Pro, whether a page can hold more than one, its settings as JSON Schema (with defaults) and the editor fields that set them.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = BlocksApi()
try {
    val result : kotlin.Any = apiInstance.blocksTypes()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling BlocksApi#blocksTypes")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling BlocksApi#blocksTypes")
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

<a id="blocksUpdate"></a>
# **blocksUpdate**
> kotlin.Any blocksUpdate(blockId, blocksUpdateRequest, idempotencyKey)

Change a block’s settings, hide or show it, or schedule when it is visible.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = BlocksApi()
val blockId : kotlin.String = blockId_example // kotlin.String | 
val blocksUpdateRequest : BlocksUpdateRequest =  // BlocksUpdateRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.blocksUpdate(blockId, blocksUpdateRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling BlocksApi#blocksUpdate")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling BlocksApi#blocksUpdate")
    e.printStackTrace()
}
```

### Parameters
| **blockId** | **kotlin.String**|  | |
| **blocksUpdateRequest** | [**BlocksUpdateRequest**](BlocksUpdateRequest.md)|  | |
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

