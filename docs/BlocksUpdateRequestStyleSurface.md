
# BlocksUpdateRequestStyleSurface

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **preset** | [**inline**](#Preset) | Named starting point; the other keys override it. |  [optional] |
| **fill** | [**inline**](#Fill) | none | solid (color) | gradient | image | glass | tint (accent/secondary wash). |  [optional] |
| **color** | **kotlin.String** | Solid fill colour. |  [optional] |
| **gradient** | [**BlocksCreateRequestStyleSurfaceGradient**](BlocksCreateRequestStyleSurfaceGradient.md) |  |  [optional] |
| **image** | [**BlocksCreateRequestStyleSurfaceImage**](BlocksCreateRequestStyleSurfaceImage.md) |  |  [optional] |
| **glass** | [**BlocksCreateRequestStyleSurfaceGlass**](BlocksCreateRequestStyleSurfaceGlass.md) |  |  [optional] |
| **tint** | [**BlocksCreateRequestStyleSurfaceTint**](BlocksCreateRequestStyleSurfaceTint.md) |  |  [optional] |
| **border** | [**BlocksUpdateRequestStyleSurfaceBorder**](BlocksUpdateRequestStyleSurfaceBorder.md) |  |  [optional] |
| **shadow** | [**BlocksCreateRequestStyleSurfaceShadow**](BlocksCreateRequestStyleSurfaceShadow.md) |  |  [optional] |
| **padding** | [**inline**](#Padding) | Density. |  [optional] |
| **radius** | **kotlin.Int** | Corner radius in px (sets the card shape token). |  [optional] |
| **text** | **kotlin.String** | Use a colour like #4f46e5, #4f46e580 (with transparency), rgb(79 70 229 / 50%), hsl(243 75% 59%), oklch(0.51 0.23 277) or a name like white. |  [optional] |
| **hover** | [**inline**](#Hover) |  |  [optional] |
| **hoverMs** | **kotlin.Int** | Hover transition in ms (off under reduced motion). |  [optional] |
| **accent** | **kotlin.String** | Accent for this surface: icon tile, accent borders, glow. |  [optional] |


<a id="Preset"></a>
## Enum: preset
| Name | Value |
| ---- | ----- |
| preset | glass, soft-tint, outline, elevated, gradient-pop, neon-edge, paper |


<a id="Fill"></a>
## Enum: fill
| Name | Value |
| ---- | ----- |
| fill | none, solid, gradient, image, glass, tint |


<a id="Padding"></a>
## Enum: padding
| Name | Value |
| ---- | ----- |
| padding | none, compact, normal, roomy, spacious |


<a id="Hover"></a>
## Enum: hover
| Name | Value |
| ---- | ----- |
| hover | none, lift, glow, tilt, border-accent, fill-shift, scale |



