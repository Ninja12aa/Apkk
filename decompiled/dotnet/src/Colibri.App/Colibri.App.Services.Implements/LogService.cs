using System;
using System.IO;
using Colibri.App.AppServices.Contracts;
using Colibri.App.Helpers;
using Microsoft.Extensions.Configuration;
using Microsoft.Maui.Storage;

namespace Colibri.App.Services.Implements;

public class LogService : ILogService
{
	private string _logFilePath;

	private bool _activeLog;

	protected IConfiguration _configuration = ServiceLocator.GetService<IConfiguration>();

	public LogService()
	{
		InitializeLog();
	}

	public void LogInformation(string method, string message)
	{
		string message2 = "INFORMACIÓN: " + method + " - " + message;
		WriteLog(message2);
	}

	public void LogError(string method, Exception exception)
	{
		string message = $"ERROR: {method} - {exception.Message} \n StackTrace: {exception.StackTrace}";
		WriteLog(message);
	}

	private void InitializeLog()
	{
		_activeLog = bool.Parse(_configuration["ColibriConfig:ActiveLog"]);
		if (_activeLog)
		{
			string appDataDirectory = FileSystem.AppDataDirectory;
			if (!Directory.Exists(appDataDirectory))
			{
				Directory.CreateDirectory(appDataDirectory);
			}
			_logFilePath = Path.Combine(appDataDirectory, "application.log");
		}
	}

	private void WriteLog(string message)
	{
		if (_activeLog)
		{
			using (StreamWriter streamWriter = new StreamWriter(_logFilePath, true))
			{
				streamWriter.WriteLine(message);
			}
		}
	}
}
