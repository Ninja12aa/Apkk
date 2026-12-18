namespace Colibri.Models.Requests;

public class TransferRequest
{
	public string OriginAccountNumber { get; set; }

	public string DestinationAccountNumber { get; set; }

	public decimal Amount { get; set; }

	public string Concept { get; set; }
}
