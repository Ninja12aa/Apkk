using System.CodeDom.Compiler;
using Newtonsoft.Json;

namespace Colibri.ClientRest;

[GeneratedCode("NJsonSchema", "13.18.2.0 (NJsonSchema v10.8.0.0 (Newtonsoft.Json v13.0.0.0))")]
public class GetAccountRequest
{
	[JsonProperty("userId", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string UserId { get; set; }

	[JsonProperty("userName", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string UserName { get; set; }
}
