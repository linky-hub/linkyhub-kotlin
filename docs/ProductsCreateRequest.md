
# ProductsCreateRequest

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **name** | **kotlin.String** |  |  |
| **priceCents** | **kotlin.Int** | In the smallest currency unit: 12.50 is 1250. |  |
| **description** | **kotlin.String** | Plain text; line breaks are kept. |  [optional] |
| **images** | [**kotlin.collections.List&lt;ProductsCreateRequestImagesInner&gt;**](ProductsCreateRequestImagesInner.md) | The whole gallery, cover first. |  [optional] |
| **compareAtCents** | **kotlin.Int** | Shown struck through. Null clears it. |  [optional] |
| **currency** | **kotlin.String** | ISO 4217. Defaults to USD. |  [optional] |
| **soldOut** | **kotlin.Boolean** |  |  [optional] |
| **allowCustomAmount** | **kotlin.Boolean** | Pay what you want: the buyer picks the amount. |  [optional] |
| **minimumCents** | **kotlin.Int** | With allowCustomAmount: the lowest amount accepted. |  [optional] |
| **isPhysical** | **kotlin.Boolean** | Shipped goods: checkout collects a shipping address and the order waits for fulfilment. |  [optional] |
| **inventory** | **kotlin.Int** | Units in stock; null for unlimited. |  [optional] |
| **pageId** | **kotlin.String** | Defaults to the main page. |  [optional] |
| **variants** | [**kotlin.collections.List&lt;ProductsCreateRequestVariantsInner&gt;**](ProductsCreateRequestVariantsInner.md) |  |  [optional] |
| **externalId** | **kotlin.String** | Your own id for it, unique per creator for your app. |  [optional] |



