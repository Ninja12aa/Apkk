using Newtonsoft.Json;

namespace Colibri.App.Models.Card;

public class ComponentDataCard
{
	[JsonProperty("success")]
	public bool Success { get; set; }

	[JsonProperty("message")]
	public string Message { get; set; }

	[JsonProperty("product")]
	public string Product { get; set; }

	[JsonProperty("codeclient")]
	public string CustomerKey { get; set; }

	[JsonProperty("affinitycode")]
	public string AffinityGroup { get; set; }

	[JsonProperty("account")]
	public string AccountNumber { get; set; }

	[JsonProperty("tokencard")]
	public string TokenizedCard { get; set; }

	[JsonProperty("registerStatus")]
	public string RegisterStatus { get; set; }
}
