
# PagesThemeRequestThemeResponsiveMobileComponentsPageSettingsSeo

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **index** | **kotlin.Boolean** | Let search engines list the page. Default true (drafts and locked pages are never indexed). |  [optional] |
| **follow** | **kotlin.Boolean** | Let search engines follow the page’s links. Default true. |  [optional] |
| **noarchive** | **kotlin.Boolean** | Ask search engines not to keep a cached copy. Default false. |  [optional] |
| **noimageindex** | **kotlin.Boolean** | Ask search engines not to index the page’s images. Default false. |  [optional] |
| **ogType** | [**inline**](#OgType) | Open Graph type. Default profile. |  [optional] |
| **twitterCard** | [**inline**](#TwitterCard) | X/Twitter card size. Default summary_large_image. |  [optional] |
| **twitterHandle** | **kotlin.String** | The creator’s X handle (twitter:creator). |  [optional] |
| **ogImageAlt** | **kotlin.String** | Alt text of the share image. Default the page title. |  [optional] |
| **siteName** | **kotlin.String** | og:site_name, {name}/{username} filled in. Default {name}. |  [optional] |
| **twitterSite** | **kotlin.String** | twitter:site handle. Default none. |  [optional] |
| **lockedPreview** | [**inline**](#LockedPreview) | Password-protected pages: full shares name and bio as usual; minimal shares only the name. Default full. |  [optional] |
| **shareImageHost** | [**inline**](#ShareImageHost) | Served through your own site (proxy): site links the share image on your address (needs a proxy snippet copied after this option existed). Default linkyhub. |  [optional] |
| **schemaType** | [**inline**](#SchemaType) | What the page is about. Default Person. |  [optional] |
| **schemaSameAs** | [**inline**](#SchemaSameAs) | auto: the social links become sameAs. Default auto. |  [optional] |
| **schemaBlocks** | **kotlin.Boolean** | Include the blocks’ nodes (FAQ, products, events, reviews, videos, locations, releases). Default true. |  [optional] |
| **includeInSitemap** | **kotlin.Boolean** | List the page in sitemaps. Default true (never when not indexed). |  [optional] |
| **verifyGoogle** | **kotlin.String** | google-site-verification content. |  [optional] |
| **verifyBing** | **kotlin.String** | msvalidate.01 content. |  [optional] |
| **verifyPinterest** | **kotlin.String** | p:domain_verify content. |  [optional] |
| **verifyYandex** | **kotlin.String** | yandex-verification content. |  [optional] |
| **verifyFacebook** | **kotlin.String** | facebook-domain-verification content. |  [optional] |
| **titleSuffix** | **kotlin.String** | Appended to the title, e.g. \&quot; | Shop\&quot;. Default none. |  [optional] |
| **descriptionMaxLength** | **kotlin.Int** | Trim the description at a word boundary to this length. Unset &#x3D; as written. |  [optional] |
| **ogLocale** | **kotlin.Boolean** | Emit og:locale and og:locale:alternate from the page’s languages. Default true. |  [optional] |
| **canonical** | [**inline**](#Canonical) | auto: site URL &gt; custom domain &gt; Linky Hub URL; verified: like auto, but the site URL only once the site check has passed; url: canonicalUrl. Default auto. |  [optional] |
| **canonicalUrl** | **kotlin.String** | The canonical when canonical is url. |  [optional] |
| **siteRecheckDays** | **kotlin.Int** | canonical verified: re-run the site check this often (days); a site that no longer serves the page loses the mark. 0 &#x3D; never. Default 7. |  [optional] |
| **aiCrawlers** | [**inline**](#AiCrawlers) | On a custom domain, robots.txt allows or blocks AI crawlers (GPTBot, ClaudeBot, PerplexityBot…). Default allow. |  [optional] |
| **llmsTxt** | **kotlin.Boolean** | Serve an llms.txt for the page (/{username}/llms.txt, /llms.txt on a custom domain). Default false. |  [optional] |
| **indexNow** | **kotlin.Boolean** | Tell IndexNow engines (Bing, Yandex…) when the page changes. Default false. |  [optional] |
| **renameRedirectDays** | **kotlin.Int** | After a username change, the old /{username} redirects here for this many days. Default 0 (off). |  [optional] |
| **preloadHero** | **kotlin.Boolean** | Load the header avatar first (fetchpriority&#x3D;high) for a faster LCP. Default false. |  [optional] |
| **listInSitemap** | **kotlin.Boolean** | List the page in the linkyhub.net sitemap. Default false. |  [optional] |
| **sitemapPriority** | [**java.math.BigDecimal**](java.math.BigDecimal.md) | Sitemap priority, 0–1. Default 0.5 (not emitted when unset). |  [optional] |
| **focusKeyword** | **kotlin.String** | Keyword the SEO checklist looks for in title, description, name and alt text. |  [optional] |
| **checklist** | **kotlin.Boolean** | Show the SEO checklist in the editor. Default true. |  [optional] |
| **publishWarnings** | **kotlin.Boolean** | Show the count of open SEO checklist items on the Publish button. Default true. |  [optional] |
| **previewTargets** | [**inline**](#PreviewTargets) | Previews in the SEO tab: all (Google, iMessage, X), google, share (iMessage and X) or none. Default all. |  [optional] |
| **structuredData** | **kotlin.Boolean** | One schema.org JSON-LD graph: ProfilePage and its entity, plus FAQ, products, events, reviews, videos, releases and locations from blocks (schemaBlocks; each block can opt out). Default false. |  [optional] |


<a id="OgType"></a>
## Enum: ogType
| Name | Value |
| ---- | ----- |
| ogType | profile, website |


<a id="TwitterCard"></a>
## Enum: twitterCard
| Name | Value |
| ---- | ----- |
| twitterCard | summary_large_image, summary |


<a id="LockedPreview"></a>
## Enum: lockedPreview
| Name | Value |
| ---- | ----- |
| lockedPreview | full, minimal |


<a id="ShareImageHost"></a>
## Enum: shareImageHost
| Name | Value |
| ---- | ----- |
| shareImageHost | linkyhub, site |


<a id="SchemaType"></a>
## Enum: schemaType
| Name | Value |
| ---- | ----- |
| schemaType | Person, Organization, LocalBusiness, Brand |


<a id="SchemaSameAs"></a>
## Enum: schemaSameAs
| Name | Value |
| ---- | ----- |
| schemaSameAs | auto, off |


<a id="Canonical"></a>
## Enum: canonical
| Name | Value |
| ---- | ----- |
| canonical | auto, verified, linkyhub, domain, url |


<a id="AiCrawlers"></a>
## Enum: aiCrawlers
| Name | Value |
| ---- | ----- |
| aiCrawlers | allow, block |


<a id="PreviewTargets"></a>
## Enum: previewTargets
| Name | Value |
| ---- | ----- |
| previewTargets | all, google, share, none |



