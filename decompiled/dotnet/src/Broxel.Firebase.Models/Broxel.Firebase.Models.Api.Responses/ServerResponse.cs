using System.Text.Json.Serialization;

namespace Broxel.Firebase.Models.Api.Responses;

public class ServerResponse
{
	[JsonPropertyName("data")]
	public object? Data { get; set; }

	[JsonPropertyName("error")]
	public ErrorResponse? Error { get; set; }
}
