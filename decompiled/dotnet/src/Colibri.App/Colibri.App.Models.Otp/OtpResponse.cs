namespace Colibri.App.Models.Otp;

public class OtpResponse
{
	public int Status { get; set; }

	public string Message { get; set; }

	public string Description { get; set; }

	public object Data { get; set; }

	public bool Error { get; set; }

	public string CodeError { get; set; }
}
