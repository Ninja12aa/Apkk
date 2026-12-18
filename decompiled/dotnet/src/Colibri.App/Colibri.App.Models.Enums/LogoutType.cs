namespace Colibri.App.Models.Enums;

public enum LogoutType
{
	None,
	User,
	DueToInactivity,
	Offline,
	ColibriClientInternalServerError,
	ColibriClientTokenUnauthorized,
	ColibriClientError,
	SignalRError,
	ClearSessionAndRedirect
}
