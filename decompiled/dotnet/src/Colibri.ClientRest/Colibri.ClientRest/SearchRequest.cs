using System.CodeDom.Compiler;
using Newtonsoft.Json;

namespace Colibri.ClientRest;

[GeneratedCode("NJsonSchema", "13.18.2.0 (NJsonSchema v10.8.0.0 (Newtonsoft.Json v13.0.0.0))")]
public class SearchRequest
{
	[JsonProperty("email", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string Email { get; set; }

	[JsonProperty("phoneNumber", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string PhoneNumber { get; set; }

	[JsonProperty("fullName", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string FullName { get; set; }

	[JsonProperty("accountNumber", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string AccountNumber { get; set; }

	[JsonProperty("tokenCard", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string TokenCard { get; set; }

	[JsonProperty("maskedCard", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string MaskedCard { get; set; }

	[JsonProperty("wildCard", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string WildCard { get; set; }

	[JsonProperty("customerSourceKey", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string CustomerSourceKey { get; set; }
}
