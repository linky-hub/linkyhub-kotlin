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
| [**blocksUpdate**](BlocksApi.md#blocksUpdate) | **PATCH** /blocks/{blockId} | Change a block’s settings, hide or show it, or schedule when it is visible. |


<a id="blocksAudience"></a>
# **blocksAudience**
> kotlin.Any blocksAudience(blockId, blocksAudienceRequest)

Show a block only to some countries or devices. Empty lists show it to everyone.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = BlocksApi()
val blockId : kotlin.String = blockId_example // kotlin.String | 
val blocksAudienceRequest : BlocksAudienceRequest =  // BlocksAudienceRequest | 
try {
    val result : kotlin.Any = apiInstance.blocksAudience(blockId, blocksAudienceRequest)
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
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **blocksAudienceRequest** | [**BlocksAudienceRequest**](BlocksAudienceRequest.md)|  | |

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
> kotlin.Any blocksConnectChat(blockId)

Turn on a CHAT block by setting up the creator’s live chat. Replies are read in the Linky Hub dashboard.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = BlocksApi()
val blockId : kotlin.String = blockId_example // kotlin.String | 
try {
    val result : kotlin.Any = apiInstance.blocksConnectChat(blockId)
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

<a id="blocksCreate"></a>
# **blocksCreate**
> kotlin.Any blocksCreate(pageId, blocksCreateRequest)

Add a block to a page, after another block or at the end. Visible as soon as the page is published.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = BlocksApi()
val pageId : kotlin.String = pageId_example // kotlin.String | 
val blocksCreateRequest : BlocksCreateRequest =  // BlocksCreateRequest | 
try {
    val result : kotlin.Any = apiInstance.blocksCreate(pageId, blocksCreateRequest)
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
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **blocksCreateRequest** | [**BlocksCreateRequest**](BlocksCreateRequest.md)|  | |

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
> kotlin.Any blocksDelete(blockId)

Remove a block. A product block takes its product with it.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = BlocksApi()
val blockId : kotlin.String = blockId_example // kotlin.String | 
try {
    val result : kotlin.Any = apiInstance.blocksDelete(blockId)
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

<a id="blocksDuplicate"></a>
# **blocksDuplicate**
> kotlin.Any blocksDuplicate(blockId)

Copy a block, placing the copy straight after it.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = BlocksApi()
val blockId : kotlin.String = blockId_example // kotlin.String | 
try {
    val result : kotlin.Any = apiInstance.blocksDuplicate(blockId)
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

<a id="blocksMove"></a>
# **blocksMove**
> kotlin.Any blocksMove(blockId, blocksMoveRequest)

Move a block between two others. Positions are computed here; never send one.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = BlocksApi()
val blockId : kotlin.String = blockId_example // kotlin.String | 
val blocksMoveRequest : BlocksMoveRequest =  // BlocksMoveRequest | 
try {
    val result : kotlin.Any = apiInstance.blocksMove(blockId, blocksMoveRequest)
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
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **blocksMoveRequest** | [**BlocksMoveRequest**](BlocksMoveRequest.md)|  | |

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
> kotlin.Any blocksPassword(blockId, blocksPasswordRequest)

Put a password on a link block, or null to remove it.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = BlocksApi()
val blockId : kotlin.String = blockId_example // kotlin.String | 
val blocksPasswordRequest : BlocksPasswordRequest =  // BlocksPasswordRequest | 
try {
    val result : kotlin.Any = apiInstance.blocksPassword(blockId, blocksPasswordRequest)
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
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **blocksPasswordRequest** | [**BlocksPasswordRequest**](BlocksPasswordRequest.md)|  | |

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

<a id="blocksUpdate"></a>
# **blocksUpdate**
> kotlin.Any blocksUpdate(blockId, blocksUpdateRequest)

Change a block’s settings, hide or show it, or schedule when it is visible.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = BlocksApi()
val blockId : kotlin.String = blockId_example // kotlin.String | 
val blocksUpdateRequest : BlocksUpdateRequest =  // BlocksUpdateRequest | 
try {
    val result : kotlin.Any = apiInstance.blocksUpdate(blockId, blocksUpdateRequest)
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
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **blocksUpdateRequest** | [**BlocksUpdateRequest**](BlocksUpdateRequest.md)|  | |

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

