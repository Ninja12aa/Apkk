using Newtonsoft.Json;

namespace Colibri.App.Models.ColibriClient;

public class ResponseBaseColibri
{
	[JsonProperty("subscriptionId")]
	public string SubscriptionId { get; set; }

	[JsonProperty("operation")]
	public int Operation { get; set; }

	[JsonProperty("json")]
	public string Json { get; set; }
}
