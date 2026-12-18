using System.CodeDom.Compiler;
using System.Collections.Generic;
using System.Collections.ObjectModel;
using System.ComponentModel.DataAnnotations;
using Newtonsoft.Json;

namespace Colibri.ClientRest;

[GeneratedCode("NJsonSchema", "13.18.2.0 (NJsonSchema v10.8.0.0 (Newtonsoft.Json v13.0.0.0))")]
public class GetCanReceivePushNotificationRequest
{
	[JsonProperty("filterType", Required = Required.Always)]
	public NotificationFilterType FilterType { get; set; }

	[JsonProperty("data", Required = Required.Always)]
	[Required]
	public ICollection<string> Data { get; set; } = new Collection<string>();
}
