# LicensesApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**licensesList**](LicensesApi.md#licensesList) | **GET** /licenses | License keys issued for orders, newest first (100 at most). Filter by orderId. |
| [**licensesRevoke**](LicensesApi.md#licensesRevoke) | **POST** /licenses/{licenseId}/revoke | Revoke a license key: checks through /api/licenses then answer revoked. |


<a id="licensesList"></a>
# **licensesList**
> PagesList200Response licensesList(orderId)

License keys issued for orders, newest first (100 at most). Filter by orderId.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = LicensesApi()
val orderId : kotlin.String = orderId_example // kotlin.String | 
try {
    val result : PagesList200Response = apiInstance.licensesList(orderId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling LicensesApi#licensesList")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling LicensesApi#licensesList")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **orderId** | **kotlin.String**|  | [optional] |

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

<a id="licensesRevoke"></a>
# **licensesRevoke**
> kotlin.Any licensesRevoke(licenseId, idempotencyKey)

Revoke a license key: checks through /api/licenses then answer revoked.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = LicensesApi()
val licenseId : kotlin.String = licenseId_example // kotlin.String | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.licensesRevoke(licenseId, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling LicensesApi#licensesRevoke")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling LicensesApi#licensesRevoke")
    e.printStackTrace()
}
```

### Parameters
| **licenseId** | **kotlin.String**|  | |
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

