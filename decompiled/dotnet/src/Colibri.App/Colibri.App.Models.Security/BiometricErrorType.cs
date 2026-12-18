namespace Colibri.App.Models.Security;

public enum BiometricErrorType
{
	None,
	NotAvailable,
	NotEnrolled,
	UserCancelled,
	Lockout,
	Failed,
	Unknown
}
