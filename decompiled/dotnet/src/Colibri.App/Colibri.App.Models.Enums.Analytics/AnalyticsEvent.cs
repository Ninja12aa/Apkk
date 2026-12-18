using System.ComponentModel;

namespace Colibri.App.Models.Enums.Analytics;

public enum AnalyticsEvent
{
	[Description("select_content")]
	SelectContent,
	[Description("screen_view")]
	ScreenView,
	[Description("login")]
	Login,
	[Description("logout")]
	Logout,
	[Description("notification_open")]
	NotificationOpen,
	[Description("clarification_start")]
	ClarificationStart,
	[Description("clarification_resume")]
	ClarificationResume
}
