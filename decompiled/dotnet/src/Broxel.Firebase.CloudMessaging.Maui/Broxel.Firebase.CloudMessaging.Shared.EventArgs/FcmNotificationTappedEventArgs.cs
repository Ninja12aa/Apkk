namespace Broxel.Firebase.CloudMessaging.Shared.EventArgs;

public sealed class FcmNotificationTappedEventArgs
{
	public FcmNotification Notification { get; }

	public FcmNotificationTappedEventArgs(FcmNotification notification)
	{
		Notification = notification;
	}
}
