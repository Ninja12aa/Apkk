namespace Colibri.Models.Requests;

public class GetAccountsRequest
{
	public string UserId { get; set; }

	public required string UserName { get; set; }
}
