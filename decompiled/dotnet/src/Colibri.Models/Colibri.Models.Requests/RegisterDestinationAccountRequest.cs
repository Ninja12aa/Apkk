namespace Colibri.Models.Requests;

public class RegisterDestinationAccountRequest
{
	public string DestinationAccountNumber { get; set; }

	public string Alias { get; set; }

	public string UserID { get; set; }
}
