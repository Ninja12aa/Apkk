using System.Collections.Generic;

namespace Colibri.Models.Responses;

public class GetAccountStatementResponse
{
	public bool Success { get; set; }

	public string? UserMessage { get; set; }

	public List<string> ErrorList { get; set; } = new List<string>();

	public string? Pdf { get; set; }
}
