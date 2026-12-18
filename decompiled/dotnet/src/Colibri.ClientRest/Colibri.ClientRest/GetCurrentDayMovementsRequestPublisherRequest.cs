using System.CodeDom.Compiler;
using Newtonsoft.Json;

namespace Colibri.ClientRest;

[GeneratedCode("NJsonSchema", "13.18.2.0 (NJsonSchema v10.8.0.0 (Newtonsoft.Json v13.0.0.0))")]
public class GetCurrentDayMovementsRequestPublisherRequest
{
	[JsonProperty("subscriptionId", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string SubscriptionId { get; set; }

	[JsonProperty("data", Required = Required.DisallowNull, NullValueHandling = NullValueHandling.Ignore)]
	public GetCurrentDayMovementsRequest Data { get; set; }

	[JsonProperty("apiKey", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string ApiKey { get; set; }
}
