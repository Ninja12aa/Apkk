using System.CodeDom.Compiler;
using Newtonsoft.Json;

namespace Colibri.ClientRest;

[GeneratedCode("NJsonSchema", "13.18.2.0 (NJsonSchema v10.8.0.0 (Newtonsoft.Json v13.0.0.0))")]
public class RegisterDestinationAccountRequest
{
	[JsonProperty("destinationAccountNumber", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string DestinationAccountNumber { get; set; }

	[JsonProperty("alias", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string Alias { get; set; }

	[JsonProperty("userID", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string UserID { get; set; }
}
