using System.CodeDom.Compiler;
using System.Collections.Generic;
using Newtonsoft.Json;

namespace Colibri.ClientRest;

[GeneratedCode("NJsonSchema", "13.18.2.0 (NJsonSchema v10.8.0.0 (Newtonsoft.Json v13.0.0.0))")]
public class RegisterNotificationPushNotificationIdResponseColibriResponse
{
	[JsonProperty("data", Required = Required.DisallowNull, NullValueHandling = NullValueHandling.Ignore)]
	public RegisterNotificationPushNotificationIdResponse Data { get; set; }

	[JsonProperty("success", Required = Required.DisallowNull, NullValueHandling = NullValueHandling.Ignore)]
	public bool Success { get; set; }

	[JsonProperty("errors", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public ICollection<ColibriError> Errors { get; set; }
}
