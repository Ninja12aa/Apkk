using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using Broxel.Firebase.Analytics;
using Colibri.App.AppServices.Base;
using Colibri.App.AppServices.Contracts;
using Colibri.App.Helpers;
using Colibri.App.Models.Enums.Analytics;
using Microsoft.Extensions.Configuration;
using Microsoft.Extensions.Logging;
using Microsoft.Maui.Devices;

namespace Colibri.App.AppServices.Implements;

public sealed class AnalyticsService : FirebaseServiceBase, IAnalyticsService
{
	private const string ConfigIdAppKey = "ColibriConfig:IdApp";

	private const string ConfigEnvironmentKey = "ColibriConfig:Environment";

	private readonly string _appName;

	private readonly string _appKey;

	private readonly string _environment;

	private readonly IFirebaseAnalytics _analytics;

	private readonly IConfiguration _configuration;

	public AnalyticsService(IConfiguration configuration, ILogger<AnalyticsService> logger = null, ICrashlyticsService crashlyticsService = null, IFirebaseAnalytics analytics = null)
		: base(logger, crashlyticsService)
	{
		ArgumentNullException.ThrowIfNull(configuration, "configuration");
		_configuration = configuration;
		_environment = (_configuration["ColibriConfig:Environment"] ?? string.Empty).Trim();
		(string, string) tuple = ResolveAppNameFromConfiguration(configuration);
		_appName = tuple.Item1;
		_appKey = tuple.Item2;
		_analytics = analytics ?? (CrossFirebaseAnalytics.IsSupported ? CrossFirebaseAnalytics.Current : null);
	}

	public void InitializeAppContext()
	{
		if (_analytics == null)
		{
			return;
		}
		SafeFirebaseCall(() =>
		{
			if (!string.IsNullOrWhiteSpace(_environment))
			{
				_analytics.SetUserProperty("environment", Truncate(_environment, 36));
			}
		});
		SafeFirebaseCall(() =>
		{
			_analytics.SetUserProperty("app", _appName);
			_analytics.SetUserProperty("app_platform", GetPlatformTag());
		});
	}

	public void SetUserId(string userId)
	{
		if (_analytics != null && !string.IsNullOrWhiteSpace(userId))
		{
			string text = _configuration["Analytics:UserIdSalt"] ?? _configuration["Crashlytics:UserIdSalt"] ?? "Colibri";
			string anonymized = Sha256Hex(userId + "|" + text);
			SafeFirebaseCall(() =>
			{
				_analytics.SetUserId(anonymized);
			});
		}
	}

	public void ClearUser()
	{
		if (_analytics != null)
		{
			SafeFirebaseCall(() =>
			{
				_analytics.SetUserId(null);
			});
		}
	}

	public void LogEvent(AnalyticsEvent eventName, params (string Key, object Value)[] parameters)
	{
		LogEvent(eventName.GetEnumDescription(), parameters);
	}

	public void LogAction(AnalyticsAction action)
	{
		LogEvent(AnalyticsEvent.SelectContent, ("content_type", AnalyticsContentType.Action.GetEnumDescription()), ("item_name", action.GetEnumDescription()));
	}

	public void LogMenuOption(AnalyticsAction option, string optionId)
	{
		LogEvent(AnalyticsEvent.SelectContent, ("content_type", AnalyticsContentType.MenuOption.GetEnumDescription()), ("item_id", optionId ?? string.Empty), ("item_name", option.GetEnumDescription()));
	}

	public void LogEvent(string eventName, params (string Key, object Value)[] parameters)
	{
		if (_analytics != null && !string.IsNullOrWhiteSpace(eventName))
		{
			SafeFirebaseCall(() =>
			{
				LogEventInternal(eventName, parameters);
			});
		}
	}

	public void TrackScreen(string screenName, string screenClass = null)
	{
		if (_analytics != null && !string.IsNullOrWhiteSpace(screenName))
		{
			SafeFirebaseCall(() =>
			{
				string screenPrefix = GetScreenPrefix();
				string text = screenName;
				string text2 = (string.IsNullOrWhiteSpace(screenClass) ? screenName : screenClass);
				string text3 = Truncate(screenPrefix + " - " + text, 100);
				string text4 = Truncate(screenPrefix + " - " + text2, 100);
				LogEventInternal(AnalyticsEvent.ScreenView.GetEnumDescription(), ("screen_name", text3), ("screen_class", text4));
			});
		}
	}

	private void LogEventInternal(string eventName, params (string Key, object Value)[] parameters)
	{
		string eventName2 = BuildEventName(eventName);
		(string, object)[] parameters2 = BuildCommonParameters(parameters);
		_analytics.LogEvent(eventName2, parameters2);
	}

	private (string Key, object Value)[] BuildCommonParameters((string Key, object Value)[] parameters)
	{
		if (parameters == null)
		{
			parameters = Array.Empty<(string, object)>();
		}
		List<(string, object)> list = new List<(string, object)>(parameters.Length + 3);
		list.AddRange(parameters);
		AddIfMissing(list, "app", _appName);
		AddIfMissing(list, "app_platform", GetPlatformTag());
		if (!string.IsNullOrWhiteSpace(_environment))
		{
			AddIfMissing(list, "environment", Truncate(_environment, 36));
		}
		return list.ToArray();
	}

	private static void AddIfMissing(List<(string Key, object Value)> list, string key, object value)
	{
		if (!list.Any(((string Key, object Value) p) => string.Equals(p.Key, key, StringComparison.OrdinalIgnoreCase)))
		{
			list.Add((key, value));
		}
	}

	private string BuildEventName(string eventName)
	{
		string text = NormalizeEventName(eventName);
		if (string.IsNullOrWhiteSpace(text))
		{
			return text;
		}
		if (IsReservedFirebaseEvent(text))
		{
			return text;
		}
		if (text.StartsWith("tengo_", StringComparison.Ordinal) || text.StartsWith("colibri_", StringComparison.Ordinal))
		{
			return Truncate(text, 40);
		}
		string value = GetEventPrefix() + "_" + text;
		return Truncate(value, 40);
	}

	private static bool IsReservedFirebaseEvent(string eventName)
	{
		switch (eventName)
		{
		case "screen_view":
		case "login":
		case "logout":
		case "select_content":
		case "notification_open":
			return true;
		default:
			return false;
		}
	}

	private static string NormalizeEventName(string eventName)
	{
		if (string.IsNullOrWhiteSpace(eventName))
		{
			return string.Empty;
		}
		StringBuilder stringBuilder = new StringBuilder(eventName.Length);
		string text = eventName.Trim().ToLowerInvariant();
		foreach (char c in text)
		{
			if ((c >= 'a' && c <= 'z') || (c >= '0' && c <= '9') || c == '_')
			{
				stringBuilder.Append(c);
			}
			else
			{
				stringBuilder.Append('_');
			}
		}
		string text2 = stringBuilder.ToString().Trim('_');
		if (text2.Length == 0)
		{
			return string.Empty;
		}
		if (text2[0] >= 'a' && text2[0] <= 'z')
		{
			return text2;
		}
		return "e_" + text2;
	}

	private static string GetPlatformTag()
	{
		if (!(DeviceInfo.Platform == DevicePlatform.iOS))
		{
			if (!(DeviceInfo.Platform == DevicePlatform.Android))
			{
				return "unknown";
			}
			return "android";
		}
		return "ios";
	}

	private string GetEventPrefix()
	{
		return _appKey + "_app_" + GetPlatformTag();
	}

	private string GetScreenPrefix()
	{
		string platformTag = GetPlatformTag();
		if (!(platformTag == "ios"))
		{
			if (platformTag == "android")
			{
				return _appName + "App Android";
			}
			return _appName + "App";
		}
		return _appName + "App iOS";
	}

	private static (string AppName, string AppKey) ResolveAppNameFromConfiguration(IConfiguration configuration)
	{
		string text = (configuration["ColibriConfig:IdApp"] ?? string.Empty).Trim();
		if (!(text == "1"))
		{
			if (text == "2")
			{
				return (AppName: "Tengo", AppKey: "tengo");
			}
			return (AppName: "Tengo", AppKey: "tengo");
		}
		return (AppName: "Colibri", AppKey: "colibri");
	}

	private static string Truncate(string value, int maxLength)
	{
		if (string.IsNullOrEmpty(value))
		{
			return value;
		}
		if (value.Length <= maxLength)
		{
			return value;
		}
		return value.Substring(0, maxLength);
	}

	private static string Sha256Hex(string value)
	{
		return Sha256Generator.Sha256Hex(value);
	}
}
