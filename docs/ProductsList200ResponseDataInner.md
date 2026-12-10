
# ProductsList200ResponseDataInner

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **id** | **kotlin.String** |  |  |
| **kind** | **kotlin.String** |  |  |
| **name** | **kotlin.String** |  |  |
| **images** | [**kotlin.collections.List&lt;ProductsList200ResponseDataInnerImagesInner&gt;**](ProductsList200ResponseDataInnerImagesInner.md) |  |  |
| **priceCents** | **kotlin.Int** |  |  |
| **currency** | **kotlin.String** |  |  |
| **isActive** | **kotlin.Boolean** |  |  |
| **isPhysical** | **kotlin.Boolean** |  |  |
| **soldOut** | **kotlin.Boolean** |  |  |
| **variants** | [**kotlin.collections.List&lt;ProductsList200ResponseDataInnerVariantsInner&gt;**](ProductsList200ResponseDataInnerVariantsInner.md) |  |  |
| **salesCount** | **kotlin.Int** |  |  |
| **source** | [**inline**](#Source) |  |  |
| **editableInPlace** | **kotlin.Boolean** |  |  |
| **updatedAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) | The latest change to the product or any of its variants. |  |
| **blockId** | **kotlin.String** |  |  [optional] |
| **description** | **kotlin.String** |  |  [optional] |
| **compareAtCents** | **kotlin.Int** |  |  [optional] |
| **inventory** | **kotlin.Int** |  |  [optional] |
| **externalId** | **kotlin.String** | Your own id for the product, as you set it. Other apps never see it. |  [optional] |
| **url** | **kotlin.String** | The product on the creator’s public page; null when no block sells it. |  [optional] |


<a id="Source"></a>
## Enum: source
| Name | Value |
| ---- | ----- |
| source | block, shopify, print-on-demand, external |



