using System.Text.Json.Serialization;

namespace Colibri.Models.Responses;

public class Errorlist
{
	[JsonPropertyName("key")]
	public string Key { get; set; }

	[JsonPropertyName("message")]
	public string Message { get; set; }
}
