using System.CodeDom.Compiler;
using Newtonsoft.Json;

namespace Colibri.ClientRest;

[GeneratedCode("NJsonSchema", "13.18.2.0 (NJsonSchema v10.8.0.0 (Newtonsoft.Json v13.0.0.0))")]
public class DataUpdate
{
	[JsonProperty("userID", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string UserID { get; set; }

	[JsonProperty("accountID", Required = Required.DisallowNull, NullValueHandling = NullValueHandling.Ignore)]
	public long AccountID { get; set; }

	[JsonProperty("cardID", Required = Required.DisallowNull, NullValueHandling = NullValueHandling.Ignore)]
	public long CardID { get; set; }

	[JsonProperty("nominationName", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string NominationName { get; set; }
}
