using System;

namespace Colibri.App.AppServices.Contracts;

public interface ICrashlyticsService
{
	void InitializeAppContext();

	void SetUserId(string userId);

	void ClearUser();

	void RecordException(Exception exception, string method = null);

	void Log(string message);
}
