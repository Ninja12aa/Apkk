using System.Text.Json.Serialization;

namespace Colibri.Models.Models;

public class FolioDispersionService
{
	[JsonPropertyName("reference")]
	public string Reference { get; set; }

	[JsonPropertyName("referenceType")]
	public int ReferenceType { get; set; }

	[JsonPropertyName("amount")]
	public decimal Amount { get; set; }

	[JsonPropertyName("currency")]
	public int Currency { get; set; }

	[JsonPropertyName("idClientTransaction")]
	public string IdClientTransaction { get; set; }

	[JsonPropertyName("type")]
	public int Type { get; set; }

	[JsonPropertyName("scheduledDate")]
	public string? DispersionDate { get; set; }

	[JsonPropertyName("concept")]
	public string Concept { get; set; }

	[JsonPropertyName("notes")]
	public string Notes { get; set; }

	[JsonPropertyName("applicantEmail")]
	public string ApplicantEmail { get; set; }

	[JsonPropertyName("applicantName")]
	public string ApplicantName { get; set; }
}
