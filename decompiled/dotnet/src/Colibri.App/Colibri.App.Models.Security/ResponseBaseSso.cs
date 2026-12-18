namespace Colibri.App.Models.Security;

public class ResponseBaseSso
{
	public bool Success { get; set; }

	public string Description { get; set; }

	public string ErrorMessage { get; set; }

	public string BearerToken { get; set; }

	public string RefreshToken { get; set; }
}
