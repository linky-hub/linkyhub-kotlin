
# DraftsSaveRequestBlocksInnerStyle

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **textColor** | **kotlin.String** | Use a colour like #4f46e5, #4f46e580 (with transparency), rgb(79 70 229 / 50%), hsl(243 75% 59%), oklch(0.51 0.23 277) or a name like white. |  [optional] |
| **backgroundColor** | **kotlin.String** | Fills the block wrapper. |  [optional] |
| **buttonColor** | **kotlin.String** | Overrides the theme button colour inside this block. |  [optional] |
| **accentColor** | **kotlin.String** | Use a colour like #4f46e5, #4f46e580 (with transparency), rgb(79 70 229 / 50%), hsl(243 75% 59%), oklch(0.51 0.23 277) or a name like white. |  [optional] |
| **borderColor** | **kotlin.String** | Use a colour like #4f46e5, #4f46e580 (with transparency), rgb(79 70 229 / 50%), hsl(243 75% 59%), oklch(0.51 0.23 277) or a name like white. |  [optional] |
| **radius** | **kotlin.Int** | Corner radius in px for this block: its wrapper, buttons and every surface in it (cards, tiles, chips, inputs, media). Overrides the theme corners. |  [optional] |
| **padding** | **kotlin.Int** | Inner padding in px. |  [optional] |
| **spaceAbove** | **kotlin.Int** | Space above this block in px (-32 to 160); replaces the theme gap between blocks there. Unset &#x3D; the theme gap. |  [optional] |
| **spaceBelow** | **kotlin.Int** | Space below this block in px (-32 to 160); replaces the theme gap between blocks there. Unset &#x3D; the theme gap. |  [optional] |
| **fontFamily** | [**BlocksCreateRequestStyleFontFamily**](BlocksCreateRequestStyleFontFamily.md) |  |  [optional] |
| **align** | [**inline**](#Align) | Content alignment; overrides the theme default (components.spacing.align). |  [optional] |
| **look** | [**BlocksCreateRequestStyleLook**](BlocksCreateRequestStyleLook.md) |  |  [optional] |
| **mediaLoad** | [**BlocksCreateRequestStyleMediaLoad**](BlocksCreateRequestStyleMediaLoad.md) |  |  [optional] |
| **surface** | [**BlocksUpdateRequestStyleSurface**](BlocksUpdateRequestStyleSurface.md) |  |  [optional] |
| **animation** | [**inline**](#Animation) |  |  [optional] |
| **animationOptions** | [**BlocksCreateRequestStyleAnimationOptions**](BlocksCreateRequestStyleAnimationOptions.md) |  |  [optional] |
| **reveal** | [**inline**](#Reveal) | How this block enters with the page&#39;s reveal on scroll (theme motion.reveal); none opts it out. Absent &#x3D; the page&#39;s style. |  [optional] |
| **itemStagger** | **kotlin.Int** | Items of this block (cards, stats, images…) enter one after another, this many ms apart (0 to 400), when the block appears. Off for reduced motion. Absent/0 &#x3D; together. |  [optional] |
| **effects** | [**BlocksCreateRequestStyleEffects**](BlocksCreateRequestStyleEffects.md) |  |  [optional] |
| **itemEffects** | [**kotlin.collections.List&lt;BlocksCreateRequestStyleItemEffectsInner&gt;**](BlocksCreateRequestStyleItemEffectsInner.md) | Effects on one item only (the Nth link, card, image…): [{ item: 2, effects: [{ kind: \&quot;glow\&quot; }] }]. Wins over the item effects above. |  [optional] |
| **device** | [**inline**](#Device) | Show the block only on this device (CSS, breakpoint 768px). Absent &#x3D; both. |  [optional] |
| **responsive** | [**BlocksCreateRequestStyleResponsive**](BlocksCreateRequestStyleResponsive.md) |  |  [optional] |
| **responsiveStyle** | [**BlocksCreateRequestStyleResponsiveStyle**](BlocksCreateRequestStyleResponsiveStyle.md) |  |  [optional] |
| **order** | [**BlocksCreateRequestStyleOrder**](BlocksCreateRequestStyleOrder.md) |  |  [optional] |


<a id="Align"></a>
## Enum: align
| Name | Value |
| ---- | ----- |
| align | left, center, right |


<a id="Animation"></a>
## Enum: animation
| Name | Value |
| ---- | ----- |
| animation | none, in-fade, in-up, in-zoom, pulse, wiggle, bounce, glow |


<a id="Reveal"></a>
## Enum: reveal
| Name | Value |
| ---- | ----- |
| reveal | fade, up, down, left, right, zoom, blur, none |


<a id="Device"></a>
## Enum: device
| Name | Value |
| ---- | ----- |
| device | mobile, desktop |



