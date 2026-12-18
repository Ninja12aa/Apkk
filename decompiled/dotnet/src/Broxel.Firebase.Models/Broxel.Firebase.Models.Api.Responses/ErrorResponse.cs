using System.Net;
using System.Text.Json.Serialization;

namespace Broxel.Firebase.Models.Api.Responses;

public class ErrorResponse
{
	[JsonPropertyName("detail")]
	public string Detail { get; set; } = string.Empty;

	[JsonPropertyName("title")]
	public string Title { get; set; } = string.Empty;

	[JsonPropertyName("status")]
	public HttpStatusCode Status { get; set; }

	[JsonPropertyName("extensions")]
	public Extensions? Extensions { get; set; }

	[JsonPropertyName("type")]
	public string? Type { get; set; }
}
