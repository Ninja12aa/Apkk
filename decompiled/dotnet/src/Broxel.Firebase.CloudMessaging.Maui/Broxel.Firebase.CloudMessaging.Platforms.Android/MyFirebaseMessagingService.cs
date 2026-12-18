using Android.App;
using Broxel.Firebase.CloudMessaging.Platforms.Android.Extensions;
using Broxel.Firebase.CloudMessaging.Shared;
using Firebase.Messaging;

namespace Broxel.Firebase.CloudMessaging.Platforms.Android;

[Service(Exported = true)]
[IntentFilter(new string[] { "com.google.firebase.MESSAGING_EVENT" })]
public class MyFirebaseMessagingService : FirebaseMessagingService
{
	public override void OnMessageReceived(RemoteMessage message)
	{
		base.OnMessageReceived(message);
		CrossFirebaseCloudMessaging.Current.OnNotificationReceived(message.ToFcmNotification());
	}

	public override async void OnNewToken(string token)
	{
		await CrossFirebaseCloudMessaging.Current.OnTokenRefreshAsync();
	}
}
