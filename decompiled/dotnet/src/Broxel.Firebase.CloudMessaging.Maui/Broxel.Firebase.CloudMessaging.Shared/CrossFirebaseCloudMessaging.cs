using System;
using System.Threading;
using Broxel.Firebase.CloudMessaging.Platforms.Android;

namespace Broxel.Firebase.CloudMessaging.Shared;

public static class CrossFirebaseCloudMessaging
{
	private static Lazy<IFirebaseCloudMessaging> _implementation = new Lazy<IFirebaseCloudMessaging>(CreateInstance, LazyThreadSafetyMode.PublicationOnly);

	public static IFirebaseCloudMessaging Current = _implementation.Value;

	public static bool IsSupported => _implementation.Value != null;

	private static IFirebaseCloudMessaging CreateInstance()
	{
		return CreatePlatformInstance();
	}

	private static IFirebaseCloudMessaging CreatePlatformInstance()
	{
		return new FirebaseCloudMessagingImplementation();
	}

	public static void Reset()
	{
		if (_implementation.IsValueCreated)
		{
			_implementation.Value.Dispose();
			_implementation = new Lazy<IFirebaseCloudMessaging>(CreateInstance, LazyThreadSafetyMode.PublicationOnly);
		}
	}
}
