
# PagesApplyRequest

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **spec** | [**PagesApplyRequestSpec**](PagesApplyRequestSpec.md) |  |  |
| **prune** | **kotlin.Boolean** | Remove blocks that have no key. Default false: they are left alone and listed as unmanaged. |  [optional] |
| **pruneFields** | **kotlin.Boolean** | Clear block settings the live block has but the spec leaves out (default false: omitted settings are kept). null on a setting always clears it. |  [optional] |
| **allowEmpty** | **kotlin.Boolean** | Allow new blocks whose required content is empty. |  [optional] |
| **draft** | **kotlin.Boolean** | Compare with (plan) or write to (apply) the page’s draft instead of the live page. |  [optional] |
| **publish** | **kotlin.Boolean** | Default true: publish the page if it is not live yet. Ignored with draft. |  [optional] |



