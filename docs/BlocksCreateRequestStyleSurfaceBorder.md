
# BlocksCreateRequestStyleSurfaceBorder

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **width** | **kotlin.Int** | Default 1. |  [optional] |
| **style** | [**inline**](#Style) | Default \&quot;solid\&quot;. |  [optional] |
| **color** | **kotlin.String** | Use a colour like #4f46e5, #4f46e580 (with transparency), rgb(79 70 229 / 50%), hsl(243 75% 59%), oklch(0.51 0.23 277) or a name like white. |  [optional] |
| **gradient** | **kotlin.collections.List&lt;kotlin.String?&gt;** | Gradient border colours (replaces color). |  [optional] |
| **gradientMask** | **kotlin.Boolean** | Draw the gradient border as a masked ring, so a translucent fill shows what is behind the card, not the gradient. Default false. |  [optional] |


<a id="Style"></a>
## Enum: style
| Name | Value |
| ---- | ----- |
| style | solid, dashed, dotted, none |



