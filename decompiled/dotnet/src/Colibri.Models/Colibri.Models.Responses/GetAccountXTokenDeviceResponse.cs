using Colibri.Models.Enums;

namespace Colibri.Models.Responses;

public class GetAccountXTokenDeviceResponse
{
	public long? TokenDeviceId { get; set; }

	public string? UserId { get; set; }

	public Platform? PlatformId { get; set; }

	public StatusDevice? StatusDeviceId { get; set; }

	public string? FullName { get; set; }
}
