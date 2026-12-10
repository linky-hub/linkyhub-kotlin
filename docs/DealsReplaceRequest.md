
# DealsReplaceRequest

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **brandName** | **kotlin.String** |  |  |
| **contactName** | **kotlin.String** |  |  [optional] |
| **contactEmail** | **kotlin.String** |  |  [optional] |
| **brandUrl** | **kotlin.String** |  |  [optional] |
| **valueCents** | **kotlin.Int** |  |  [optional] |
| **currency** | **kotlin.String** |  |  [optional] |
| **deliverables** | **kotlin.collections.List&lt;kotlin.String&gt;** | One entry per deliverable. |  [optional] |
| **dueAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) |  |  [optional] |
| **stage** | [**inline**](#Stage) |  |  [optional] |


<a id="Stage"></a>
## Enum: stage
| Name | Value |
| ---- | ----- |
| stage | LEAD, PITCHED, NEGOTIATING, AGREED, DELIVERED, PAID, LOST |



