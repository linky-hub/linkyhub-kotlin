
# PagesThemeRequestThemeResponsiveMobileComponentsMedia

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **placeholder** | [**inline**](#Placeholder) | Placeholder while loading: poster | blur | dominant | surface | skeleton | none |  [optional] |
| **reveal** | [**inline**](#Reveal) | Reveal: fade | blur-to-sharp | scale-in | slide-up | wipe | dissolve | none |  [optional] |
| **duration** | **kotlin.Int** | Reveal duration (ms, 0 to 3000) |  [optional] |
| **easing** | [**inline**](#Easing) | Reveal easing: ease | ease-in | ease-out | ease-in-out | linear | spring |  [optional] |
| **delay** | **kotlin.Int** | Reveal delay (ms, 0 to 2000) |  [optional] |
| **background** | **kotlin.String** | Background behind media |  [optional] |
| **preload** | [**inline**](#Preload) | Loading: eager | near | lazy |  [optional] |
| **nearMargin** | **kotlin.Int** | Start loading this far before view (px, 0 to 2000) |  [optional] |
| **keepLastFrame** | **kotlin.Boolean** | Paused video keeps its last frame (default true) |  [optional] |
| **posterFit** | [**inline**](#PosterFit) | Poster fit: cover | contain |  [optional] |
| **srcset** | [**inline**](#Srcset) | Responsive image sizes (srcset): off | on |  [optional] |
| **quality** | **kotlin.Int** | Image quality with responsive sizes (%, 30 to 100) |  [optional] |
| **priority** | [**inline**](#Priority) | Fetch priority: auto | high | low |  [optional] |


<a id="Placeholder"></a>
## Enum: placeholder
| Name | Value |
| ---- | ----- |
| placeholder | poster, blur, dominant, surface, skeleton, none |


<a id="Reveal"></a>
## Enum: reveal
| Name | Value |
| ---- | ----- |
| reveal | fade, blur-to-sharp, scale-in, slide-up, wipe, dissolve, none |


<a id="Easing"></a>
## Enum: easing
| Name | Value |
| ---- | ----- |
| easing | ease, ease-in, ease-out, ease-in-out, linear, spring |


<a id="Preload"></a>
## Enum: preload
| Name | Value |
| ---- | ----- |
| preload | eager, near, lazy |


<a id="PosterFit"></a>
## Enum: posterFit
| Name | Value |
| ---- | ----- |
| posterFit | cover, contain |


<a id="Srcset"></a>
## Enum: srcset
| Name | Value |
| ---- | ----- |
| srcset | off, on |


<a id="Priority"></a>
## Enum: priority
| Name | Value |
| ---- | ----- |
| priority | auto, high, low |



