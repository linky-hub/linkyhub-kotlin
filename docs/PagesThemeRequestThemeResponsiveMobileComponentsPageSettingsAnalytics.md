
# PagesThemeRequestThemeResponsiveMobileComponentsPageSettingsAnalytics

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **linkDetailRange** | [**inline**](#LinkDetailRange) | Range a link’s detail opens on. Default 30d. |  [optional] |
| **campaigns** | **kotlin.Boolean** | Show a Campaigns table (utm_source / medium / campaign on visits). Default false. |  [optional] |
| **geo** | [**inline**](#Geo) | Places below country level. Default country (no extra table). |  [optional] |
| **funnel** | **kotlin.Boolean** | Show the view → product click → checkout → paid funnel and revenue by source. Default false. |  [optional] |
| **digest** | [**inline**](#Digest) | The email summary: weekly (Mondays, last 7 days) or monthly (first Monday, last 28 days). Default weekly. |  [optional] |
| **digestRecipients** | **kotlin.String** | Extra addresses for the summary, comma-separated. The account email always gets it. |  [optional] |
| **digestTopLinks** | **kotlin.Boolean** | Summary: list the top links. Default false. |  [optional] |
| **digestCountries** | **kotlin.Boolean** | Summary: list the top countries. Default false. |  [optional] |


<a id="LinkDetailRange"></a>
## Enum: linkDetailRange
| Name | Value |
| ---- | ----- |
| linkDetailRange | 7d, 30d, 90d, 365d |


<a id="Geo"></a>
## Enum: geo
| Name | Value |
| ---- | ----- |
| geo | country, region, city |


<a id="Digest"></a>
## Enum: digest
| Name | Value |
| ---- | ----- |
| digest | weekly, monthly, off |



