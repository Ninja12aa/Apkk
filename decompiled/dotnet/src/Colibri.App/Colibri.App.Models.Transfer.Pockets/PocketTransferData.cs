using Newtonsoft.Json;

namespace Colibri.App.Models.Transfer.Pockets;

public class PocketTransferData
{
	[JsonProperty("folio")]
	public string Folio { get; set; }

	[JsonProperty("idMovement")]
	public long IdMovement { get; set; }
}
