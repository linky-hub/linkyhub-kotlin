# MailApi

All URIs are relative to *https://linkyhub.net/api/v3*

| Method | HTTP request | Description |
| ------------- | ------------- | ------------- |
| [**mailConnect**](MailApi.md#mailConnect) | **POST** /mail/connections | Connect the creator’s own email or SMS provider (paid plans). Credentials go to the provider gateway and are never stored by Linky Hub. |
| [**mailDisconnect**](MailApi.md#mailDisconnect) | **DELETE** /mail/connections/{channel} | Disconnect the email or SMS provider. |
| [**mailDomainDelete**](MailApi.md#mailDomainDelete) | **DELETE** /mail/sending-domain | Stop sending from your own domain. |
| [**mailDomainSet**](MailApi.md#mailDomainSet) | **PUT** /mail/sending-domain | Send from your own address. Returns the DNS records to add; then call mail.domain.verify. |
| [**mailDomainVerify**](MailApi.md#mailDomainVerify) | **POST** /mail/sending-domain/verify | Check the sending domain’s DNS records now. |
| [**mailGet**](MailApi.md#mailGet) | **GET** /mail | The connected email and SMS providers, their health, the sending domain and its DNS records, and the postal address. |
| [**mailPostalAddressSet**](MailApi.md#mailPostalAddressSet) | **PUT** /mail/postal-address | The postal address printed in every email footer, as anti-spam law requires. |
| [**mailProviders**](MailApi.md#mailProviders) | **GET** /mail/providers | Provider kinds that can be connected, per channel, with the credential fields each needs. |
| [**mailResume**](MailApi.md#mailResume) | **POST** /mail/resume | Resume sending after a pause for bounce or complaint rates, once the cause is fixed. |


<a id="mailConnect"></a>
# **mailConnect**
> kotlin.Any mailConnect(mailConnectRequest, idempotencyKey)

Connect the creator’s own email or SMS provider (paid plans). Credentials go to the provider gateway and are never stored by Linky Hub.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = MailApi()
val mailConnectRequest : MailConnectRequest =  // MailConnectRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.mailConnect(mailConnectRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling MailApi#mailConnect")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling MailApi#mailConnect")
    e.printStackTrace()
}
```

### Parameters
| **mailConnectRequest** | [**MailConnectRequest**](MailConnectRequest.md)|  | |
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

<a id="mailDisconnect"></a>
# **mailDisconnect**
> kotlin.Any mailDisconnect(channel, idempotencyKey)

Disconnect the email or SMS provider.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = MailApi()
val channel : kotlin.String = channel_example // kotlin.String | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.mailDisconnect(channel, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling MailApi#mailDisconnect")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling MailApi#mailDisconnect")
    e.printStackTrace()
}
```

### Parameters
| **channel** | **kotlin.String**|  | [enum: email, sms] |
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

<a id="mailDomainDelete"></a>
# **mailDomainDelete**
> kotlin.Any mailDomainDelete(idempotencyKey)

Stop sending from your own domain.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = MailApi()
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.mailDomainDelete(idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling MailApi#mailDomainDelete")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling MailApi#mailDomainDelete")
    e.printStackTrace()
}
```

### Parameters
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

<a id="mailDomainSet"></a>
# **mailDomainSet**
> kotlin.Any mailDomainSet(mailDomainSetRequest, idempotencyKey)

Send from your own address. Returns the DNS records to add; then call mail.domain.verify.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = MailApi()
val mailDomainSetRequest : MailDomainSetRequest =  // MailDomainSetRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.mailDomainSet(mailDomainSetRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling MailApi#mailDomainSet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling MailApi#mailDomainSet")
    e.printStackTrace()
}
```

### Parameters
| **mailDomainSetRequest** | [**MailDomainSetRequest**](MailDomainSetRequest.md)|  | |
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

<a id="mailDomainVerify"></a>
# **mailDomainVerify**
> kotlin.Any mailDomainVerify(idempotencyKey)

Check the sending domain’s DNS records now.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = MailApi()
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.mailDomainVerify(idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling MailApi#mailDomainVerify")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling MailApi#mailDomainVerify")
    e.printStackTrace()
}
```

### Parameters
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

<a id="mailGet"></a>
# **mailGet**
> kotlin.Any mailGet()

The connected email and SMS providers, their health, the sending domain and its DNS records, and the postal address.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = MailApi()
try {
    val result : kotlin.Any = apiInstance.mailGet()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling MailApi#mailGet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling MailApi#mailGet")
    e.printStackTrace()
}
```

### Parameters
This endpoint does not need any parameter.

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

<a id="mailPostalAddressSet"></a>
# **mailPostalAddressSet**
> kotlin.Any mailPostalAddressSet(mailPostalAddressSetRequest, idempotencyKey)

The postal address printed in every email footer, as anti-spam law requires.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = MailApi()
val mailPostalAddressSetRequest : MailPostalAddressSetRequest =  // MailPostalAddressSetRequest | 
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.mailPostalAddressSet(mailPostalAddressSetRequest, idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling MailApi#mailPostalAddressSet")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling MailApi#mailPostalAddressSet")
    e.printStackTrace()
}
```

### Parameters
| **mailPostalAddressSetRequest** | [**MailPostalAddressSetRequest**](MailPostalAddressSetRequest.md)|  | |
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

<a id="mailProviders"></a>
# **mailProviders**
> kotlin.Any mailProviders()

Provider kinds that can be connected, per channel, with the credential fields each needs.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = MailApi()
try {
    val result : kotlin.Any = apiInstance.mailProviders()
    println(result)
} catch (e: ClientException) {
    println("4xx response calling MailApi#mailProviders")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling MailApi#mailProviders")
    e.printStackTrace()
}
```

### Parameters
This endpoint does not need any parameter.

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

<a id="mailResume"></a>
# **mailResume**
> kotlin.Any mailResume(idempotencyKey)

Resume sending after a pause for bounce or complaint rates, once the cause is fixed.

### Example
```kotlin
// Import classes:
//import net.linkyhub.kotlin.infrastructure.*
//import net.linkyhub.kotlin.models.*

val apiInstance = MailApi()
val idempotencyKey : kotlin.String = idempotencyKey_example // kotlin.String | A unique key per action (a UUID). A retry with the same key returns the first response (header `idempotent-replayed: true`) instead of running again; with a different request, a 409. Kept 24 hours.
try {
    val result : kotlin.Any = apiInstance.mailResume(idempotencyKey)
    println(result)
} catch (e: ClientException) {
    println("4xx response calling MailApi#mailResume")
    e.printStackTrace()
} catch (e: ServerException) {
    println("5xx response calling MailApi#mailResume")
    e.printStackTrace()
}
```

### Parameters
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

