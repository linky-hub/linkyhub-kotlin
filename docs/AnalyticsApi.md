# AnalyticsApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**analyticsEarnings**](AnalyticsApi.md#analyticsEarnings) | **GET** /analytics/earnings | The blocks that earned over a range, richest first, with revenue per click. |
| [**analyticsExport**](AnalyticsApi.md#analyticsExport) | **GET** /analytics/export | The analytics screen as CSV, clamped to the plan’s retention like the dashboard download. |
| [**analyticsGet**](AnalyticsApi.md#analyticsGet) | **GET** /analytics | Views, visitors and clicks for the main page over a range, with breakdowns. Aggregates only, never visitors. |
| [**analyticsLink**](AnalyticsApi.md#analyticsLink) | **GET** /analytics/links/{linkId} | One page link over a range: daily clicks against page views (CTR), and clicks by country, device, source and campaign. |


<a id="analyticsEarnings"></a>
# **analyticsEarnings**
> kotlin.Any analyticsEarnings(range)

The blocks that earned over a range, richest first, with revenue per click.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = AnalyticsApi()
val range : kotlin.String = range_example // kotlin.String | 
try {
    val result : kotlin.Any = apiInstance.analyticsEarnings(range)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling AnalyticsApi#analyticsEarnings")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling AnalyticsApi#analyticsEarnings")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **range** | **kotlin.String**|  | [optional] [enum: 7d, 30d, 90d, 365d] |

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

<a id="analyticsExport"></a>
# **analyticsExport**
> kotlin.Any analyticsExport(range)

The analytics screen as CSV, clamped to the plan’s retention like the dashboard download.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = AnalyticsApi()
val range : kotlin.String = range_example // kotlin.String | 
try {
    val result : kotlin.Any = apiInstance.analyticsExport(range)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling AnalyticsApi#analyticsExport")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling AnalyticsApi#analyticsExport")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **range** | **kotlin.String**|  | [optional] [enum: 7d, 30d, 90d, 365d] |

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

<a id="analyticsGet"></a>
# **analyticsGet**
> kotlin.Any analyticsGet(range)

Views, visitors and clicks for the main page over a range, with breakdowns. Aggregates only, never visitors.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = AnalyticsApi()
val range : kotlin.String = range_example // kotlin.String | 
try {
    val result : kotlin.Any = apiInstance.analyticsGet(range)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling AnalyticsApi#analyticsGet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling AnalyticsApi#analyticsGet")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **range** | **kotlin.String**|  | [optional] [enum: 7d, 30d, 90d, 365d] |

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

<a id="analyticsLink"></a>
# **analyticsLink**
> kotlin.Any analyticsLink(linkId, range)

One page link over a range: daily clicks against page views (CTR), and clicks by country, device, source and campaign.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = AnalyticsApi()
val linkId : kotlin.String = linkId_example // kotlin.String | 
val range : kotlin.String = range_example // kotlin.String | 
try {
    val result : kotlin.Any = apiInstance.analyticsLink(linkId, range)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling AnalyticsApi#analyticsLink")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling AnalyticsApi#analyticsLink")
    e.printStackTrace()
}
```

### Parameters
| **linkId** | **kotlin.String**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **range** | **kotlin.String**|  | [optional] [enum: 7d, 30d, 90d, 365d] |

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

