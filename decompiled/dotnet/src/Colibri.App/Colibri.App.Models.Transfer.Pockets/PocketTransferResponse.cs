using Newtonsoft.Json;

namespace Colibri.App.Models.Transfer.Pockets;

public class PocketTransferResponse
{
	[JsonProperty("success")]
	public bool Success { get; set; }

	[JsonProperty("data")]
	public PocketTransferData Data { get; set; }

	[JsonProperty("outcome")]
	public PocketTransferOutcome Outcome { get; set; }

	[JsonProperty("trace")]
	public PocketTransferTrace Trace { get; set; }
}
