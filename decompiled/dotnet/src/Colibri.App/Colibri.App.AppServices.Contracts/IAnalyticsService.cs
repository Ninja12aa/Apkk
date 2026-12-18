using Colibri.App.Models.Enums.Analytics;

namespace Colibri.App.AppServices.Contracts;

public interface IAnalyticsService
{
	void InitializeAppContext();

	void SetUserId(string userId);

	void ClearUser();

	void LogEvent(string eventName, params (string Key, object Value)[] parameters);

	void LogEvent(AnalyticsEvent eventName, params (string Key, object Value)[] parameters);

	void LogAction(AnalyticsAction action);

	void LogMenuOption(AnalyticsAction option, string optionId);

	void TrackScreen(string screenName, string screenClass = null);
}
