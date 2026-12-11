
# PagesPlanRequestBlocksInner

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **key** | **kotlin.String** | Stable name, unique on the page; how apply matches blocks. |  |
| **type** | **kotlin.String** | A block type, e.g. LINK; GET /block-types lists them. |  |
| **settings** | [**kotlin.Any**](.md) | The type’s settings. Omitted keeps an existing block’s settings (defaults for a new one); a setting set to null is cleared (back to its default). |  [optional] |
| **style** | [**PagesPlanRequestBlocksInnerStyle**](PagesPlanRequestBlocksInnerStyle.md) |  |  [optional] |
| **visible** | **kotlin.Boolean** | Default true for a new block; omitted keeps an existing block’s visibility. |  [optional] |
| **responsive** | [**PagesPlanRequestBlocksInnerResponsive**](PagesPlanRequestBlocksInnerResponsive.md) |  |  [optional] |
| **translations** | [**kotlin.collections.Map&lt;kotlin.String, kotlin.Any&gt;**](kotlin.Any.md) | By language: this block’s translation override. Omitted keeps the stored translations. |  [optional] |



