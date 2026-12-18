using System;
using Newtonsoft.Json;

namespace Colibri.App.Models.Transfer.Pockets;

public class PocketTransferTrace
{
	[JsonProperty("correlationId")]
	public string CorrelationId { get; set; }

	[JsonProperty("timestamp")]
	public DateTime Timestamp { get; set; }

	[JsonProperty("durationMs")]
	public int DurationMs { get; set; }
}
