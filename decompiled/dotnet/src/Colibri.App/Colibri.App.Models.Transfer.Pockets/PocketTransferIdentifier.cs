using Newtonsoft.Json;

namespace Colibri.App.Models.Transfer.Pockets;

public class PocketTransferIdentifier
{
	[JsonProperty("identifier")]
	public string Identifier { get; set; }
}
