using Broxel.Core.Responses;

namespace Colibri.Models.Responses;

public class RegisterNotificationPushNotificationIdResponse : RegisterNotificationResponse
{
	public int PushNotificationId { get; set; }
}
