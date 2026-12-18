using Colibri.Models.Enums;

namespace Broxel.Core.Requests;

public class RegisterTokenDeviceRequest
{
	public required string UserId { get; set; }

	public string? Token { get; set; }

	public required Platform PlatformId { get; set; }

	public required StatusDevice StatusDeviceId { get; set; }
}
