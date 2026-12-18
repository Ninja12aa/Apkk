using Newtonsoft.Json;

namespace Colibri.App.Models.Transfer.Pockets;

public class PocketTransferOutcome
{
	[JsonProperty("code")]
	public string Code { get; set; }

	[JsonProperty("error")]
	public string[] Error { get; set; }
}
