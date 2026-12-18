using System;

namespace Colibri.App.AppServices.Contracts;

public interface ILogService
{
	void LogInformation(string method, string message);

	void LogError(string method, Exception exception);
}
