
# EventsCreateRequest

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **title** | **kotlin.String** |  |  |
| **slug** | **kotlin.String** |  |  |
| **startsAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) |  |  |
| **endsAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) |  |  |
| **timezone** | **kotlin.String** |  |  |
| **description** | **kotlin.String** |  |  [optional] |
| **joinUrl** | **kotlin.String** |  |  [optional] |
| **replayUrl** | **kotlin.String** |  |  [optional] |
| **capacity** | **kotlin.Int** |  |  [optional] |
| **priceCents** | **kotlin.Int** |  |  [optional] |
| **currency** | **kotlin.String** |  |  [optional] |
| **status** | [**inline**](#Status) |  |  [optional] |


<a id="Status"></a>
## Enum: status
| Name | Value |
| ---- | ----- |
| status | DRAFT, PUBLISHED, LIVE, ENDED, CANCELLED |



