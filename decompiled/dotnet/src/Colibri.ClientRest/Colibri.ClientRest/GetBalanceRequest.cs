using System.CodeDom.Compiler;
using Newtonsoft.Json;

namespace Colibri.ClientRest;

[GeneratedCode("NJsonSchema", "13.18.2.0 (NJsonSchema v10.8.0.0 (Newtonsoft.Json v13.0.0.0))")]
public class GetBalanceRequest
{
	[JsonProperty("accountNumber", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string AccountNumber { get; set; }

	[JsonProperty("processorID", Required = Required.DisallowNull, NullValueHandling = NullValueHandling.Ignore)]
	public int ProcessorID { get; set; }
}
