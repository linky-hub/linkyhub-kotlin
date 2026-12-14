
# PagesThemeRequestThemeResponsiveMobileComponentsButtons

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **primaryBg** | **kotlin.String** | Primary background |  [optional] |
| **primaryText** | **kotlin.String** | Primary text |  [optional] |
| **primaryBorder** | **kotlin.String** | Primary border |  [optional] |
| **borderWidth** | **kotlin.Int** | Border width (px, 0 to 6) |  [optional] |
| **radius** | **kotlin.Int** | Radius (px, 0 to 40) |  [optional] |
| **paddingY** | **kotlin.Int** | Padding (vertical) (px, 0 to 32) |  [optional] |
| **paddingX** | **kotlin.Int** | Padding (horizontal) (px, 0 to 48) |  [optional] |
| **linkPadding** | [**inline**](#LinkPadding) | Link blocks use this padding |  [optional] |
| **shadow** | [**inline**](#Shadow) | Shadow |  [optional] |
| **weight** | [**inline**](#Weight) | Weight |  [optional] |
| **textCase** | [**inline**](#TextCase) | Text case |  [optional] |
| **secondaryBg** | **kotlin.String** | Secondary background |  [optional] |
| **secondaryText** | **kotlin.String** | Secondary text |  [optional] |
| **secondaryBorder** | **kotlin.String** | Secondary border |  [optional] |
| **ghostText** | **kotlin.String** | Ghost text |  [optional] |
| **autoText** | [**inline**](#AutoText) | Primary text auto-contrast (black or white, whichever reads best on the button colour; overrides Primary text) |  [optional] |
| **hover** | [**inline**](#Hover) | Hover |  [optional] |
| **hoverAmount** | **kotlin.Int** | Hover amount (%, 0 to 30) |  [optional] |
| **hoverBg** | **kotlin.String** | Primary background on hover |  [optional] |
| **hoverText** | **kotlin.String** | Primary text on hover |  [optional] |
| **linkHover** | [**inline**](#LinkHover) | Link blocks use this hover/press too |  [optional] |
| **feedbackStyle** | [**inline**](#FeedbackStyle) | Link \&quot;Copied\&quot; feedback |  [optional] |
| **pressScale** | **kotlin.Int** | Size while pressed (%, 90 to 100) |  [optional] |
| **transitionMs** | **kotlin.Int** | Hover/press transition (ms, 0 to 600) |  [optional] |
| **transitionEase** | [**inline**](#TransitionEase) | Hover/press easing |  [optional] |
| **loadingStyle** | [**inline**](#LoadingStyle) | While submitting |  [optional] |
| **fontSize** | **kotlin.Int** | Text size (px, 11 to 22) |  [optional] |
| **gap** | **kotlin.Int** | Gap between icon and text (px, 0 to 24) |  [optional] |
| **secondaryBorderWidth** | **kotlin.Int** | Secondary border width (px, 0 to 6) |  [optional] |
| **ghostHoverTint** | **kotlin.Int** | Ghost hover tint (%, 0 to 30) |  [optional] |


<a id="LinkPadding"></a>
## Enum: linkPadding
| Name | Value |
| ---- | ----- |
| linkPadding | preset, theme |


<a id="Shadow"></a>
## Enum: shadow
| Name | Value |
| ---- | ----- |
| shadow | none, sm, md, lg, hard, glow |


<a id="Weight"></a>
## Enum: weight
| Name | Value |
| ---- | ----- |
| weight | 400, 500, 600, 700, 800 |


<a id="TextCase"></a>
## Enum: textCase
| Name | Value |
| ---- | ----- |
| textCase | none, uppercase |


<a id="AutoText"></a>
## Enum: autoText
| Name | Value |
| ---- | ----- |
| autoText | on, off |


<a id="Hover"></a>
## Enum: hover
| Name | Value |
| ---- | ----- |
| hover | brighten, darken, lift, scale, none |


<a id="LinkHover"></a>
## Enum: linkHover
| Name | Value |
| ---- | ----- |
| linkHover | off, on |


<a id="FeedbackStyle"></a>
## Enum: feedbackStyle
| Name | Value |
| ---- | ----- |
| feedbackStyle | overlay, replaceText, toast |


<a id="TransitionEase"></a>
## Enum: transitionEase
| Name | Value |
| ---- | ----- |
| transitionEase | ease, ease-out, ease-in-out, linear, spring |


<a id="LoadingStyle"></a>
## Enum: loadingStyle
| Name | Value |
| ---- | ----- |
| loadingStyle | text, spinner, spinner+text |



