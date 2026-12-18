namespace Colibri.Models.Responses.Messaging;

public class OtpResponse
{
	public int Status { get; set; }

	public string Message { get; set; } = string.Empty;

	public string Description { get; set; } = string.Empty;

	public object? Data { get; set; }

	public bool Error { get; set; }

	public string CodeError { get; set; } = string.Empty;
}
