using System.CodeDom.Compiler;
using Newtonsoft.Json;

namespace Colibri.ClientRest;

[GeneratedCode("NJsonSchema", "13.18.2.0 (NJsonSchema v10.8.0.0 (Newtonsoft.Json v13.0.0.0))")]
public class CardStatus
{
	[JsonProperty("cardStatusID", Required = Required.DisallowNull, NullValueHandling = NullValueHandling.Ignore)]
	public int CardStatusID { get; set; }

	[JsonProperty("description", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string Description { get; set; }

	[JsonProperty("cardStatusVisibilityID", Required = Required.DisallowNull, NullValueHandling = NullValueHandling.Ignore)]
	public int CardStatusVisibilityID { get; set; }

	[JsonProperty("canChangeCardStatusID", Required = Required.DisallowNull, NullValueHandling = NullValueHandling.Ignore)]
	public int CanChangeCardStatusID { get; set; }
}
