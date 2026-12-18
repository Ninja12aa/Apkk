namespace Colibri.Models.Requests;

public class GetAccountStatementRequest
{
	public string? AccountNumber { get; set; }

	public string? Month { get; set; }

	public string? Year { get; set; }
}
