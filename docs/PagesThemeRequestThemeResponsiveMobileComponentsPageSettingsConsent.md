
# PagesThemeRequestThemeResponsiveMobileComponentsPageSettingsConsent

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **mode** | [**inline**](#Mode) | banner: tracking pixels load only after the visitor accepts. Default none (pixels load at once). |  [optional] |
| **regions** | [**inline**](#Regions) | Who sees the banner: everyone, or only visitors in the EU/EEA, UK and Switzerland (unknown country counts as EU). Default eu-uk. |  [optional] |
| **rememberDays** | **kotlin.Int** | Days a choice is remembered. Default 180. |  [optional] |
| **position** | [**inline**](#Position) | Where the banner sits. Default bottom. |  [optional] |
| **style** | [**inline**](#Style) | Full-width bar or a floating card. Default bar. |  [optional] |
| **showReject** | **kotlin.Boolean** | Show a Reject button next to Accept. Default true. |  [optional] |
| **googleConsentMode** | **kotlin.Boolean** | Load Google Analytics at once in Consent Mode (no cookies until accepted). Default true. |  [optional] |
| **granular** | **kotlin.Boolean** | Banner gets a Preferences panel with an Analytics and a Marketing switch. Default false (Accept/Reject only). |  [optional] |
| **provider** | [**inline**](#Provider) | Who asks for consent: builtin (our banner) or the creator’s own consent tool, connected under Pixels. A tool replaces the banner and gates pixels by its own per-category answer; nothing loads until it grants. Default builtin. |  [optional] |
| **respectGpc** | **kotlin.Boolean** | Treat Global Privacy Control / Do Not Track as a reject. Default false. |  [optional] |
| **gpcScope** | [**inline**](#GpcScope) | What GPC/DNT rejects: marketing only, or analytics too. Default marketing. |  [optional] |
| **euMode** | [**inline**](#EuMode) | EU/EEA, UK, Switzerland (and unknown country). Default opt-in. |  [optional] |
| **usMode** | [**inline**](#UsMode) | US states with privacy laws (all of the US when the state is unknown). Default: as otherMode. |  [optional] |
| **otherMode** | [**inline**](#OtherMode) | Everywhere else. Default opt-in with regions all, else none. |  [optional] |
| **reopenLink** | [**inline**](#ReopenLink) | Where the “Cookie settings” link sits once a choice is made (label: consentSettings). Default none; window.lhConsent.open() works either way. |  [optional] |
| **doNotSellLink** | **kotlin.Boolean** | In opt-out regions, show “Do not sell or share my personal information” in the footer (label: doNotSell). Default true. |  [optional] |
| **clientGeo** | **kotlin.Boolean** | When the server cannot place the visitor (a creator proxy that forwards no visitor IP), the browser asks Linky Hub for its own country/state (up to 1.5 s) before falling back to the strictest rules. Default true. |  [optional] |
| **cmpTimeoutMs** | **kotlin.Int** | With a consent tool: how long to wait for its answer before falling back to our own rule, and only in a detected opt-out region (unknown region stays closed). Default 3000. |  [optional] |
| **lucidaMode** | [**inline**](#LucidaMode) | Lucida before analytics consent. block: not loaded until granted; cookieless: loads at once, counting anonymously with no lc_* cookies or replay (needs cookieless mode on in the Lucida project), upgraded to full identity when analytics is granted. Default block. |  [optional] |
| **reloadOnWithdraw** | **kotlin.Boolean** | Reload the page after a visitor withdraws consent, as well as revoking at once. Default false. |  [optional] |
| **records** | **kotlin.Boolean** | Keep proof of each choice (pseudonymous id, choices, banner version, region, browser family; no IP). Default false. |  [optional] |
| **recordRetentionMonths** | **kotlin.Int** | Months consent records are kept. Default 12. |  [optional] |
| **googleMode** | [**inline**](#GoogleMode) | Consent Mode v2. basic: only Google Analytics loads before consent (as before); advanced: Google Ads and GTM load too, sending cookieless pings until granted. Default basic. |  [optional] |
| **googleUrlPassthrough** | **kotlin.Boolean** | Consent Mode url_passthrough: carry ad click ids in links while cookies are denied. Default false. |  [optional] |
| **googleAdsDataRedaction** | **kotlin.Boolean** | Consent Mode ads_data_redaction while ad_storage is denied. Default false. |  [optional] |
| **googleWaitForUpdate** | **kotlin.Int** | Consent Mode wait_for_update in ms (0 &#x3D; off). Default 0. |  [optional] |
| **googleRegionDefaults** | **kotlin.Boolean** | Apply the denied defaults only to EU/EEA, UK and Switzerland; granted elsewhere. Default false (denied everywhere). |  [optional] |


<a id="Mode"></a>
## Enum: mode
| Name | Value |
| ---- | ----- |
| mode | none, banner |


<a id="Regions"></a>
## Enum: regions
| Name | Value |
| ---- | ----- |
| regions | all, eu-uk |


<a id="Position"></a>
## Enum: position
| Name | Value |
| ---- | ----- |
| position | bottom, top, bottom-left, bottom-right |


<a id="Style"></a>
## Enum: style
| Name | Value |
| ---- | ----- |
| style | bar, card |


<a id="Provider"></a>
## Enum: provider
| Name | Value |
| ---- | ----- |
| provider | builtin, cookiemunch, cookiebot, onetrust, usercentrics, termly, iubenda, didomi, cookieyes, osano, axeptio, complianz, tcf |


<a id="GpcScope"></a>
## Enum: gpcScope
| Name | Value |
| ---- | ----- |
| gpcScope | marketing, all |


<a id="EuMode"></a>
## Enum: euMode
| Name | Value |
| ---- | ----- |
| euMode | opt-in, opt-out, none |


<a id="UsMode"></a>
## Enum: usMode
| Name | Value |
| ---- | ----- |
| usMode | opt-in, opt-out, none |


<a id="OtherMode"></a>
## Enum: otherMode
| Name | Value |
| ---- | ----- |
| otherMode | opt-in, opt-out, none |


<a id="ReopenLink"></a>
## Enum: reopenLink
| Name | Value |
| ---- | ----- |
| reopenLink | none, footer, floating |


<a id="LucidaMode"></a>
## Enum: lucidaMode
| Name | Value |
| ---- | ----- |
| lucidaMode | block, cookieless |


<a id="GoogleMode"></a>
## Enum: googleMode
| Name | Value |
| ---- | ----- |
| googleMode | basic, advanced |



