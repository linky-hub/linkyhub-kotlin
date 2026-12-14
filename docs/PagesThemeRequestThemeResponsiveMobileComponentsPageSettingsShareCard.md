
# PagesThemeRequestThemeResponsiveMobileComponentsPageSettingsShareCard

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **layout** | [**inline**](#Layout) | Card layout. Default left (avatar beside the name). |  [optional] |
| **avatarShape** | [**inline**](#AvatarShape) | Default circle. |  [optional] |
| **showAvatar** | **kotlin.Boolean** | Default true. |  [optional] |
| **showTagline** | **kotlin.Boolean** | Default true. |  [optional] |
| **tagline** | **kotlin.String** | Line under the name. Default: first line of the bio. |  [optional] |
| **titleSize** | **kotlin.Int** | Name size in px. Default 68. |  [optional] |
| **overlay** | [**java.math.BigDecimal**](java.math.BigDecimal.md) | Darkening over the background, 0–1. Default 0. |  [optional] |
| **customImage** | [**inline**](#CustomImage) | An uploaded share image (Page.ogImageUrl): normalize re-renders it as a 1200×630 PNG so WhatsApp, LinkedIn and iMessage accept it; direct links the upload as is. Default normalize. |  [optional] |
| **imageFit** | [**inline**](#ImageFit) | normalize: crop to fill (cover) or fit inside on the page background (contain). Default cover. |  [optional] |
| **focalX** | **kotlin.Int** | Horizontal focal point (%) kept when a picture is cropped to fill (uploaded share image, background, cover). Default 50. |  [optional] |
| **focalY** | **kotlin.Int** | Vertical focal point (%). Default 50. |  [optional] |
| **template** | [**inline**](#Template) | classic: avatar and name; cover: the background or avatar full bleed with the name over it; miniPage: a phone-style list of the first links; featured: the first product or link image beside the name. Default classic. |  [optional] |
| **buttons** | **kotlin.Int** | Link pills drawn on the card (miniPage defaults to 3, others 0). |  [optional] |
| **taglineLines** | **kotlin.Int** | Tagline lines before an ellipsis. Unset &#x3D; no limit. |  [optional] |
| **safeArea** | **kotlin.Int** | Padding (px) around the content. Default 80. |  [optional] |
| **squareSafe** | **kotlin.Boolean** | Keep content inside the central 630×630 so square crops (WhatsApp, iMessage) show all of it. Default false. |  [optional] |
| **squareVariant** | **kotlin.Boolean** | Also link a 1200×1200 square image (first for the small X card). Default false. |  [optional] |
| **blockPages** | [**inline**](#BlockPages) | Share links per block (/{username}/s/{blockId}) with their own preview card. Default off. |  [optional] |
| **showPrice** | **kotlin.Boolean** | Block share cards show the product price. Default true. |  [optional] |


<a id="Layout"></a>
## Enum: layout
| Name | Value |
| ---- | ----- |
| layout | left, center |


<a id="AvatarShape"></a>
## Enum: avatarShape
| Name | Value |
| ---- | ----- |
| avatarShape | circle, rounded, square |


<a id="CustomImage"></a>
## Enum: customImage
| Name | Value |
| ---- | ----- |
| customImage | normalize, direct |


<a id="ImageFit"></a>
## Enum: imageFit
| Name | Value |
| ---- | ----- |
| imageFit | cover, contain |


<a id="Template"></a>
## Enum: template
| Name | Value |
| ---- | ----- |
| template | classic, cover, miniPage, featured |


<a id="BlockPages"></a>
## Enum: blockPages
| Name | Value |
| ---- | ----- |
| blockPages | off, products, all |



