using System.CodeDom.Compiler;
using Newtonsoft.Json;

namespace Colibri.ClientRest;

[GeneratedCode("NJsonSchema", "13.18.2.0 (NJsonSchema v10.8.0.0 (Newtonsoft.Json v13.0.0.0))")]
public class TransferRequest
{
	[JsonProperty("originAccountNumber", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string OriginAccountNumber { get; set; }

	[JsonProperty("destinationAccountNumber", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string DestinationAccountNumber { get; set; }

	[JsonProperty("amount", Required = Required.DisallowNull, NullValueHandling = NullValueHandling.Ignore)]
	public double Amount { get; set; }

	[JsonProperty("concept", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string Concept { get; set; }
}
