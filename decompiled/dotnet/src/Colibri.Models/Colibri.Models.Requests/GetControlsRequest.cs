namespace Colibri.Models.Requests;

public class GetControlsRequest
{
	public required string UserId { get; set; }

	public required string AccountNumber { get; set; }
}
