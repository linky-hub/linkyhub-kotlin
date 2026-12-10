
# DiscountsCreateRequest

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **code** | **kotlin.String** |  |  |
| **kind** | [**inline**](#Kind) |  |  |
| **&#x60;value&#x60;** | **kotlin.Int** | 1–100 for PERCENT; minor units for FIXED. |  |
| **currency** | **kotlin.String** |  |  [optional] |
| **maxRedemptions** | **kotlin.Int** |  |  [optional] |
| **maxPerBuyer** | **kotlin.Int** |  |  [optional] |
| **minSubtotalCents** | **kotlin.Int** |  |  [optional] |
| **startsAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) |  |  [optional] |
| **endsAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) |  |  [optional] |
| **productIds** | **kotlin.collections.List&lt;kotlin.String&gt;** | Omitted: every product. |  [optional] |


<a id="Kind"></a>
## Enum: kind
| Name | Value |
| ---- | ----- |
| kind | PERCENT, FIXED |



