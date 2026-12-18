using System.CodeDom.Compiler;
using Newtonsoft.Json;

namespace Colibri.ClientRest;

[GeneratedCode("NJsonSchema", "13.18.2.0 (NJsonSchema v10.8.0.0 (Newtonsoft.Json v13.0.0.0))")]
public class RegisterNotificationPushNotificationIdResponse
{
	[JsonProperty("register", Required = Required.DisallowNull, NullValueHandling = NullValueHandling.Ignore)]
	public bool Register { get; set; }

	[JsonProperty("message", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string Message { get; set; }

	[JsonProperty("pushNotificationId", Required = Required.DisallowNull, NullValueHandling = NullValueHandling.Ignore)]
	public int PushNotificationId { get; set; }
}
