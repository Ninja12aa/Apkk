using System.Collections.Generic;

namespace Colibri.Models.Responses;

public class GetAccountStatementDatesResponse
{
	public bool Success { get; set; }

	public string? UserMessage { get; set; }

	public List<string> ErrorList { get; set; } = new List<string>();

	public List<AccountStatementCutoff> AvailableCutoffs { get; set; } = new List<AccountStatementCutoff>();
}
