using System;
using System.Threading;

namespace Broxel.Firebase.Analytics;

public static class CrossFirebaseAnalytics
{
	private static Lazy<IFirebaseAnalytics> _implementation = new Lazy<IFirebaseAnalytics>(CreateInstance, LazyThreadSafetyMode.PublicationOnly);

	public static bool IsSupported => _implementation.Value != null;

	public static IFirebaseAnalytics Current => _implementation.Value;

	private static IFirebaseAnalytics CreateInstance()
	{
		return CreatePlatformInstance();
	}

	private static IFirebaseAnalytics CreatePlatformInstance()
	{
		return new FirebaseAnalyticsImplementation();
	}

	public static void Reset()
	{
		if (_implementation != null && _implementation.IsValueCreated)
		{
			_implementation.Value.Dispose();
			_implementation = new Lazy<IFirebaseAnalytics>(CreateInstance, LazyThreadSafetyMode.PublicationOnly);
		}
	}
}
