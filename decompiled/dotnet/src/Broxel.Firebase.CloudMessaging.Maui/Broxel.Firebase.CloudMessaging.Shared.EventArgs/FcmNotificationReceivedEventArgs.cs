using System;

namespace Broxel.Firebase.CloudMessaging.Shared.EventArgs;

public sealed class FcmNotificationReceivedEventArgs : System.EventArgs
{
	public FcmNotification Notification { get; }

	public FcmNotificationReceivedEventArgs(FcmNotification notification)
	{
		Notification = notification;
	}
}
