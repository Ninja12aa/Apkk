using System;
using System.CodeDom.Compiler;
using Newtonsoft.Json;

namespace Colibri.ClientRest;

[GeneratedCode("NJsonSchema", "13.18.2.0 (NJsonSchema v10.8.0.0 (Newtonsoft.Json v13.0.0.0))")]
public class GetLogPushNotificationForiOSResponse
{
	[JsonProperty("logPushNotificationId", Required = Required.DisallowNull, NullValueHandling = NullValueHandling.Ignore)]
	public long LogPushNotificationId { get; set; }

	[JsonProperty("entryDate", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public DateTimeOffset? EntryDate { get; set; }

	[JsonProperty("dispatchDate", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public DateTimeOffset? DispatchDate { get; set; }

	[JsonProperty("title", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string Title { get; set; }

	[JsonProperty("message", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string Message { get; set; }

	[JsonProperty("image", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string Image { get; set; }

	[JsonProperty("icon", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string Icon { get; set; }

	[JsonProperty("badge", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string Badge { get; set; }
}
