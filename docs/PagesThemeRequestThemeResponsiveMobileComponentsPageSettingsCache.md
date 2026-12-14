
# PagesThemeRequestThemeResponsiveMobileComponentsPageSettingsCache

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **cdn** | **kotlin.Boolean** | Let CDNs (yours or ours) cache this page when nothing on it varies per visitor. Default false. |  [optional] |
| **sMaxAge** | **kotlin.Int** | Seconds a CDN may serve its copy. Default 300. |  [optional] |
| **staleWhileRevalidate** | **kotlin.Int** | Seconds a CDN may serve a stale copy while it refetches. Default 3600. |  [optional] |
| **cloudflarePurge** | **kotlin.Boolean** | Purge your own Cloudflare zone (Integrations → Cloudflare) when the page changes. Default false. |  [optional] |
| **cloudflarePurgeMode** | [**inline**](#CloudflarePurgeMode) | files: every URL of the page (base, each language, ?lang&#x3D;), any plan. prefixes: also purge by path prefix (Cloudflare Enterprise). Default files. |  [optional] |


<a id="CloudflarePurgeMode"></a>
## Enum: cloudflarePurgeMode
| Name | Value |
| ---- | ----- |
| cloudflarePurgeMode | files, prefixes |



