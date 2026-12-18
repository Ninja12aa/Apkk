using System;
using Android.Content;
using Android.OS;
using Broxel.Firebase.CloudMessaging.Shared;
using Firebase.Messaging;

namespace Broxel.Firebase.CloudMessaging.Platforms.Android.Extensions;

public static class FcmNotificationExtensions
{
	private const string BundleKeyTitle = "title";

	private const string BundleKeyBody = "body";

	private const string BundleKeyImageUrl = "image_url";

	private const string BundleKeyData = "data";

	public static FcmNotification ToFcmNotification(this RemoteMessage message)
	{
		RemoteMessage.Notification notification = message.GetNotification();
		return new FcmNotification(notification?.Body, notification?.Title, notification?.ImageUrl?.ToString(), message.Data);
	}

	public static FcmNotification ToFCMNotification(this Bundle bundle)
	{
		return new FcmNotification(bundle.GetString("body"), bundle.GetString("title"), bundle.GetString("image_url"), bundle.GetBundle("data").ToDictionary());
	}

	public static Bundle ToBundle(this FcmNotification notification)
	{
		Bundle bundle = new Bundle();
		bundle.PutString("body", notification.Body);
		bundle.PutString("title", notification.Title);
		bundle.PutString("image_url", notification.ImageUrl);
		bundle.PutBundle("data", notification.Data?.ToBundle());
		return bundle;
	}

	public static FcmNotification GetNotificationFromExtras(this Intent intent, string extraName)
	{
		if (intent.HasExtra(extraName))
		{
			return (intent.GetBundleExtra(extraName) ?? throw new FcmException("Extra '" + extraName + "' was present but Bundle was null.")).ToFCMNotification();
		}
		if (intent.HasExtra("google.message_id"))
		{
			Bundle bundle = intent.Extras ?? throw new FcmException("Intent has 'google.message_id' but Extras is null.");
			return new FcmNotification(bundle.GetString("body"), bundle.GetString("title"), bundle.GetString("image_url"), bundle.ToDictionary());
		}
		throw new FcmException("Couldn't get notification from intent extras");
	}

	public static bool IsNotificationTappedIntent(this Intent intent, string extraName)
	{
		try
		{
			return intent?.GetNotificationFromExtras(extraName) != null;
		}
		catch (Exception)
		{
			return false;
		}
	}
}
