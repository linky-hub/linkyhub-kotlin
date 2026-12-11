
# DraftsSaveRequestBlocksInnerStyle

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **textColor** | **kotlin.String** |  |  [optional] |
| **backgroundColor** | **kotlin.String** | Fills the block wrapper. |  [optional] |
| **buttonColor** | **kotlin.String** | Overrides the theme button colour inside this block. |  [optional] |
| **accentColor** | **kotlin.String** |  |  [optional] |
| **borderColor** | **kotlin.String** |  |  [optional] |
| **radius** | **kotlin.Int** | Corner radius in px, for the wrapper and the buttons in it. |  [optional] |
| **padding** | **kotlin.Int** | Inner padding in px. |  [optional] |
| **fontFamily** | [**inline**](#FontFamily) |  |  [optional] |
| **align** | [**inline**](#Align) | Content alignment; overrides the theme default (components.spacing.align). |  [optional] |
| **animation** | [**inline**](#Animation) |  |  [optional] |
| **device** | [**inline**](#Device) | Show the block only on this device (CSS, breakpoint 768px). Absent &#x3D; both. |  [optional] |
| **responsive** | [**BlocksCreateRequestStyleResponsive**](BlocksCreateRequestStyleResponsive.md) |  |  [optional] |


<a id="FontFamily"></a>
## Enum: fontFamily
| Name | Value |
| ---- | ----- |
| fontFamily | System, Georgia, Times New Roman, Courier New, Inter, Roboto, Open Sans, Lato, Montserrat, Poppins, Raleway, Nunito, Space Grotesk, DM Sans, Work Sans, Outfit, Manrope, Plus Jakarta Sans, Sora, Figtree, Rubik, Karla, Mulish, Urbanist, Lexend, Barlow, IBM Plex Sans, Source Sans 3, Noto Sans, Quicksand, Josefin Sans, Archivo, Red Hat Display, Epilogue, Albert Sans, Onest, Instrument Sans, Bricolage Grotesque, Schibsted Grotesk, Playfair Display, Merriweather, Lora, Libre Baskerville, Cormorant Garamond, EB Garamond, Crimson Pro, DM Serif Display, Fraunces, Instrument Serif, Source Serif 4, Noto Serif, Bodoni Moda, Young Serif, Bebas Neue, Oswald, Anton, Archivo Black, Abril Fatface, Righteous, Unbounded, Syne, Lobster, Bungee, Monoton, Rubik Mono One, Dela Gothic One, Pacifico, Caveat, Dancing Script, Satisfy, Great Vibes, Permanent Marker, Shadows Into Light, Kalam, JetBrains Mono, Space Mono, IBM Plex Mono, Fira Code, DM Mono, Roboto Mono |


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


<a id="Device"></a>
## Enum: device
| Name | Value |
| ---- | ----- |
| device | mobile, desktop |



