namespace Colibri.Models.Requests;

public class ChangePINRequest
{
	public string CardToken { get; set; }

	public string ExpirationDate { get; set; }

	public string NewPIN { get; set; }
}
