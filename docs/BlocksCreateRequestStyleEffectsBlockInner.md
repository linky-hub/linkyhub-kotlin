
# BlocksCreateRequestStyleEffectsBlockInner

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **kind** | [**inline**](#Kind) |  |  |
| **trigger** | [**inline**](#Trigger) | Default depends on the kind (spin: hover, float: loop, blurIn: inView, spark: click). Pointer-follow kinds (tilt3d, magnet, spotlight) always follow the pointer. |  [optional] |
| **duration** | **kotlin.Int** | ms; default depends on the kind. |  [optional] |
| **delay** | **kotlin.Int** | ms |  [optional] |
| **intensity** | [**java.math.BigDecimal**](java.math.BigDecimal.md) | 1 is the default strength; for spin and flips it is the number of turns. |  [optional] |
| **easing** | [**inline**](#Easing) |  |  [optional] |
| **repeat** | **kotlin.Int** |  |  [optional] |
| **direction** | [**inline**](#Direction) | reverse spins counter-clockwise. |  [optional] |
| **color** | **kotlin.String** | For glow, shine, beams, rings, sparks and text effects; default the theme accent. |  [optional] |
| **emoji** | **kotlin.String** | emoji kind: what bursts out; default 🎉. |  [optional] |
| **separator** | [**inline**](#Separator) | rotatingWords: splits the text into the words that take turns; default ·. |  [optional] |
| **swap** | [**inline**](#Swap) | rotatingWords: how each word comes in; default fade. |  [optional] |
| **order** | [**inline**](#Order) | rotatingWords: take turns in order or at random; default sequence. |  [optional] |
| **pauseOnHover** | **kotlin.Boolean** | rotatingWords: hold the current word while the pointer is over it; default false. |  [optional] |
| **locale** | **kotlin.String** |  |  [optional] |


<a id="Kind"></a>
## Enum: kind
| Name | Value |
| ---- | ----- |
| kind | spin, wobble, jello, bounce, pulse, heartbeat, swing, shake, flipX, flipY, float, tilt3d, magnet, scalePop, rubberBand, rotateIn, grow, lift, shrink, glow, tint, shine, shimmer, gradientShift, hueRotate, spotlight, borderBeam, neonFlicker, shinyText, gradientText, splitLetters, wave, blurIn, glitch, typewriter, scramble, countUp, rotatingWords, spark, ripple, confetti, emoji, glowRing, orbitRing, blob, kenBurns |


<a id="Trigger"></a>
## Enum: trigger
| Name | Value |
| ---- | ----- |
| trigger | hover, inView, loop, click, press, load |


<a id="Easing"></a>
## Enum: easing
| Name | Value |
| ---- | ----- |
| easing | ease, ease-in, ease-out, ease-in-out, linear, spring, snappy |


<a id="Direction"></a>
## Enum: direction
| Name | Value |
| ---- | ----- |
| direction | normal, reverse, alternate |


<a id="Separator"></a>
## Enum: separator
| Name | Value |
| ---- | ----- |
| separator | ·, |, /, , |


<a id="Swap"></a>
## Enum: swap
| Name | Value |
| ---- | ----- |
| swap | fade, slide, flip, typewriter |


<a id="Order"></a>
## Enum: order
| Name | Value |
| ---- | ----- |
| order | sequence, random |



