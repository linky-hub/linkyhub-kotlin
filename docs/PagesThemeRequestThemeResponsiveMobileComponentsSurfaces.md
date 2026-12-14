
# PagesThemeRequestThemeResponsiveMobileComponentsSurfaces

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **corners** | [**inline**](#Corners) | Corners |  [optional] |
| **roundness** | **kotlin.Int** | Corner roundness (px, 0 to 48) |  [optional] |
| **cardBg** | **kotlin.String** | Card background |  [optional] |
| **cardBorder** | **kotlin.String** | Card border |  [optional] |
| **cardBorderWidth** | **kotlin.Int** | Card border width (px, 0 to 8) |  [optional] |
| **cardRadius** | **kotlin.Int** | Card radius (px, 0 to 48) |  [optional] |
| **cardShadow** | [**inline**](#CardShadow) | Card shadow |  [optional] |
| **cardBlur** | **kotlin.Int** | Card glass blur (px, 0 to 40) |  [optional] |
| **outlineColor** | **kotlin.String** | Outline base colour (cards, tiles, chips; default the text colour) |  [optional] |
| **outlineStrength** | [**inline**](#OutlineStrength) | Outline strength (% of built-in; keeps weak/normal/hover steps) |  [optional] |
| **tintBg** | **kotlin.String** | Tint base colour (tiles, rows, placeholders; default the text colour) |  [optional] |
| **tintStrength** | [**inline**](#TintStrength) | Tint strength (% of built-in; keeps the steps) |  [optional] |
| **floatShadow** | [**inline**](#FloatShadow) | Floating element shadow (buttons, popovers) |  [optional] |
| **shadowColor** | **kotlin.String** | Shadow colour (every shadow preset) |  [optional] |
| **shadowStrength** | **kotlin.Int** | Shadow strength (%, 0 to 200) |  [optional] |
| **scrimBg** | **kotlin.String** | Scrim on media (labels, overlays) |  [optional] |
| **scrimText** | **kotlin.String** | Text on scrim |  [optional] |
| **mediaBg** | **kotlin.String** | Media letterbox background |  [optional] |
| **dividerColor** | **kotlin.String** | Divider colour |  [optional] |
| **dividerWidth** | **kotlin.Int** | Divider width (px, 0 to 8) |  [optional] |
| **dividerStyle** | [**inline**](#DividerStyle) | Divider style |  [optional] |
| **chipBg** | **kotlin.String** | Badge/chip background |  [optional] |
| **chipText** | **kotlin.String** | Badge/chip text |  [optional] |
| **chipActiveBg** | **kotlin.String** | Selected chip background |  [optional] |
| **chipActiveText** | **kotlin.String** | Selected chip text |  [optional] |
| **chipRadius** | **kotlin.Int** | Chip radius (px, 0 to 40) |  [optional] |
| **tooltipBg** | **kotlin.String** | Tooltip background |  [optional] |
| **tooltipText** | **kotlin.String** | Tooltip text |  [optional] |
| **tooltipRadius** | **kotlin.Int** | Tooltip radius (px, 0 to 24) |  [optional] |
| **overlay** | **kotlin.String** | Modal overlay |  [optional] |
| **overlayBlur** | **kotlin.Int** | Modal overlay blur (px, 0 to 40) |  [optional] |
| **lightboxBg** | **kotlin.String** | Full-screen image backdrop (unset &#x3D; modal overlay) |  [optional] |
| **lightboxBlur** | **kotlin.Int** | Full-screen image backdrop blur (px, 0 to 24) |  [optional] |
| **modalBg** | **kotlin.String** | Modal background |  [optional] |
| **modalText** | **kotlin.String** | Modal text |  [optional] |
| **modalRadius** | **kotlin.Int** | Modal radius (px, 0 to 48) |  [optional] |
| **modalAnimation** | [**inline**](#ModalAnimation) | Modal entrance |  [optional] |
| **modalMs** | **kotlin.Int** | Modal entrance duration (ms, 0 to 800) |  [optional] |
| **toastBg** | **kotlin.String** | Toast background |  [optional] |
| **toastText** | **kotlin.String** | Toast text |  [optional] |
| **toastRadius** | **kotlin.Int** | Toast radius (px, 0 to 32) |  [optional] |
| **toastPosition** | [**inline**](#ToastPosition) | Toast position |  [optional] |
| **toastOffset** | **kotlin.Int** | Toast distance from the screen edge (px, 0 to 96) |  [optional] |
| **toastDurationMs** | **kotlin.Int** | Toast shows for (ms, 1000 to 15000) |  [optional] |
| **toastErrorBg** | **kotlin.String** | Error toast background (unset &#x3D; the error colour) |  [optional] |
| **toastErrorText** | **kotlin.String** | Error toast text |  [optional] |
| **skeletonBase** | **kotlin.String** | Loading shimmer base |  [optional] |
| **skeletonShine** | **kotlin.String** | Loading shimmer shine |  [optional] |
| **skeletonRadius** | **kotlin.Int** | Loading shimmer radius (px, 0 to 32) |  [optional] |
| **skeletonStyle** | [**inline**](#SkeletonStyle) | Loading placeholder animation |  [optional] |
| **skeletonMs** | **kotlin.Int** | Loading placeholder cycle (ms, 600 to 4000) |  [optional] |
| **cardHover** | [**inline**](#CardHover) | Card hover |  [optional] |


<a id="Corners"></a>
## Enum: corners
| Name | Value |
| ---- | ----- |
| corners | match-buttons, custom |


<a id="CardShadow"></a>
## Enum: cardShadow
| Name | Value |
| ---- | ----- |
| cardShadow | none, sm, md, lg, hard, glow |


<a id="OutlineStrength"></a>
## Enum: outlineStrength
| Name | Value |
| ---- | ----- |
| outlineStrength | 0, 25, 50, 75, 100, 125, 150, 200, 300 |


<a id="TintStrength"></a>
## Enum: tintStrength
| Name | Value |
| ---- | ----- |
| tintStrength | 0, 25, 50, 75, 100, 125, 150, 200, 300 |


<a id="FloatShadow"></a>
## Enum: floatShadow
| Name | Value |
| ---- | ----- |
| floatShadow | none, sm, md, lg, hard, glow |


<a id="DividerStyle"></a>
## Enum: dividerStyle
| Name | Value |
| ---- | ----- |
| dividerStyle | solid, dashed, dotted |


<a id="ModalAnimation"></a>
## Enum: modalAnimation
| Name | Value |
| ---- | ----- |
| modalAnimation | up, fade, zoom, none |


<a id="ToastPosition"></a>
## Enum: toastPosition
| Name | Value |
| ---- | ----- |
| toastPosition | bottom, top, bottom-left, bottom-right, top-right |


<a id="SkeletonStyle"></a>
## Enum: skeletonStyle
| Name | Value |
| ---- | ----- |
| skeletonStyle | shimmer, pulse, static |


<a id="CardHover"></a>
## Enum: cardHover
| Name | Value |
| ---- | ----- |
| cardHover | ring, lift, shadow, none |



