using System.ComponentModel;

namespace Colibri.App.Models;

public enum ErrorLogin
{
	[Description]
	UnhandledError,
	[Description("invalid_username_or_password")]
	Invalid,
	[Description("locked out")]
	Locked,
	[Description("not allowed")]
	NotAllow,
	[Description("Internal Server Error")]
	ServerError,
	[Description("A server with the specified hostname could not be found.")]
	Network
}
