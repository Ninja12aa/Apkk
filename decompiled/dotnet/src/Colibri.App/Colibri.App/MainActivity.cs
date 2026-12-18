using System;
using System.Threading.Tasks;
using Android.App;
using Android.Content;
using Android.Content.PM;
using Android.Content.Res;
using Android.Graphics;
using Android.OS;
using Android.Views;
using AndroidX.Core.App;
using Broxel.Firebase.CloudMessaging.Platforms.Android;
using Broxel.Firebase.CloudMessaging.Platforms.Android.Extensions;
using Broxel.Firebase.CloudMessaging.Shared;
using Colibri.App.AppServices.Managers;
using Colibri.App.Controls.DSystem.Contents;
using Java.Lang;
using Microsoft.Maui;
using Microsoft.Maui.ApplicationModel;
using Microsoft.Maui.Graphics;
using Microsoft.Maui.Storage;

namespace Colibri.App;

[Activity(Theme = "@style/Maui.SplashTheme", MainLauncher = true, ConfigurationChanges = (ConfigChanges.Density | ConfigChanges.FontScale | ConfigChanges.Orientation | ConfigChanges.ScreenLayout | ConfigChanges.ScreenSize | ConfigChanges.SmallestScreenSize | ConfigChanges.UiMode), ScreenOrientation = ScreenOrientation.Portrait, LaunchMode = LaunchMode.SingleTop)]
public class MainActivity : MauiAppCompatActivity
{
	internal const int WebViewFilePickerRequestCode = 4101;

	private const string ThemeKey = "theme";

	internal static bool IsInForeground { get; private set; }

	internal static event Action<Result, Intent?>? WebViewFilePickerResultReceived;

	public override void OnUserInteraction()
	{
		((Activity)(object)this).OnUserInteraction();
		SessionManager.Instance.ResetIdleTimer();
	}

	protected override void OnCreate(Bundle savedInstanceState)
	{
		base.OnCreate(savedInstanceState);
		RequestPostNotificationsPermissionAsync();
		if (((Activity)(object)this).Intent?.Extras != null)
		{
			FirebaseCloudMessagingImplementation.OnNewIntent(((Activity)(object)this).Intent);
		}
		CreateNotificationChannel();
		ConfigurePushNotificationDisplay();
	}

	private static void ConfigurePushNotificationDisplay()
	{
		Context context = Application.Context;
		string channelId = FirebaseCloudMessagingImplementation.ChannelId ?? (context.PackageName + ".general");
		string groupKey = context.PackageName + ".push";
		Func<FcmNotification, NotificationCompat.Builder> builderProvider = (FcmNotification notification) => new NotificationCompat.Builder(context, channelId).SetSmallIcon(2131230901).SetContentTitle(notification?.Title).SetContentText(notification?.Body)
			.SetPriority(1)
			.SetDefaults(-1)
			.SetAutoCancel(true)
			.SetGroup(groupKey);
		FirebaseCloudMessagingImplementation.NotificationBuilderProvider = builderProvider;
		FirebaseCloudMessagingImplementation.ShowLocalNotificationAction = (FcmNotification notification) =>
		{
			if (notification != null)
			{
				Intent intent = new Intent(context, typeof(MainActivity));
				intent.AddFlags(ActivityFlags.ClearTop | ActivityFlags.NewTask | ActivityFlags.SingleTop);
				Bundle bundle = notification.ToBundle();
				intent.PutExtra(FirebaseCloudMessagingImplementation.IntentKeyFcmNotification, bundle);
				int num = (int)(DateTimeOffset.UtcNow.ToUnixTimeMilliseconds() % int.MaxValue);
				PendingIntentFlags pendingIntentFlags = PendingIntentFlags.UpdateCurrent;
				if (OperatingSystem.IsAndroidVersionAtLeast(23))
				{
					pendingIntentFlags |= PendingIntentFlags.Immutable;
				}
				PendingIntent activity = PendingIntent.GetActivity(context, num, intent, pendingIntentFlags);
				NotificationCompat.Builder builder = builderProvider(notification);
				builder.SetContentIntent(activity);
				int num2 = num;
				NotificationManagerCompat.From(context).Notify(num2, builder.Build());
				string contentTitle = context.ApplicationInfo?.LoadLabel(context.PackageManager)?.ToString() ?? "App";
				NotificationCompat.Builder builder2 = new NotificationCompat.Builder(context, channelId).SetSmallIcon(2131230901).SetContentTitle(contentTitle).SetContentText("Tienes nuevas notificaciones")
					.SetStyle(new NotificationCompat.InboxStyle().SetSummaryText("Nuevas notificaciones"))
					.SetAutoCancel(true)
					.SetGroup(groupKey)
					.SetGroupSummary(true);
				int num3 = new Java.Lang.String(groupKey).GetHashCode();
				if (num3 == int.MinValue)
				{
					num3 = int.MaxValue;
				}
				num3 = Math.Abs(num3);
				NotificationManagerCompat.From(context).Notify(num3, builder2.Build());
			}
		};
	}

	private static async Task RequestPostNotificationsPermissionAsync()
	{
		if (OperatingSystem.IsAndroidVersionAtLeast(33) && await Permissions.CheckStatusAsync<Permissions.PostNotifications>() != PermissionStatus.Granted)
		{
			await Permissions.RequestAsync<Permissions.PostNotifications>();
		}
	}

	internal static bool TryStartWebViewFilePicker(Intent intent)
	{
		Activity currentActivity = Platform.CurrentActivity;
		if (currentActivity == null)
		{
			return false;
		}
		currentActivity.StartActivityForResult(intent, 4101);
		return true;
	}

	protected override void OnNewIntent(Intent intent)
	{
		base.OnNewIntent(intent);
		FirebaseCloudMessagingImplementation.OnNewIntent(intent);
	}

	protected override void OnActivityResult(int requestCode, Result resultCode, Intent? data)
	{
		base.OnActivityResult(requestCode, resultCode, data);
		if (requestCode == 4101)
		{
			WebViewFilePickerResultReceived?.Invoke(resultCode, data);
		}
	}

	private void CreateNotificationChannel()
	{
		if (Build.VERSION.SdkInt >= BuildVersionCodes.O)
		{
			string text = Application.Context.PackageName + ".general";
			string name = "General Notifications";
			NotificationManager notificationManager = (NotificationManager)Application.Context.GetSystemService("notification");
			NotificationChannel notificationChannel = new NotificationChannel(text, name, NotificationImportance.High)
			{
				Description = "General app notifications",
				LockscreenVisibility = NotificationVisibility.Public
			};
			notificationChannel.EnableLights(true);
			notificationChannel.EnableVibration(true);
			notificationChannel.SetShowBadge(true);
			notificationManager.CreateNotificationChannel(notificationChannel);
			FirebaseCloudMessagingImplementation.ChannelId = text;
			FirebaseCloudMessagingImplementation.SmallIconRef = 2131230901;
		}
	}

	public override void OnConfigurationChanged(Configuration newConfig)
	{
		base.OnConfigurationChanged(newConfig);
		UpdateStatusBarColor();
	}

	private void UpdateStatusBarColor()
	{
		if (OperatingSystem.IsAndroidVersionAtLeast(21))
		{
			((Activity)(object)this).Window.AddFlags(WindowManagerFlags.DrawsSystemBarBackgrounds);
			string selectedTheme = ThemeManager.Instance.SelectedTheme;
			bool flag = selectedTheme == "Dark";
			Microsoft.Maui.Graphics.Color color = (flag ? ColorResources.DefaultDark10 : ColorResources.DefaultLight20);
			Android.Graphics.Color statusBarColor = Android.Graphics.Color.Rgb((int)(color.Red * 255f), (int)(color.Green * 255f), (int)(color.Blue * 255f));
			((Activity)(object)this).Window.SetStatusBarColor(statusBarColor);
			if (OperatingSystem.IsAndroidVersionAtLeast(30))
			{
				((Activity)(object)this).Window.InsetsController?.SetSystemBarsAppearance((!flag) ? 8 : 0, 8);
			}
			else if (OperatingSystem.IsAndroidVersionAtLeast(23))
			{
				((Activity)(object)this).Window.DecorView.SystemUiFlags = ((!flag) ? SystemUiFlags.LightStatusBar : SystemUiFlags.Visible);
			}
		}
	}

	protected override void OnPause()
	{
		((Activity)(object)this).OnPause();
		IsInForeground = false;
		Preferences.Default.Set("theme", ThemeManager.Instance.SelectedTheme);
	}

	protected override void OnResume()
	{
		((Activity)(object)this).OnResume();
		IsInForeground = true;
		string theme = Preferences.Default.Get("theme", "Default");
		ThemeManager.Instance.SetTheme(theme);
		UpdateStatusBarColor();
	}
}
