# ThemesApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**themesExport**](ThemesApi.md#themesExport) | **GET** /pages/{pageId}/theme/export | The page’s theme as a versioned, portable JSON file (format linkyhub.theme), optionally with its blocks. |
| [**themesImport**](ThemesApi.md#themesImport) | **POST** /pages/{pageId}/theme/import | Apply a theme file from themes.export. Validated like any theme and block write (including Pro checks). Blocks replace the page’s only with includeBlocks. Live by default, with a revision to undo it; toDraft writes the draft instead. |
| [**themesSchema**](ThemesApi.md#themesSchema) | **GET** /theme-schema | Everything a theme can be: the theme fields as JSON Schema, layouts, button styles, fonts, background types with the backgroundConfig each takes, common layers/seasonal/dark-mode keys, the animated preset catalogue with params and defaults, ready-made theme presets, component look settings (inputs, controls, block buttons, surfaces, scrollbars, focus, spacing) with presets, and which values need Pro. Colour fields (format: color) take hex (#rgb, #rgba, #rrggbb, #rrggbbaa), rgb()/rgba(), hsl()/hsla(), hwb(), oklch(), oklab(), lab(), lch(), CSS colour names, transparent and currentColor. |


<a id="themesExport"></a>
# **themesExport**
> kotlin.Any themesExport(pageId, includeBlocks, source)

The page’s theme as a versioned, portable JSON file (format linkyhub.theme), optionally with its blocks.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = ThemesApi()
val pageId : kotlin.String = pageId_example // kotlin.String | 
val includeBlocks : kotlin.Boolean = true // kotlin.Boolean | 
val source : kotlin.String = source_example // kotlin.String | 
try {
    val result : kotlin.Any = apiInstance.themesExport(pageId, includeBlocks, source)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ThemesApi#themesExport")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ThemesApi#themesExport")
    e.printStackTrace()
}
```

### Parameters
| **pageId** | **kotlin.String**|  | |
| **includeBlocks** | **kotlin.Boolean**|  | [optional] |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **source** | **kotlin.String**|  | [optional] [enum: live, draft] |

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

<a id="themesImport"></a>
# **themesImport**
> kotlin.Any themesImport(pageId, themesImportRequest, idempotencyKey)

Apply a theme file from themes.export. Validated like any theme and block write (including Pro checks). Blocks replace the page’s only with includeBlocks. Live by default, with a revision to undo it; toDraft writes the draft instead.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = ThemesApi()
val pageId : kotlin.String = pageId_example // kotlin.String | 
val themesImportRequest : ThemesImportRequest =  // ThemesImportRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.themesImport(pageId, themesImportRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ThemesApi#themesImport")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ThemesApi#themesImport")
    e.printStackTrace()
}
```

### Parameters
| **pageId** | **kotlin.String**|  | |
| **themesImportRequest** | [**ThemesImportRequest**](ThemesImportRequest.md)|  | |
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

<a id="themesSchema"></a>
# **themesSchema**
> kotlin.Any themesSchema()

Everything a theme can be: the theme fields as JSON Schema, layouts, button styles, fonts, background types with the backgroundConfig each takes, common layers/seasonal/dark-mode keys, the animated preset catalogue with params and defaults, ready-made theme presets, component look settings (inputs, controls, block buttons, surfaces, scrollbars, focus, spacing) with presets, and which values need Pro. Colour fields (format: color) take hex (#rgb, #rgba, #rrggbb, #rrggbbaa), rgb()/rgba(), hsl()/hsla(), hwb(), oklch(), oklab(), lab(), lch(), CSS colour names, transparent and currentColor.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = ThemesApi()
try {
    val result : kotlin.Any = apiInstance.themesSchema()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling ThemesApi#themesSchema")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling ThemesApi#themesSchema")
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

