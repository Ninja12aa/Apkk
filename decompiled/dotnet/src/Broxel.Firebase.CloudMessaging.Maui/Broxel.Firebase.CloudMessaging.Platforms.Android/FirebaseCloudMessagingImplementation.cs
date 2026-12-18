using System;
using System.Threading.Tasks;
using Android.App;
using Android.Content;
using Android.Gms.Common;
using Android.Gms.Extensions;
using AndroidX.Core.App;
using Broxel.Firebase.CloudMessaging.Platforms.Android.Extensions;
using Broxel.Firebase.CloudMessaging.Shared;
using Broxel.Firebase.CloudMessaging.Shared.EventArgs;
using Broxel.Firebase.Core.Shared;
using Broxel.Firebase.Core.Shared.Exceptions;
using Firebase.Messaging;

namespace Broxel.Firebase.CloudMessaging.Platforms.Android;

public sealed class FirebaseCloudMessagingImplementation : DisposableBase, IFirebaseCloudMessaging, IDisposable
{
	private static Context _context;

	private FcmNotification? _missedTappedNotification;

	public static string IntentKeyFcmNotification { get; set; } = "intent_key_fcm_notification";

	public static string? ChannelId { get; set; }

	public static int SmallIconRef { private get; set; } = 0;

	public static Func<FcmNotification, NotificationCompat.Builder>? NotificationBuilderProvider { private get; set; }

	public static Action<FcmNotification>? ShowLocalNotificationAction { private get; set; }

	public event EventHandler<FcmTokenChangedEventArgs>? TokenChanged;

	public event EventHandler<FcmNotificationReceivedEventArgs>? NotificationReceived;

	public event EventHandler<FcmErrorEventArgs>? Error;

	private event EventHandler<FcmNotificationTappedEventArgs>? _notificationTapped;

	public event EventHandler<FcmNotificationTappedEventArgs> NotificationTapped
	{
		add
		{
			_notificationTapped += value;
			if (_missedTappedNotification != null)
			{
				_notificationTapped?.Invoke(this, new FcmNotificationTappedEventArgs(_missedTappedNotification));
				_missedTappedNotification = null;
			}
		}
		remove
		{
			_notificationTapped -= value;
		}
	}

	public FirebaseCloudMessagingImplementation()
	{
		_context = Application.Context;
	}

	public async Task CheckIfValidAsync()
	{
		int num = GoogleApiAvailability.Instance.IsGooglePlayServicesAvailable(_context);
		if (num == 0)
		{
			await OnTokenRefreshAsync();
		}
		else
		{
			Error?.Invoke(this, new FcmErrorEventArgs(GetErrorMessage(num)));
		}
	}

	private static string GetErrorMessage(int resultCode)
	{
		if (!GoogleApiAvailability.Instance.IsUserResolvableError(resultCode))
		{
			return "This device is not supported";
		}
		return GoogleApiAvailability.Instance.GetErrorString(resultCode);
	}

	public async Task OnTokenRefreshAsync()
	{
		EventHandler<FcmTokenChangedEventArgs> eventHandler = TokenChanged;
		if (eventHandler != null)
		{
			object obj = this;
			eventHandler(obj, new FcmTokenChangedEventArgs(await GetTokenAsync()));
		}
	}

	public void OnNotificationReceived(FcmNotification fcmNotification)
	{
		NotificationReceived?.Invoke(this, new FcmNotificationReceivedEventArgs(fcmNotification));
		TryHandleShowLocalNotificationIfNeeded(fcmNotification);
	}

	private static void TryHandleShowLocalNotificationIfNeeded(FcmNotification fcmNotification)
	{
		try
		{
			HandleShowLocalNotificationIfNeeded(fcmNotification);
		}
		catch (Exception ex)
		{
			Console.WriteLine("[Broxel.Firebase]: Couldn't show local push notification: " + ex.Message);
		}
	}

	private static void HandleShowLocalNotificationIfNeeded(FcmNotification fcmNotification)
	{
		if (!fcmNotification.IsSilentInForeground)
		{
			if (ShowLocalNotificationAction == null)
			{
				HandleShowLocalNotification(fcmNotification);
			}
			else
			{
				ShowLocalNotificationAction(fcmNotification);
			}
		}
	}

	private static void HandleShowLocalNotification(FcmNotification notification)
	{
		string packageName = _context.PackageName;
		if (!string.IsNullOrEmpty(packageName))
		{
			Intent intent = _context.PackageManager?.GetLaunchIntentForPackage(packageName);
			if (intent != null)
			{
				intent.PutExtra(IntentKeyFcmNotification, notification.ToBundle());
				intent.SetFlags(ActivityFlags.ClearTop | ActivityFlags.SingleTop);
				PendingIntent activity = PendingIntent.GetActivity(_context, 0, intent, PendingIntentFlags.Immutable | PendingIntentFlags.UpdateCurrent);
				NotificationCompat.Builder builder = NotificationBuilderProvider?.Invoke(notification) ?? CreateDefaultNotificationBuilder(notification);
				((NotificationManager)_context.GetSystemService("notification")).Notify(1337, builder.SetContentIntent(activity).Build());
			}
		}
	}

	private static NotificationCompat.Builder CreateDefaultNotificationBuilder(FcmNotification notification)
	{
		return new NotificationCompat.Builder(_context, ChannelId ?? string.Empty).SetSmallIcon(SmallIconRef).TrySetBigPictureStyle(notification).SetContentTitle(notification.Title)
			.SetContentText(notification.Body)
			.SetPriority(0)
			.SetAutoCancel(true);
	}

	public static void OnNewIntent(Intent intent)
	{
		if (intent.IsNotificationTappedIntent(IntentKeyFcmNotification))
		{
			((FirebaseCloudMessagingImplementation)CrossFirebaseCloudMessaging.Current).HandleNotificationFromIntent(intent);
		}
	}

	private void HandleNotificationFromIntent(Intent intent)
	{
		FcmNotification notificationFromExtras = intent.GetNotificationFromExtras(IntentKeyFcmNotification);
		if (_notificationTapped == null)
		{
			_missedTappedNotification = notificationFromExtras;
		}
		else
		{
			_notificationTapped(this, new FcmNotificationTappedEventArgs(notificationFromExtras));
		}
		intent.RemoveExtra(IntentKeyFcmNotification);
	}

	public async Task<string> GetTokenAsync()
	{
		string text = ((object)(await FirebaseMessaging.Instance.GetToken())).ToString();
		if (!string.IsNullOrEmpty(text))
		{
			return text;
		}
		throw new FirebaseException("Couldn't retrieve FCM token");
	}

	public Task SubscribeToTopicAsync(string topic)
	{
		return FirebaseMessaging.Instance.SubscribeToTopic(topic).AsAsync();
	}

	public Task UnsubscribeFromTopicAsync(string topic)
	{
		return FirebaseMessaging.Instance.UnsubscribeFromTopic(topic).AsAsync();
	}
}
