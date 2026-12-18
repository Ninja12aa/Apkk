using System.CodeDom.Compiler;
using System.ComponentModel.DataAnnotations;
using Newtonsoft.Json;

namespace Colibri.ClientRest;

[GeneratedCode("NJsonSchema", "13.18.2.0 (NJsonSchema v10.8.0.0 (Newtonsoft.Json v13.0.0.0))")]
public class GetSendPushNotificationToiOSRequest
{
	[JsonProperty("userId", Required = Required.Always)]
	[Required]
	public string UserId { get; set; }
}
