using System.CodeDom.Compiler;
using Newtonsoft.Json;

namespace Colibri.ClientRest;

[GeneratedCode("NJsonSchema", "13.18.2.0 (NJsonSchema v10.8.0.0 (Newtonsoft.Json v13.0.0.0))")]
public class ColibriError
{
	[JsonProperty("message", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string Message { get; set; }

	[JsonProperty("code", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string Code { get; set; }
}
