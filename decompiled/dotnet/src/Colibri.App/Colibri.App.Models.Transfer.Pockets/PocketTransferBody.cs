using Newtonsoft.Json;

namespace Colibri.App.Models.Transfer.Pockets;

public class PocketTransferBody
{
	[JsonProperty("from")]
	public PocketTransferIdentifier From { get; set; }

	[JsonProperty("to")]
	public PocketTransferIdentifier To { get; set; }
}
