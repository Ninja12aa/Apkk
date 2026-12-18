using System.CodeDom.Compiler;
using System.ComponentModel.DataAnnotations;
using Newtonsoft.Json;

namespace Colibri.ClientRest;

[GeneratedCode("NJsonSchema", "13.18.2.0 (NJsonSchema v10.8.0.0 (Newtonsoft.Json v13.0.0.0))")]
public class AddCardRequest
{
	[JsonProperty("tokenCard", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	[RegularExpression("^[0-9]{16}$")]
	public string TokenCard { get; set; }

	[JsonProperty("email", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string Email { get; set; }

	[JsonProperty("dueDate", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	[RegularExpression("^(0[1-9]|1[0-2])/(\\d{2})$")]
	public string DueDate { get; set; }
}
