# TeamsApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**teamsBrandingGet**](TeamsApi.md#teamsBrandingGet) | **GET** /teams/{teamId}/branding | A team’s brand kit: logo and colours. |
| [**teamsBrandingUpdate**](TeamsApi.md#teamsBrandingUpdate) | **PUT** /teams/{teamId}/branding | Set the logo and colours. Colours replace the whole set; anything but #rgb or #rrggbb is dropped. |
| [**teamsCreate**](TeamsApi.md#teamsCreate) | **POST** /teams | Create a team, owned by the creator (Business). |
| [**teamsDelete**](TeamsApi.md#teamsDelete) | **DELETE** /teams/{teamId} | Delete a team. Its profiles survive, detached from it. |
| [**teamsGet**](TeamsApi.md#teamsGet) | **GET** /teams/{teamId} | A team’s members and pending invites. |
| [**teamsInvitesCreate**](TeamsApi.md#teamsInvitesCreate) | **POST** /teams/{teamId}/invites | Invite someone to a team. |
| [**teamsInvitesDelete**](TeamsApi.md#teamsInvitesDelete) | **DELETE** /teams/{teamId}/invites/{inviteId} | Withdraw a pending invite. |
| [**teamsList**](TeamsApi.md#teamsList) | **GET** /teams | Teams the creator belongs to, and their role in each. |
| [**teamsMembersDelete**](TeamsApi.md#teamsMembersDelete) | **DELETE** /teams/{teamId}/members/{memberUserId} | Remove a member from a team. |
| [**teamsMembersUpdate**](TeamsApi.md#teamsMembersUpdate) | **PATCH** /teams/{teamId}/members/{memberUserId} | Change a member’s role. |
| [**teamsProfilesCreate**](TeamsApi.md#teamsProfilesCreate) | **POST** /teams/{teamId}/profiles | Add a profile to a team, under a new username, as a draft page. |
| [**teamsProfilesList**](TeamsApi.md#teamsProfilesList) | **GET** /teams/{teamId}/profiles | The extra profiles a team publishes. |
| [**teamsUpdate**](TeamsApi.md#teamsUpdate) | **PATCH** /teams/{teamId} | Rename a team. |


<a id="teamsBrandingGet"></a>
# **teamsBrandingGet**
> kotlin.Any teamsBrandingGet(teamId)

A team’s brand kit: logo and colours.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = TeamsApi()
val teamId : kotlin.String = teamId_example // kotlin.String | 
try {
    val result : kotlin.Any = apiInstance.teamsBrandingGet(teamId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling TeamsApi#teamsBrandingGet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling TeamsApi#teamsBrandingGet")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **teamId** | **kotlin.String**|  | |

### Return type

[**kotlin.Any**](kotlin.Any.md)

### Authorization


Configure personalKey:
    ApiClient.accessToken = ""
Configure atlas:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a id="teamsBrandingUpdate"></a>
# **teamsBrandingUpdate**
> kotlin.Any teamsBrandingUpdate(teamId, teamsBrandingUpdateRequest, idempotencyKey)

Set the logo and colours. Colours replace the whole set; anything but #rgb or #rrggbb is dropped.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = TeamsApi()
val teamId : kotlin.String = teamId_example // kotlin.String | 
val teamsBrandingUpdateRequest : TeamsBrandingUpdateRequest =  // TeamsBrandingUpdateRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.teamsBrandingUpdate(teamId, teamsBrandingUpdateRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling TeamsApi#teamsBrandingUpdate")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling TeamsApi#teamsBrandingUpdate")
    e.printStackTrace()
}
```

### Parameters
| **teamId** | **kotlin.String**|  | |
| **teamsBrandingUpdateRequest** | [**TeamsBrandingUpdateRequest**](TeamsBrandingUpdateRequest.md)|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **idempotencyKey** | **kotlin.String**| A unique key per action (a UUID). A retry with the same key returns the first response (header &#x60;idempotent-replayed: true&#x60;) instead of running again; with a different request, a 409. Kept 24 hours. | [optional] |

### Return type

[**kotlin.Any**](kotlin.Any.md)

### Authorization


Configure personalKey:
    ApiClient.accessToken = ""
Configure atlas:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a id="teamsCreate"></a>
# **teamsCreate**
> kotlin.Any teamsCreate(teamsCreateRequest, idempotencyKey)

Create a team, owned by the creator (Business).

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = TeamsApi()
val teamsCreateRequest : TeamsCreateRequest =  // TeamsCreateRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.teamsCreate(teamsCreateRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling TeamsApi#teamsCreate")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling TeamsApi#teamsCreate")
    e.printStackTrace()
}
```

### Parameters
| **teamsCreateRequest** | [**TeamsCreateRequest**](TeamsCreateRequest.md)|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **idempotencyKey** | **kotlin.String**| A unique key per action (a UUID). A retry with the same key returns the first response (header &#x60;idempotent-replayed: true&#x60;) instead of running again; with a different request, a 409. Kept 24 hours. | [optional] |

### Return type

[**kotlin.Any**](kotlin.Any.md)

### Authorization


Configure personalKey:
    ApiClient.accessToken = ""
Configure atlas:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a id="teamsDelete"></a>
# **teamsDelete**
> kotlin.Any teamsDelete(teamId, idempotencyKey)

Delete a team. Its profiles survive, detached from it.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = TeamsApi()
val teamId : kotlin.String = teamId_example // kotlin.String | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.teamsDelete(teamId, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling TeamsApi#teamsDelete")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling TeamsApi#teamsDelete")
    e.printStackTrace()
}
```

### Parameters
| **teamId** | **kotlin.String**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **idempotencyKey** | **kotlin.String**| A unique key per action (a UUID). A retry with the same key returns the first response (header &#x60;idempotent-replayed: true&#x60;) instead of running again; with a different request, a 409. Kept 24 hours. | [optional] |

### Return type

[**kotlin.Any**](kotlin.Any.md)

### Authorization


Configure personalKey:
    ApiClient.accessToken = ""
Configure atlas:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a id="teamsGet"></a>
# **teamsGet**
> kotlin.Any teamsGet(teamId)

A team’s members and pending invites.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = TeamsApi()
val teamId : kotlin.String = teamId_example // kotlin.String | 
try {
    val result : kotlin.Any = apiInstance.teamsGet(teamId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling TeamsApi#teamsGet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling TeamsApi#teamsGet")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **teamId** | **kotlin.String**|  | |

### Return type

[**kotlin.Any**](kotlin.Any.md)

### Authorization


Configure personalKey:
    ApiClient.accessToken = ""
Configure atlas:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a id="teamsInvitesCreate"></a>
# **teamsInvitesCreate**
> kotlin.Any teamsInvitesCreate(teamId, teamsInvitesCreateRequest, idempotencyKey)

Invite someone to a team.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = TeamsApi()
val teamId : kotlin.String = teamId_example // kotlin.String | 
val teamsInvitesCreateRequest : TeamsInvitesCreateRequest =  // TeamsInvitesCreateRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.teamsInvitesCreate(teamId, teamsInvitesCreateRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling TeamsApi#teamsInvitesCreate")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling TeamsApi#teamsInvitesCreate")
    e.printStackTrace()
}
```

### Parameters
| **teamId** | **kotlin.String**|  | |
| **teamsInvitesCreateRequest** | [**TeamsInvitesCreateRequest**](TeamsInvitesCreateRequest.md)|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **idempotencyKey** | **kotlin.String**| A unique key per action (a UUID). A retry with the same key returns the first response (header &#x60;idempotent-replayed: true&#x60;) instead of running again; with a different request, a 409. Kept 24 hours. | [optional] |

### Return type

[**kotlin.Any**](kotlin.Any.md)

### Authorization


Configure personalKey:
    ApiClient.accessToken = ""
Configure atlas:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a id="teamsInvitesDelete"></a>
# **teamsInvitesDelete**
> kotlin.Any teamsInvitesDelete(teamId, inviteId, idempotencyKey)

Withdraw a pending invite.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = TeamsApi()
val teamId : kotlin.String = teamId_example // kotlin.String | 
val inviteId : kotlin.String = inviteId_example // kotlin.String | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.teamsInvitesDelete(teamId, inviteId, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling TeamsApi#teamsInvitesDelete")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling TeamsApi#teamsInvitesDelete")
    e.printStackTrace()
}
```

### Parameters
| **teamId** | **kotlin.String**|  | |
| **inviteId** | **kotlin.String**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **idempotencyKey** | **kotlin.String**| A unique key per action (a UUID). A retry with the same key returns the first response (header &#x60;idempotent-replayed: true&#x60;) instead of running again; with a different request, a 409. Kept 24 hours. | [optional] |

### Return type

[**kotlin.Any**](kotlin.Any.md)

### Authorization


Configure personalKey:
    ApiClient.accessToken = ""
Configure atlas:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a id="teamsList"></a>
# **teamsList**
> PagesList200Response teamsList()

Teams the creator belongs to, and their role in each.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = TeamsApi()
try {
    val result : PagesList200Response = apiInstance.teamsList()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling TeamsApi#teamsList")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling TeamsApi#teamsList")
    e.printStackTrace()
}
```

### Parameters
This endpoint does not need any parameter.

### Return type

[**PagesList200Response**](PagesList200Response.md)

### Authorization


Configure personalKey:
    ApiClient.accessToken = ""
Configure atlas:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a id="teamsMembersDelete"></a>
# **teamsMembersDelete**
> kotlin.Any teamsMembersDelete(teamId, memberUserId, idempotencyKey)

Remove a member from a team.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = TeamsApi()
val teamId : kotlin.String = teamId_example // kotlin.String | 
val memberUserId : kotlin.String = memberUserId_example // kotlin.String | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.teamsMembersDelete(teamId, memberUserId, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling TeamsApi#teamsMembersDelete")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling TeamsApi#teamsMembersDelete")
    e.printStackTrace()
}
```

### Parameters
| **teamId** | **kotlin.String**|  | |
| **memberUserId** | **kotlin.String**|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **idempotencyKey** | **kotlin.String**| A unique key per action (a UUID). A retry with the same key returns the first response (header &#x60;idempotent-replayed: true&#x60;) instead of running again; with a different request, a 409. Kept 24 hours. | [optional] |

### Return type

[**kotlin.Any**](kotlin.Any.md)

### Authorization


Configure personalKey:
    ApiClient.accessToken = ""
Configure atlas:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a id="teamsMembersUpdate"></a>
# **teamsMembersUpdate**
> kotlin.Any teamsMembersUpdate(teamId, memberUserId, teamsMembersUpdateRequest, idempotencyKey)

Change a member’s role.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = TeamsApi()
val teamId : kotlin.String = teamId_example // kotlin.String | 
val memberUserId : kotlin.String = memberUserId_example // kotlin.String | 
val teamsMembersUpdateRequest : TeamsMembersUpdateRequest =  // TeamsMembersUpdateRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.teamsMembersUpdate(teamId, memberUserId, teamsMembersUpdateRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling TeamsApi#teamsMembersUpdate")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling TeamsApi#teamsMembersUpdate")
    e.printStackTrace()
}
```

### Parameters
| **teamId** | **kotlin.String**|  | |
| **memberUserId** | **kotlin.String**|  | |
| **teamsMembersUpdateRequest** | [**TeamsMembersUpdateRequest**](TeamsMembersUpdateRequest.md)|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **idempotencyKey** | **kotlin.String**| A unique key per action (a UUID). A retry with the same key returns the first response (header &#x60;idempotent-replayed: true&#x60;) instead of running again; with a different request, a 409. Kept 24 hours. | [optional] |

### Return type

[**kotlin.Any**](kotlin.Any.md)

### Authorization


Configure personalKey:
    ApiClient.accessToken = ""
Configure atlas:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a id="teamsProfilesCreate"></a>
# **teamsProfilesCreate**
> kotlin.Any teamsProfilesCreate(teamId, teamsProfilesCreateRequest, idempotencyKey)

Add a profile to a team, under a new username, as a draft page.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = TeamsApi()
val teamId : kotlin.String = teamId_example // kotlin.String | 
val teamsProfilesCreateRequest : TeamsProfilesCreateRequest =  // TeamsProfilesCreateRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.teamsProfilesCreate(teamId, teamsProfilesCreateRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling TeamsApi#teamsProfilesCreate")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling TeamsApi#teamsProfilesCreate")
    e.printStackTrace()
}
```

### Parameters
| **teamId** | **kotlin.String**|  | |
| **teamsProfilesCreateRequest** | [**TeamsProfilesCreateRequest**](TeamsProfilesCreateRequest.md)|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **idempotencyKey** | **kotlin.String**| A unique key per action (a UUID). A retry with the same key returns the first response (header &#x60;idempotent-replayed: true&#x60;) instead of running again; with a different request, a 409. Kept 24 hours. | [optional] |

### Return type

[**kotlin.Any**](kotlin.Any.md)

### Authorization


Configure personalKey:
    ApiClient.accessToken = ""
Configure atlas:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a id="teamsProfilesList"></a>
# **teamsProfilesList**
> PagesList200Response teamsProfilesList(teamId)

The extra profiles a team publishes.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = TeamsApi()
val teamId : kotlin.String = teamId_example // kotlin.String | 
try {
    val result : PagesList200Response = apiInstance.teamsProfilesList(teamId)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling TeamsApi#teamsProfilesList")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling TeamsApi#teamsProfilesList")
    e.printStackTrace()
}
```

### Parameters
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **teamId** | **kotlin.String**|  | |

### Return type

[**PagesList200Response**](PagesList200Response.md)

### Authorization


Configure personalKey:
    ApiClient.accessToken = ""
Configure atlas:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a id="teamsUpdate"></a>
# **teamsUpdate**
> kotlin.Any teamsUpdate(teamId, teamsCreateRequest, idempotencyKey)

Rename a team.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = TeamsApi()
val teamId : kotlin.String = teamId_example // kotlin.String | 
val teamsCreateRequest : TeamsCreateRequest =  // TeamsCreateRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.teamsUpdate(teamId, teamsCreateRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling TeamsApi#teamsUpdate")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling TeamsApi#teamsUpdate")
    e.printStackTrace()
}
```

### Parameters
| **teamId** | **kotlin.String**|  | |
| **teamsCreateRequest** | [**TeamsCreateRequest**](TeamsCreateRequest.md)|  | |
| Name | Type | Description  | Notes |
| ------------- | ------------- | ------------- | ------------- |
| **idempotencyKey** | **kotlin.String**| A unique key per action (a UUID). A retry with the same key returns the first response (header &#x60;idempotent-replayed: true&#x60;) instead of running again; with a different request, a 409. Kept 24 hours. | [optional] |

### Return type

[**kotlin.Any**](kotlin.Any.md)

### Authorization


Configure personalKey:
    ApiClient.accessToken = ""
Configure atlas:
    ApiClient.accessToken = ""

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

