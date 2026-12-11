
# BlocksUpdateRequest

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **settings** | [**kotlin.Any**](.md) | The full settings; checked against the block type’s schema. |  [optional] |
| **hidden** | **kotlin.Boolean** |  |  [optional] |
| **style** | [**BlocksUpdateRequestStyle**](BlocksUpdateRequestStyle.md) |  |  [optional] |
| **visibleFrom** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) |  |  [optional] |
| **visibleUntil** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) |  |  [optional] |
| **dryRun** | **kotlin.Boolean** | Validate the settings only; changes nothing. |  [optional] |
| **allowEmpty** | **kotlin.Boolean** | Allow emptying the type’s required content (see blocks.create). |  [optional] |



