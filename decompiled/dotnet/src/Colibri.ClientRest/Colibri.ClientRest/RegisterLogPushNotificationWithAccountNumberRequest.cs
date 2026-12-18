using System.CodeDom.Compiler;
using System.Collections.Generic;
using System.Collections.ObjectModel;
using System.ComponentModel.DataAnnotations;
using Newtonsoft.Json;

namespace Colibri.ClientRest;

[GeneratedCode("NJsonSchema", "13.18.2.0 (NJsonSchema v10.8.0.0 (Newtonsoft.Json v13.0.0.0))")]
public class RegisterLogPushNotificationWithAccountNumberRequest
{
	[JsonProperty("title", Required = Required.Always)]
	[Required]
	public string Title { get; set; }

	[JsonProperty("message", Required = Required.Always)]
	[Required]
	public string Message { get; set; }

	[JsonProperty("image", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string Image { get; set; }

	[JsonProperty("icon", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string Icon { get; set; }

	[JsonProperty("badge", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string Badge { get; set; }

	[JsonProperty("accountNumber", Required = Required.Always)]
	[Required]
	public ICollection<string> AccountNumber { get; set; } = new Collection<string>();
}
