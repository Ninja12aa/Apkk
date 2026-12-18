using Android.App;
using Broxel.Firebase.Analytics;
using Broxel.Firebase.Maui.Shared;
using Firebase;
using Firebase.Crashlytics;

namespace Broxel.Firebase.Maui;

public static class CrossFirebase
{
	public static void Initialize(Activity activity, CrossFirebaseSettings settings, FirebaseOptions? firebaseOptions = null, string? name = null)
	{
		if (firebaseOptions == null)
		{
			FirebaseApp.InitializeApp(activity);
		}
		else if (name == null)
		{
			FirebaseApp.InitializeApp(activity, firebaseOptions);
		}
		else
		{
			FirebaseApp.InitializeApp(activity, firebaseOptions, name);
		}
		if (settings.IsAnalyticsEnabled)
		{
			FirebaseAnalyticsImplementation.Initialize(activity);
		}
		FirebaseCrashlytics.Instance.SetCrashlyticsCollectionEnabled(settings.IsCrashlyticsEnabled);
	}
}
