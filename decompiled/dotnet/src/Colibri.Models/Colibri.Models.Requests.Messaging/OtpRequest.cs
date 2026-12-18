using Colibri.Models.Enums.Messaging;

namespace Colibri.Models.Requests.Messaging;

public class OtpRequest
{
	public ChannelType Type { get; set; }

	public string Recipient { get; set; } = string.Empty;

	public string Title { get; set; } = string.Empty;

	public string Body { get; set; } = string.Empty;

	public string CountryCode { get; set; } = "52";

	public string Code { get; set; } = string.Empty;

	public bool ReturnOtp { get; set; }
}
