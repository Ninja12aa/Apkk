using System;
using Broxel.Firebase.Crashlytics;
using Colibri.App.AppServices.Base;
using Colibri.App.AppServices.Contracts;
using Colibri.App.Helpers;
using Microsoft.Extensions.Configuration;
using Microsoft.Extensions.Logging;
using Microsoft.Maui.ApplicationModel;
using Microsoft.Maui.Devices;

namespace Colibri.App.AppServices.Implements;

public sealed class CrashlyticsService : FirebaseServiceBase, ICrashlyticsService
{
	private const string ConfigEnvironmentKey = "ColibriConfig:Environment";

	private readonly IFirebaseCrashlytics _crashlytics;

	private readonly IConfiguration _configuration;

	public CrashlyticsService(IConfiguration configuration, ILogger<CrashlyticsService> logger = null, IFirebaseCrashlytics crashlytics = null)
		: base(logger)
	{
		_configuration = configuration;
		_crashlytics = crashlytics ?? (CrossFirebaseCrashlytics.IsSupported ? CrossFirebaseCrashlytics.Current : null);
	}

	public void InitializeAppContext()
	{
		if (_crashlytics != null)
		{
			SafeFirebaseCall(() =>
			{
				_crashlytics.SetCrashlyticsCollectionEnabled(enabled: true);
				_crashlytics.SetCustomKey("app_version", AppInfo.Current.VersionString);
				_crashlytics.SetCustomKey("platform", DeviceInfo.Platform.ToString());
				_crashlytics.SetCustomKey("os_version", DeviceInfo.VersionString);
				_crashlytics.SetCustomKey("environment", _configuration["ColibriConfig:Environment"] ?? string.Empty);
			});
		}
	}

	public void SetUserId(string userId)
	{
		if (_crashlytics != null && !string.IsNullOrWhiteSpace(userId))
		{
			string text = _configuration["Crashlytics:UserIdSalt"] ?? _configuration["CryptographySecurity:AesKey"] ?? "Colibri";
			string anonymized = Sha256Hex(userId + "|" + text);
			SafeFirebaseCall(() =>
			{
				_crashlytics.SetUserId(anonymized);
				_crashlytics.SetCustomKey("user_authenticated", value: true);
			});
		}
	}

	public void ClearUser()
	{
		if (_crashlytics != null)
		{
			SafeFirebaseCall(() =>
			{
				_crashlytics.SetUserId(string.Empty);
				_crashlytics.SetCustomKey("user_authenticated", value: false);
			});
		}
	}

	public void RecordException(Exception exception, string method = null)
	{
		if (_crashlytics == null || exception == null)
		{
			return;
		}
		SafeFirebaseCall(() =>
		{
			if (!string.IsNullOrWhiteSpace(method))
			{
				_crashlytics.SetCustomKey("error_method", method);
			}
			_crashlytics.RecordException(exception);
		});
	}

	public void Log(string message)
	{
		if (_crashlytics != null && !string.IsNullOrWhiteSpace(message))
		{
			SafeFirebaseCall(() =>
			{
				string message2 = ((message.Length > 512) ? message.Substring(0, 512) : message);
				_crashlytics.Log(message2);
			});
		}
	}

	private static string Sha256Hex(string value)
	{
		return Sha256Generator.Sha256Hex(value);
	}
}
