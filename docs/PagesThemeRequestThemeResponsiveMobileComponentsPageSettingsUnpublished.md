
# PagesThemeRequestThemeResponsiveMobileComponentsPageSettingsUnpublished

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **mode** | [**inline**](#Mode) | What an unpublished page shows: the notice, a coming-soon page, or a redirect. Default notice. |  [optional] |
| **launchAt** | [**java.time.OffsetDateTime**](java.time.OffsetDateTime.md) | Coming soon: launch time (ISO 8601) for a countdown. |  [optional] |
| **redirectUrl** | **kotlin.String** | Redirect: where visitors go instead. |  [optional] |
| **collectEmails** | **kotlin.Boolean** | Coming soon: a waitlist form that adds visitors to the creator’s audience. Default false. |  [optional] |


<a id="Mode"></a>
## Enum: mode
| Name | Value |
| ---- | ----- |
| mode | notice, comingSoon, redirect |



