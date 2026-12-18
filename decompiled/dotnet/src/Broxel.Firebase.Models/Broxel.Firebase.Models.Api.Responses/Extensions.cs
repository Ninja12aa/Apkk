using System.Collections.Generic;
using System.Text.Json.Serialization;

namespace Broxel.Firebase.Models.Api.Responses;

public class Extensions
{
	[JsonPropertyName("errors")]
	public Dictionary<string, string> Errors { get; set; } = new Dictionary<string, string>();
}
