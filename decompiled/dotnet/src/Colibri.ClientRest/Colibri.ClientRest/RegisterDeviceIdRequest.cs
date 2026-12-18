using System.CodeDom.Compiler;
using System.ComponentModel.DataAnnotations;
using Newtonsoft.Json;

namespace Colibri.ClientRest;

[GeneratedCode("NJsonSchema", "13.18.2.0 (NJsonSchema v10.8.0.0 (Newtonsoft.Json v13.0.0.0))")]
public class RegisterDeviceIdRequest
{
	[JsonProperty("userId", Required = Required.Always)]
	[Required]
	[RegularExpression("^[a-zA-Z0-9\\-]+$")]
	public string UserId { get; set; }

	[JsonProperty("token", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	[RegularExpression("^[a-zA-Z0-9\\-\\:_.]+$")]
	public string Token { get; set; }

	[JsonProperty("platformId", Required = Required.Always)]
	public Platform PlatformId { get; set; }

	[JsonProperty("statusDeviceId", Required = Required.Always)]
	public StatusDevice StatusDeviceId { get; set; }
}
