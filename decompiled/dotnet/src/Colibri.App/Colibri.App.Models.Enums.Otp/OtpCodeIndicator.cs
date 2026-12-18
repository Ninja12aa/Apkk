using System.ComponentModel;

namespace Colibri.App.Models.Enums.Otp;

public enum OtpCodeIndicator
{
	[Description("OTPV02")]
	Invalid,
	[Description("OTPV01")]
	Expired,
	[Description("OTPV00")]
	Valid
}
