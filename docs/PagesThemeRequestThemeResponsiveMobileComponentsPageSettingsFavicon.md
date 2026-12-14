
# PagesThemeRequestThemeResponsiveMobileComponentsPageSettingsFavicon

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **source** | [**inline**](#Source) | Tab and home-screen icon. Default avatar. |  [optional] |
| **url** | **kotlin.String** | upload: the icon image. |  [optional] |
| **emoji** | **kotlin.String** | emoji: the emoji. |  [optional] |
| **shape** | [**inline**](#Shape) | emoji/initial: tile shape. Default square. |  [optional] |
| **background** | **kotlin.String** | emoji/initial: tile colour. Default the page accent. |  [optional] |
| **appleBackground** | **kotlin.String** | Home-screen / share-sheet PNG icon: colour behind transparent areas (iOS paints them black). Default the page background. |  [optional] |
| **applePadding** | **kotlin.Int** | Home-screen PNG icon: inset in percent. Default 0. |  [optional] |
| **fallback** | [**inline**](#Fallback) | No avatar: the Linky Hub icon (platform) or an initial tile in the accent colour. Default platform. |  [optional] |


<a id="Source"></a>
## Enum: source
| Name | Value |
| ---- | ----- |
| source | avatar, upload, emoji, initial, none |


<a id="Shape"></a>
## Enum: shape
| Name | Value |
| ---- | ----- |
| shape | circle, rounded, square |


<a id="Fallback"></a>
## Enum: fallback
| Name | Value |
| ---- | ----- |
| fallback | platform, initial |



