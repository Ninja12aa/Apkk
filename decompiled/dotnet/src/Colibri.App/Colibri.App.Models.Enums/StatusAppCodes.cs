using System;

namespace Colibri.App.Models.Enums;

[Flags]
public enum StatusAppCodes
{
	None = 0,
	InMaintenance = 1,
	NoAccess = 2,
	DeprecatedVersion = 4,
	Intermitent = 8,
	OK = 0x80
}
