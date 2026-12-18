using Android.App;
using Android.OS;
using Colibri.App.AppServices.Managers;
using Dynatrace.MAUI;
using Microsoft.Maui.Hosting;
using Microsoft.Maui.LifecycleEvents;

namespace Colibri.App.Helpers.Extensions;

public static class LifecycleExtensions
{
	public static MauiAppBuilder ConfigureLifecycleEventsApp(this MauiAppBuilder builder)
	{
		builder.ConfigureLifecycleEvents((ILifecycleBuilder events) =>
		{
			events.AddAndroid((IAndroidLifecycleBuilder android) =>
			{
				android.OnCreate((Activity activity, Bundle? bundle) =>
				{
					UserPrivacyOptions userPrivacyOptions = new UserPrivacyOptions(DataCollectionLevel.Performance, CrashReportingOptedIn: true);
					Agent.Instance.ApplyUserPrivacyOptions(userPrivacyOptions);
					Agent.Instance.Start();
				});
			});
			events.AddAndroid((IAndroidLifecycleBuilder android) =>
			{
				android.OnResume((Activity activity) =>
				{
					ThemeManager service = ServiceLocator.GetService<ThemeManager>();
					service.CheckAndApplyTheme();
				});
			});
		});
		return builder;
	}
}
