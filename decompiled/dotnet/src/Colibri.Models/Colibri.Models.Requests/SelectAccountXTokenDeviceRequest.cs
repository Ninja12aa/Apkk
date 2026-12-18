namespace Colibri.Models.Requests;

public class SelectAccountXTokenDeviceRequest
{
	public string? UserId { get; set; }

	public string? AccountNumber { get; set; }

	public string? Curp { get; set; }

	public string? Email { get; set; }

	public string? PhoneNumber { get; set; }
}
