using System.CodeDom.Compiler;
using System.Collections.Generic;
using Newtonsoft.Json;

namespace Colibri.ClientRest;

[GeneratedCode("NJsonSchema", "13.18.2.0 (NJsonSchema v10.8.0.0 (Newtonsoft.Json v13.0.0.0))")]
public class UpdateClientRequest
{
	[JsonProperty("keyClientDestination", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string KeyClientDestination { get; set; }

	[JsonProperty("accountNumbers", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public ICollection<AccountNumberRequest> AccountNumbers { get; set; }
}
