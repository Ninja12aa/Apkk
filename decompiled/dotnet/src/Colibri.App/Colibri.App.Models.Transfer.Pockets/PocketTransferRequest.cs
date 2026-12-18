using Newtonsoft.Json;

namespace Colibri.App.Models.Transfer.Pockets;

public class PocketTransferRequest
{
	[JsonProperty("mainAccount")]
	public string MainAccount { get; set; }

	[JsonProperty("transfer")]
	public PocketTransferBody Transfer { get; set; }

	[JsonProperty("amount")]
	public decimal Amount { get; set; }

	[JsonProperty("concept")]
	public string Concept { get; set; }

	[JsonProperty("userId")]
	public string UserId { get; set; }
}
