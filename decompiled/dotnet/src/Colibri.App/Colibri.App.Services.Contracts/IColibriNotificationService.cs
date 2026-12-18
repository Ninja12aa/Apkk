using Broxel.Firebase.Models.DTOs;

namespace Colibri.App.Services.Contracts;

public interface IColibriNotificationService
{
	void OnSignalRMessageReceived(object sender, string e);

	void OnFcmMessageReceived(object sender, NotificationPayload payload);
}
