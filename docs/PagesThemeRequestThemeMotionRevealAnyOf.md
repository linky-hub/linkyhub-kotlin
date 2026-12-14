
# PagesThemeRequestThemeMotionRevealAnyOf

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **style** | [**inline**](#Style) | How blocks enter: fade, slide from a side (up &#x3D; rises into place), zoom or blur. |  [optional] |
| **distancePx** | **kotlin.Int** | Slide distance in px, 0 to 120. Default by level: 10 (subtle), 28 (full). |  [optional] |
| **durationMs** | **kotlin.Int** | In ms, 100 to 2000. Default by level: 380 (subtle), 650 (full). |  [optional] |
| **easing** | [**inline**](#Easing) |  |  [optional] |
| **staggerMs** | **kotlin.Int** | Delay between blocks that enter together, ms. |  [optional] |
| **thresholdPct** | **kotlin.Int** | How far (% of the screen height) a block must be inside the view before it enters. |  [optional] |
| **once** | **kotlin.Boolean** | false: blocks hide again when scrolled out and re-enter. |  [optional] |


<a id="Style"></a>
## Enum: style
| Name | Value |
| ---- | ----- |
| style | fade, up, down, left, right, zoom, blur |


<a id="Easing"></a>
## Enum: easing
| Name | Value |
| ---- | ----- |
| easing | ease, ease-in, ease-out, ease-in-out, linear |



