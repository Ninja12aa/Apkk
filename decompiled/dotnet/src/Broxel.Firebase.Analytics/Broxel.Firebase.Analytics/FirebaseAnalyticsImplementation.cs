using System;
using System.Collections.Generic;
using System.Linq;
using System.Threading.Tasks;
using Android.Content;
using Android.Gms.Extensions;
using Broxel.Firebase.Analytics.Platforms.Android.Extensions;
using Broxel.Firebase.Core.Shared;
using Firebase.Analytics;
using Java.Lang;

namespace Broxel.Firebase.Analytics;

public sealed class FirebaseAnalyticsImplementation : DisposableBase, IFirebaseAnalytics, IDisposable
{
	private static FirebaseAnalytics _firebaseAnalytics;

	public static void Initialize(Context context)
	{
		_firebaseAnalytics = FirebaseAnalytics.GetInstance(context);
	}

	public async Task<string> GetAppInstanceIdAsync()
	{
		return (string?)(Java.Lang.Object?)(await _firebaseAnalytics.GetAppInstanceId().AsAsync<Java.Lang.String>());
	}

	public void LogEvent(string eventName, IDictionary<string, object> parameters)
	{
		_firebaseAnalytics.LogEvent(eventName, parameters?.ToBundle());
	}

	public void LogEvent(string eventName, params (string parameterName, object parameterValue)[] parameters)
	{
		LogEvent(eventName, parameters?.ToDictionary(((string parameterName, object parameterValue) x) => x.parameterName, ((string parameterName, object parameterValue) x) => x.parameterValue) ?? new Dictionary<string, object>());
	}

	public void SetUserId(string id)
	{
		_firebaseAnalytics.SetUserId(id);
	}

	public void SetUserProperty(string name, string value)
	{
		_firebaseAnalytics.SetUserProperty(name, value);
	}

	public void SetSessionTimoutDuration(TimeSpan duration)
	{
		_firebaseAnalytics.SetSessionTimeoutDuration((long)duration.TotalMilliseconds);
	}

	public void ResetAnalyticsData()
	{
		_firebaseAnalytics.ResetAnalyticsData();
	}

	public void SetAnalyticsCollectionEnabled(bool value)
	{
		_firebaseAnalytics.SetAnalyticsCollectionEnabled(value);
	}
}
