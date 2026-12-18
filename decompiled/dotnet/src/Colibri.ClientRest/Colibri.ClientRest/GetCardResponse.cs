using System.CodeDom.Compiler;
using Newtonsoft.Json;

namespace Colibri.ClientRest;

[GeneratedCode("NJsonSchema", "13.18.2.0 (NJsonSchema v10.8.0.0 (Newtonsoft.Json v13.0.0.0))")]
public class GetCardResponse
{
	[JsonProperty("accountNumber", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string AccountNumber { get; set; }

	[JsonProperty("productCode", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string ProductCode { get; set; }

	[JsonProperty("card", Required = Required.DisallowNull, NullValueHandling = NullValueHandling.Ignore)]
	public Card Card { get; set; }
}
