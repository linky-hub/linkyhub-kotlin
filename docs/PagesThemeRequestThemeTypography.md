
# PagesThemeRequestThemeTypography

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **headingFont** | **kotlin.String** |  |  [optional] |
| **buttonFont** | **kotlin.String** |  |  [optional] |
| **nameSize** | **kotlin.Int** | Number in px, 14 to 72. |  [optional] |
| **bodySize** | **kotlin.Int** | Number in px, 12 to 22. |  [optional] |
| **buttonSize** | **kotlin.Int** | Number in px, 12 to 22. |  [optional] |
| **headingSize** | **kotlin.Int** | Block titles and section headings (h2, h3). Absent &#x3D; each one&#39;s built-in size. |  [optional] |
| **bioSize** | **kotlin.Int** | Number in px, 11 to 24. |  [optional] |
| **captionSize** | **kotlin.Int** | Image and media captions. |  [optional] |
| **headingWeight** | [**inline**](#HeadingWeight) |  |  [optional] |
| **bodyWeight** | [**inline**](#BodyWeight) |  |  [optional] |
| **nameWeight** | [**inline**](#NameWeight) |  |  [optional] |
| **buttonWeight** | [**inline**](#ButtonWeight) | Link buttons. |  [optional] |
| **nameCase** | [**inline**](#NameCase) |  |  [optional] |
| **headingCase** | [**inline**](#HeadingCase) |  |  [optional] |
| **textWrap** | [**inline**](#TextWrap) | balance evens out heading lines; pretty avoids a lone last word in paragraphs. Absent &#x3D; auto. |  [optional] |
| **lineHeight** | [**java.math.BigDecimal**](java.math.BigDecimal.md) | Number in × the font size (unitless), 1 to 2.2. |  [optional] |
| **letterSpacing** | [**java.math.BigDecimal**](java.math.BigDecimal.md) | Number in em, -0.05 to 0.3. |  [optional] |
| **headingLetterSpacing** | [**java.math.BigDecimal**](java.math.BigDecimal.md) | Number in em, -0.05 to 0.3. |  [optional] |
| **customFonts** | [**kotlin.collections.List&lt;PagesThemeRequestThemeTypographyCustomFontsInner&gt;**](PagesThemeRequestThemeTypographyCustomFontsInner.md) | Uploaded fonts; several files may share a family (one per weight/style). |  [optional] |


<a id="HeadingWeight"></a>
## Enum: headingWeight
| Name | Value |
| ---- | ----- |
| headingWeight | 400, 500, 600, 700, 800, 900 |


<a id="BodyWeight"></a>
## Enum: bodyWeight
| Name | Value |
| ---- | ----- |
| bodyWeight | 300, 400, 500, 600, 700, 800, 900 |


<a id="NameWeight"></a>
## Enum: nameWeight
| Name | Value |
| ---- | ----- |
| nameWeight | 300, 400, 500, 600, 700, 800, 900 |


<a id="ButtonWeight"></a>
## Enum: buttonWeight
| Name | Value |
| ---- | ----- |
| buttonWeight | 300, 400, 500, 600, 700, 800, 900 |


<a id="NameCase"></a>
## Enum: nameCase
| Name | Value |
| ---- | ----- |
| nameCase | none, uppercase, lowercase, capitalize |


<a id="HeadingCase"></a>
## Enum: headingCase
| Name | Value |
| ---- | ----- |
| headingCase | none, uppercase, lowercase, capitalize |


<a id="TextWrap"></a>
## Enum: textWrap
| Name | Value |
| ---- | ----- |
| textWrap | auto, balance, pretty |



