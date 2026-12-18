using System;
using System.Security.Cryptography;
using Colibri.App.AppServices.Contracts;
using Microsoft.Extensions.Logging;

namespace Colibri.App.AppServices.Base;

public abstract class FirebaseServiceBase
{
	protected readonly ILogger? Logger;

	protected readonly ICrashlyticsService? CrashlyticsService;

	protected FirebaseServiceBase(ILogger? logger = null, ICrashlyticsService? crashlyticsService = null)
	{
		Logger = logger;
		CrashlyticsService = crashlyticsService;
	}

	protected void SafeFirebaseCall(Action call)
	{
		try
		{
			call();
		}
		catch (ObjectDisposedException exception)
		{
			LogExpectedException("Firebase SDK disposed", exception);
		}
		catch (ArgumentException exception2)
		{
			LogExpectedException("Firebase invalid argument", exception2);
		}
		catch (PlatformNotSupportedException exception3)
		{
			LogExpectedException("Firebase platform not supported", exception3);
		}
		catch (NotSupportedException exception4)
		{
			LogExpectedException("Firebase feature not supported", exception4);
		}
		catch (InvalidOperationException exception5)
		{
			LogExpectedException("Firebase invalid operation", exception5);
		}
		catch (CryptographicException exception6)
		{
			LogExpectedException("Firebase cryptographic error", exception6);
		}
		catch (Exception exception7)
		{
			LogUnexpectedException(exception7);
		}
	}

	private void LogExpectedException(string context, Exception exception)
	{
		if (Logger != null)
		{
			Logger.LogWarning(exception, "[{ServiceName}] {Context}", GetType().Name, context);
		}
	}

	private void LogUnexpectedException(Exception exception)
	{
		if (Logger != null)
		{
			Logger.LogError(exception, "[{ServiceName}] UNEXPECTED EXCEPTION: {ExceptionType}", GetType().Name, exception.GetType().FullName);
		}
		CrashlyticsService?.RecordException(exception, GetType().Name + ".SafeFirebaseCall");
	}
}
