using System;
using System.CodeDom.Compiler;
using Newtonsoft.Json;

namespace Colibri.ClientRest;

[GeneratedCode("NJsonSchema", "13.18.2.0 (NJsonSchema v10.8.0.0 (Newtonsoft.Json v13.0.0.0))")]
public class GetLogPushNotificationResponse
{
	[JsonProperty("logPushNotificationId", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public long? LogPushNotificationId { get; set; }

	[JsonProperty("tokenDeviceId", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public long? TokenDeviceId { get; set; }

	[JsonProperty("pushNotificationId", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public int? PushNotificationId { get; set; }

	[JsonProperty("fullName", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string FullName { get; set; }

	[JsonProperty("platformName", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string PlatformName { get; set; }

	[JsonProperty("title", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string Title { get; set; }

	[JsonProperty("message", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string Message { get; set; }

	[JsonProperty("status", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string Status { get; set; }

	[JsonProperty("retry", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public int? Retry { get; set; }

	[JsonProperty("entryDate", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public DateTimeOffset? EntryDate { get; set; }

	[JsonProperty("dispatchDate", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public DateTimeOffset? DispatchDate { get; set; }
}
