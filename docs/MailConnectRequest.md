
# MailConnectRequest

## Properties
| Name | Type | Description | Notes |
| ------------ | ------------- | ------------- | ------------- |
| **channel** | [**inline**](#Channel) |  |  |
| **kind** | **kotlin.String** | A provider kind from GET /mail/providers. |  |
| **propertyValues** | **kotlin.collections.Map&lt;kotlin.String, kotlin.String&gt;** | The kind’s credentialFields; passed straight to the provider gateway and never stored. |  |


<a id="Channel"></a>
## Enum: channel
| Name | Value |
| ---- | ----- |
| channel | email, sms |



