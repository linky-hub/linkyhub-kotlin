
# PagesThemeRequestThemeMotion

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **level** | [**inline**](#Level) | none turns every effect off; visitors who prefer reduced motion always get none. |  [optional] |
| **reveal** | [**PagesThemeRequestThemeMotionReveal**](PagesThemeRequestThemeMotionReveal.md) |  |  [optional] |
| **progressBar** | **kotlin.Boolean** | A thin bar at the top that fills as the visitor scrolls. |  [optional] |
| **progress** | [**PagesThemeRequestThemeMotionProgress**](PagesThemeRequestThemeMotionProgress.md) |  |  [optional] |
| **intro** | [**inline**](#Intro) | A skippable opening: the avatar (logo) or the display name, once per visit. |  [optional] |
| **introSkip** | [**inline**](#IntroSkip) | The skip control: a themed pill button, a plain text link, or none (tapping anywhere or any key still skips). |  [optional] |
| **introSkipLabel** | **kotlin.String** |  |  [optional] |
| **introSkipPosition** | [**inline**](#IntroSkipPosition) |  |  [optional] |
| **introDurationMs** | **kotlin.Int** | How long the intro shows before fading out. |  [optional] |
| **introRepeat** | [**inline**](#IntroRepeat) | session: once per visit; always: on every page load. |  [optional] |
| **introStyle** | [**PagesThemeRequestThemeMotionIntroStyle**](PagesThemeRequestThemeMotionIntroStyle.md) |  |  [optional] |
| **cursor** | [**inline**](#Cursor) | Desktop only; the system cursor stays usable. |  [optional] |
| **cursorEmoji** | **kotlin.String** |  |  [optional] |
| **cursorStyle** | [**PagesThemeRequestThemeMotionCursorStyle**](PagesThemeRequestThemeMotionCursorStyle.md) |  |  [optional] |
| **cursorTrail** | **kotlin.Boolean** | Fading dots behind the pointer; full level only. |  [optional] |
| **trail** | [**PagesThemeRequestThemeMotionTrail**](PagesThemeRequestThemeMotionTrail.md) |  |  [optional] |
| **effects** | **kotlin.Boolean** | Global switch for effects (page defaults and every block style.effects); false turns them all off. |  [optional] |
| **effectsPreset** | [**inline**](#EffectsPreset) | A ready-made set of effects for the whole page (avatar, name, buttons, cards…). A block&#39;s own style.effects for a target wins there. |  [optional] |
| **effectsDefaults** | [**PagesThemeRequestThemeMotionEffectsDefaults**](PagesThemeRequestThemeMotionEffectsDefaults.md) |  |  [optional] |
| **effectsIntensity** | [**java.math.BigDecimal**](java.math.BigDecimal.md) | Multiplies every effect&#39;s intensity; 0 turns them off. |  [optional] |
| **effectsSpeed** | [**java.math.BigDecimal**](java.math.BigDecimal.md) | Speeds every effect up (2 &#x3D; twice as fast) or down (0.5 &#x3D; half speed). |  [optional] |
| **colorSchemeToggle** | **kotlin.Boolean** | Legacy: same as scheme.toggle.enabled. |  [optional] |
| **scheme** | [**PagesThemeRequestThemeMotionScheme**](PagesThemeRequestThemeMotionScheme.md) |  |  [optional] |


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


<a id="EffectsPreset"></a>
## Enum: effectsPreset
| Name | Value |
| ---- | ----- |
| effectsPreset | none, playful, premium, neon, calm |



