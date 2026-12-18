using System.CodeDom.Compiler;
using System.Collections.Generic;
using Newtonsoft.Json;

namespace Colibri.ClientRest;

[GeneratedCode("NJsonSchema", "13.18.2.0 (NJsonSchema v10.8.0.0 (Newtonsoft.Json v13.0.0.0))")]
public class UpdateAppSettingsRequestV2
{
	[JsonProperty("appId", Required = Required.DisallowNull, NullValueHandling = NullValueHandling.Ignore)]
	public int AppId { get; set; }

	[JsonProperty("settingsApp", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public ICollection<KeyValueList> SettingsApp { get; set; }
}
