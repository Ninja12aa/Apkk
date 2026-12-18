namespace Colibri.Models.Requests;

public class GetAccountRequest
{
	public string UserId { get; set; }

	public required string UserName { get; set; }
}
