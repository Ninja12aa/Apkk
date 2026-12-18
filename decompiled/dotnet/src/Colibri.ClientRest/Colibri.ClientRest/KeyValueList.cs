using System.CodeDom.Compiler;
using Newtonsoft.Json;

namespace Colibri.ClientRest;

[GeneratedCode("NJsonSchema", "13.18.2.0 (NJsonSchema v10.8.0.0 (Newtonsoft.Json v13.0.0.0))")]
public class KeyValueList
{
	[JsonProperty("key", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string Key { get; set; }

	[JsonProperty("value", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string Value { get; set; }
}
