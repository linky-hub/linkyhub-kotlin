
# PagesThemeRequestThemeMotion

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **level** | [**inline**](#Level) | none turns every effect off; visitors who prefer reduced motion always get none. |  [optional] |
| **reveal** | **kotlin.Boolean** | Blocks fade in as they scroll into view. |  [optional] |
| **progressBar** | **kotlin.Boolean** | A thin bar at the top that fills as the visitor scrolls. |  [optional] |
| **intro** | [**inline**](#Intro) | A skippable opening: the avatar (logo) or the display name, once per visit. |  [optional] |
| **introSkip** | [**inline**](#IntroSkip) | The skip control: a themed pill button, a plain text link, or none (tapping anywhere or any key still skips). |  [optional] |
| **introSkipLabel** | **kotlin.String** |  |  [optional] |
| **introSkipPosition** | [**inline**](#IntroSkipPosition) |  |  [optional] |
| **introDurationMs** | **kotlin.Int** | How long the intro shows before fading out. |  [optional] |
| **introRepeat** | [**inline**](#IntroRepeat) | session: once per visit; always: on every page load. |  [optional] |
| **cursor** | [**inline**](#Cursor) | Desktop only; the system cursor stays usable. |  [optional] |
| **cursorEmoji** | **kotlin.String** |  |  [optional] |
| **cursorTrail** | **kotlin.Boolean** | Fading dots behind the pointer; full level only. |  [optional] |
| **colorSchemeToggle** | **kotlin.Boolean** | Shows a light/dark switch that sets data-lh-scheme on the page. |  [optional] |


<a id="Level"></a>
## Enum: level
| Name | Value |
| ---- | ----- |
| level | none, subtle, full |


<a id="Intro"></a>
## Enum: intro
| Name | Value |
| ---- | ----- |
| intro | none, logo, name |


<a id="IntroSkip"></a>
## Enum: introSkip
| Name | Value |
| ---- | ----- |
| introSkip | pill, link, none |


<a id="IntroSkipPosition"></a>
## Enum: introSkipPosition
| Name | Value |
| ---- | ----- |
| introSkipPosition | bottom-center, bottom-right, top-right |


<a id="IntroRepeat"></a>
## Enum: introRepeat
| Name | Value |
| ---- | ----- |
| introRepeat | session, always |


<a id="Cursor"></a>
## Enum: cursor
| Name | Value |
| ---- | ----- |
| cursor | default, dot, ring, glow, emoji |



