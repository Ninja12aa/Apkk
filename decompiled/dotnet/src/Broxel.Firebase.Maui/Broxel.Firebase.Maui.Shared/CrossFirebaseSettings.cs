namespace Broxel.Firebase.Maui.Shared;

public class CrossFirebaseSettings
{
	public bool IsAnalyticsEnabled { get; }

	public bool IsCloudMessagingEnabled { get; }

	public bool IsCrashlyticsEnabled { get; }

	public CrossFirebaseSettings(bool isAnalyticsEnabled = true, bool isCloudMessagingEnabled = true, bool isCrashlyticsEnabled = true)
	{
		IsAnalyticsEnabled = isAnalyticsEnabled;
		IsCloudMessagingEnabled = isCloudMessagingEnabled;
		IsCrashlyticsEnabled = isCrashlyticsEnabled;
	}
}
