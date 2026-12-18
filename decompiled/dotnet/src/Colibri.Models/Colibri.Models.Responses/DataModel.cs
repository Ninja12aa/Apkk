using System.Text.Json.Serialization;

namespace Colibri.Models.Responses;

public class DataModel
{
	[JsonPropertyName("id")]
	public string Id { get; set; }

	[JsonPropertyName("folio")]
	public string Folio { get; set; }

	[JsonPropertyName("status")]
	public int Status { get; set; }
}
