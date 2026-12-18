using System.CodeDom.Compiler;
using System.Collections.Generic;
using Newtonsoft.Json;

namespace Colibri.ClientRest;

[GeneratedCode("NJsonSchema", "13.18.2.0 (NJsonSchema v10.8.0.0 (Newtonsoft.Json v13.0.0.0))")]
public class UpdateFolioRenomination
{
	[JsonProperty("folio", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string Folio { get; set; }

	[JsonProperty("lista", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public ICollection<DataUpdate> Lista { get; set; }
}
