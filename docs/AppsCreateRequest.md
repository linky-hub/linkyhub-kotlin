
# AppsCreateRequest

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **slug** | **kotlin.String** | Lowercase letters, numbers and single hyphens. Fixed once registered. |  |
| **name** | **kotlin.String** |  |  |
| **homepageUrl** | **kotlin.String** | https, on a public host. |  |
| **redirectUris** | **kotlin.collections.List&lt;kotlin.String&gt;** | Matched exactly. Public clients may also use http://127.0.0.1:&lt;port&gt; or com.example.app:/callback. |  |
| **scopes** | [**inline**](#kotlin.collections.List&lt;Scopes&gt;) | Catalogue scopes the app will ask creators for. |  |
| **acceptTerms** | [**kotlin.Any**](.md) |  |  |
| **tagline** | **kotlin.String** |  |  [optional] |
| **description** | **kotlin.String** |  |  [optional] |
| **widgetUrl** | **kotlin.String** | Framed on pages that connect the app. Omit for an API-only app. |  [optional] |
| **category** | [**inline**](#Category) |  |  [optional] |
| **isPublic** | **kotlin.Boolean** | No secret: mobile, desktop and CLI apps (PKCE and the device flow). Fixed once registered. |  [optional] |


<a id="kotlin.collections.List<Scopes>"></a>
## Enum: scopes
| Name | Value |
| ---- | ----- |
| scopes | profile:read, analytics:read, pages:read, pages:write, products:read, products:write, inventory:write, orders:read, orders:read_customer, orders:write, discounts:read, discounts:write, affiliates:read, affiliates:write, audience:read, audience:write, broadcasts:write, payouts:read, links:read, links:write, media:write, orders:refund, events:read, events:write, events:read_attendees, bookings:read, bookings:write, invoices:read, invoices:write, deals:read, deals:write, teams:read, teams:write, profile:write, account:export, social:read, social:write, ai:generate, domains:write, pixels:write |


<a id="Category"></a>
## Enum: category
| Name | Value |
| ---- | ----- |
| category | music, video, commerce, community, productivity, analytics, other |



