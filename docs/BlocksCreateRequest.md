
# BlocksCreateRequest

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **type** | **kotlin.String** | A block type, e.g. LINK, TEXT, PRODUCT. |  |
| **afterBlockId** | **kotlin.String** |  |  [optional] |
| **settings** | [**kotlin.Any**](.md) | Checked against the block type’s schema. |  [optional] |
| **style** | [**BlocksCreateRequestStyle**](BlocksCreateRequestStyle.md) |  |  [optional] |
| **dryRun** | **kotlin.Boolean** | Validate only: returns the settings as they would be saved, and creates nothing. |  [optional] |
| **allowEmpty** | **kotlin.Boolean** | Allow a block whose required content (e.g. SOCIAL items, GALLERY images) is empty. Off by default: such blocks render nothing. |  [optional] |



