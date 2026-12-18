using System.ComponentModel;

namespace Colibri.App.Models.Enums.Analytics;

public enum AnalyticsContentType
{
	[Description("action")]
	Action,
	[Description("menu_option")]
	MenuOption,
	[Description("push")]
	Push
}
