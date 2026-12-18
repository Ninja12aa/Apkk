using System;
using System.Text.Json.Serialization;

namespace Colibri.Models.Responses;

public class FolioDispersionServiceResponse
{
	[JsonPropertyName("success")]
	public bool Success { get; set; }

	[JsonPropertyName("code")]
	public int Code { get; set; }

	[JsonPropertyName("userMessage")]
	public string UserMessage { get; set; }

	[JsonPropertyName("internalMessage")]
	public string InternalMessage { get; set; }

	[JsonPropertyName("errorList")]
	public Errorlist[] ErrorList { get; set; }

	[JsonPropertyName("responseDate")]
	public DateTime ResponseDate { get; set; }

	[JsonPropertyName("data")]
	public DataModel Data { get; set; }
}
