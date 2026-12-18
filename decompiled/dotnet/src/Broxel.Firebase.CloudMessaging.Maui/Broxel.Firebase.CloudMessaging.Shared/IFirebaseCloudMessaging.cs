using System;
using System.Threading.Tasks;
using Broxel.Firebase.CloudMessaging.Shared.EventArgs;

namespace Broxel.Firebase.CloudMessaging.Shared;

public interface IFirebaseCloudMessaging : IDisposable
{
	event EventHandler<FcmTokenChangedEventArgs> TokenChanged;

	event EventHandler<FcmNotificationReceivedEventArgs> NotificationReceived;

	event EventHandler<FcmNotificationTappedEventArgs> NotificationTapped;

	event EventHandler<FcmErrorEventArgs> Error;

	Task CheckIfValidAsync();

	Task OnTokenRefreshAsync();

	Task<string> GetTokenAsync();

	Task SubscribeToTopicAsync(string topic);

	Task UnsubscribeFromTopicAsync(string topic);

	void OnNotificationReceived(FcmNotification fcmNotification);
}
