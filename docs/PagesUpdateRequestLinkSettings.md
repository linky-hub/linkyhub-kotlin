
# PagesUpdateRequestLinkSettings

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **linkRouting** | [**inline**](#LinkRouting) |  |  [optional] |
| **utmSource** | **kotlin.String** |  |  [optional] |
| **utmMedium** | **kotlin.String** |  |  [optional] |
| **utmCampaign** | **kotlin.String** |  |  [optional] |
| **utmContent** | **kotlin.String** |  |  [optional] |
| **defaultFollow** | [**inline**](#DefaultFollow) |  |  [optional] |
| **autoSponsored** | **kotlin.Boolean** |  |  [optional] |
| **sponsoredDomains** | **kotlin.collections.List&lt;kotlin.String&gt;** |  |  [optional] |
| **followDomains** | **kotlin.collections.List&lt;kotlin.String&gt;** |  |  [optional] |
| **nofollowDomains** | **kotlin.collections.List&lt;kotlin.String&gt;** |  |  [optional] |
| **defaultGate** | [**inline**](#DefaultGate) | Mark every link on the page as sensitive or age-restricted (links can override). |  [optional] |
| **attributionDays** | **kotlin.Int** | Credit a sale to the last link clicked within this many days (0 &#x3D; off). |  [optional] |


<a id="LinkRouting"></a>
## Enum: linkRouting
| Name | Value |
| ---- | ----- |
| linkRouting | direct, tracked |


<a id="DefaultFollow"></a>
## Enum: defaultFollow
| Name | Value |
| ---- | ----- |
| defaultFollow | nofollow, follow |


<a id="DefaultGate"></a>
## Enum: defaultGate
| Name | Value |
| ---- | ----- |
| defaultGate | none, sensitive, age |



