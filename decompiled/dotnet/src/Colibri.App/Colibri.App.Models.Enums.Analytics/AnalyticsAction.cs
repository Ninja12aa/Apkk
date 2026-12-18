using System.ComponentModel;

namespace Colibri.App.Models.Enums.Analytics;

public enum AnalyticsAction
{
	[Description("movements")]
	Movements,
	[Description("change_nip")]
	ChangeNip,
	[Description("transfer_c2c")]
	TransferC2C,
	[Description("register_card")]
	RegisterCard,
	[Description("personal_data")]
	PersonalData,
	[Description("terms_conditions")]
	TermsConditions,
	[Description("help")]
	Help,
	[Description("chat")]
	Chat,
	[Description("replacement_theft_loss")]
	ReplacementTheftLoss,
	[Description("request_funds")]
	RequestFunds,
	[Description("card_controls")]
	CardControls,
	[Description("affiliated_businesses")]
	AffiliatedBusinesses,
	[Description("faqs")]
	Faqs,
	[Description("logout")]
	Logout,
	[Description("unknown")]
	Unknown
}
