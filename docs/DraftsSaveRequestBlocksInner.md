
# DraftsSaveRequestBlocksInner

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **type** | **kotlin.String** |  |  |
| **id** | **kotlin.String** | An existing block id to keep (with its clicks and product); omit for a new block. |  [optional] |
| **key** | **kotlin.String** | Stable name from a page spec; unique per page. |  [optional] |
| **settings** | [**kotlin.Any**](.md) |  |  [optional] |
| **style** | [**DraftsSaveRequestBlocksInnerStyle**](DraftsSaveRequestBlocksInnerStyle.md) |  |  [optional] |
| **hidden** | **kotlin.Boolean** |  |  [optional] |
| **locales** | [**kotlin.collections.Map&lt;kotlin.String, kotlin.Any&gt;**](kotlin.Any.md) | By language: this block’s translation override (text, swapped media, list items, _hidden). Omitted keeps what the live page has. |  [optional] |



