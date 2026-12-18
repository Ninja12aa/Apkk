using System.ComponentModel;

namespace Colibri.App.Models.Enums;

public enum VerificationType
{
	[Description("SMS")]
	SMS,
	[Description("Email")]
	Email,
	[Description("UserSecret")]
	UserSecret
}
