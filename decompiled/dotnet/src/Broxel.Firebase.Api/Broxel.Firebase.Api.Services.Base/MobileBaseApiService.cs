#define TRACE
using System;
using System.Collections.Generic;
using System.Diagnostics;
using System.Net;
using System.Runtime.CompilerServices;
using System.Threading;
using System.Threading.Tasks;
using Refit;

namespace Broxel.Firebase.Api.Services.Base;

public abstract class MobileBaseApiService : BaseApiService
{
	protected static async Task<T?> AttemptAndRetry_MobileAsync<T>(Func<Task<T>> action, CancellationToken cancellationToken, int numRetries = 3, IDictionary<string, object>? properties = null, [CallerMemberName] string callerName = "")
	{
		T result = default;
		ApiException ex3 = default;
		int num;
		try
		{
			result = await BaseApiService.AttemptAndRetry(action, cancellationToken, numRetries).ConfigureAwait(false);
			return result;
		}
		catch (ApiException ex) when (ex.StatusCode == HttpStatusCode.Unauthorized)
		{
			return default;
		}
		catch (ApiException ex2) when (((Func<bool>)delegate
		{
			// Could not convert BlockContainer to single expression
			ex3 = ex2;
			return !BaseApiService.shouldHandleException(ex2);
		}).Invoke())
		{
			num = 1;
		}
		catch (Exception ex4)
		{
			Trace.TraceInformation("Message Exception: " + ex4.Message);
			return default;
		}
		if (num == 1)
		{
			try
			{
				return await ex3.GetContentAsAsync<T>().ConfigureAwait(false);
			}
			catch
			{
				return default;
			}
		}
		return result;
	}

	protected static async Task AttemptAndRetry_MobileAsync(Func<Task> action, CancellationToken cancellationToken, int numRetries = 3, IDictionary<string, object>? properties = null, [CallerMemberName] string callerName = "")
	{
		try
		{
			await BaseApiService.AttemptAndRetry(action, cancellationToken, numRetries).ConfigureAwait(false);
		}
		catch (ApiException ex) when (ex.StatusCode == HttpStatusCode.Unauthorized)
		{
		}
		catch (ApiException exception) when (!BaseApiService.shouldHandleException(exception))
		{
		}
		catch (Exception ex2)
		{
			Trace.TraceInformation("Message Exception: " + ex2.Message);
		}
	}
}
