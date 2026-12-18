using System;
using System.Collections.Generic;
using System.Threading;
using System.Threading.Tasks;
using Android.App;
using Android.OS;
using Broxel.Firebase.Analytics;
using Broxel.Firebase.Api.Extensions;
using Broxel.Firebase.CloudMessaging.Shared;
using Broxel.Firebase.Crashlytics;
using Broxel.Firebase.Maui.Shared;
using Broxel.Firebase.Models.Abstractions;
using Broxel.Firebase.Models.Module;
using Microsoft.Extensions.DependencyInjection;
using Microsoft.Maui.ApplicationModel;
using Microsoft.Maui.Devices;
using Microsoft.Maui.Hosting;
using Microsoft.Maui.LifecycleEvents;

namespace Broxel.Firebase.Maui;

public static class ServiceCollectionExtensions
{
	public static MauiAppBuilder UseBroxelFirebaseMobile(this MauiAppBuilder builder, Func<BroxelFirebaseOptions> options, CrossFirebaseSettings? settings = null)
	{
		builder.RegisterFirebaseServices(settings ?? new CrossFirebaseSettings());
		builder.Services.UseBroxelFirebaseApi(options, GetDefaultHeadersFactories);
		return builder;
	}

	private static IDictionary<string, Func<CancellationToken, Task<string?>>> GetDefaultHeadersFactories(BroxelFirebaseOptions options)
	{
		Dictionary<string, Func<CancellationToken, Task<string>>> dictionary = new Dictionary<string, Func<CancellationToken, Task<string>>>(StringComparer.OrdinalIgnoreCase)
		{
			["X-AppVersionName"] = (CancellationToken _) => Task.FromResult("v" + AppInfo.Current.VersionString),
			["X-Device-Type"] = (CancellationToken _) => Task.FromResult(DeviceInfo.Current.Platform.ToString()),
			["apiKey"] = (CancellationToken _) => Task.FromResult(options.AuthorizationKey),
			["User-Agent"] = (CancellationToken _) => Task.FromResult($"{DeviceInfo.Current.DeviceType}; {DeviceInfo.Current.Model}/{DeviceInfo.Current.Manufacturer}; {DeviceInfo.Current.Idiom}/{DeviceInfo.Current.Platform} {DeviceInfo.Current.VersionString}")
		};
		if (options.AdditionalHeaders != null)
		{
			foreach (KeyValuePair<string, string> header in options.AdditionalHeaders)
			{
				dictionary[header.Key] = (CancellationToken _) => Task.FromResult(header.Value);
			}
		}
		return dictionary;
	}

	private static MauiAppBuilder RegisterFirebaseServices(this MauiAppBuilder builder, CrossFirebaseSettings settings)
	{
		ArgumentNullException.ThrowIfNull(settings, "settings");
		builder.Services.AddSingleton((IServiceProvider _) => CrossFirebaseCloudMessaging.Current);
		builder.Services.AddSingleton((IServiceProvider _) => CrossFirebaseAnalytics.Current);
		builder.Services.AddSingleton((IServiceProvider _) => CrossFirebaseCrashlytics.Current);
		builder.Services.AddSingleton<IMessagingService, MessagingService>();
		builder.ConfigureLifecycleEvents((ILifecycleBuilder events) =>
		{
			events.AddAndroid((IAndroidLifecycleBuilder android) =>
			{
				android.OnCreate((Activity activity, Bundle? _) =>
				{
					CrossFirebase.Initialize(activity, settings);
				});
			});
		});
		return builder;
	}
}
