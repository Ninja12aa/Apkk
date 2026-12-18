using System;
using System.Collections.Generic;
using System.Net;
using System.Net.Http;
using System.Threading;
using System.Threading.Tasks;
using Broxel.Firebase.Api.HttpMessageHandlers;
using Fusillade;
using Polly;
using Refit;

namespace Broxel.Firebase.Api.Services.Base;

public abstract class BaseApiService
{
	private static HttpClient CreateHttpClient(Uri baseAddress, in HttpMessageHandler httpMessageHandler)
	{
		return new HttpClient(httpMessageHandler)
		{
			BaseAddress = baseAddress,
			Timeout = TimeSpan.FromSeconds(9999L)
		};
	}

	public static HttpClient GetApi(Uri baseAddress, Priority priority)
	{
		return new Lazy<HttpClient>(() => CreateHttpClient(baseAddress, (HttpMessageHandler)new RateLimitedHttpMessageHandler(new CustomHeaderHandler(), priority))).Value;
	}

	public static HttpClient GetApi(Uri baseAddress, Priority priority, IDictionary<string, string>? headers)
	{
		return new Lazy<HttpClient>(() => CreateHttpClient(baseAddress, (HttpMessageHandler)new RateLimitedHttpMessageHandler(new CustomHeaderHandler(headers), priority))).Value;
	}

	public static HttpClient GetApi(Uri baseAddress, Priority priority, IDictionary<string, Func<CancellationToken, Task<string?>>>? factories)
	{
		return new Lazy<HttpClient>(() => CreateHttpClient(baseAddress, (HttpMessageHandler)new RateLimitedHttpMessageHandler(new CustomHeaderHandler(factories), priority))).Value;
	}

	protected static Task<T> AttemptAndRetry<T>(Func<Task<T>> action, CancellationToken cancellationToken, int numRetries = 3)
	{
		Func<Exception, TimeSpan, Task> onRetryAsync = (Exception e, TimeSpan t) => Task.Factory.StartNew(() =>
		{
		});
		return Policy.Handle<Exception>(shouldHandleException).WaitAndRetryAsync(numRetries, retryAttempt, onRetryAsync).ExecuteAsync((CancellationToken token) => action(), cancellationToken);
		static TimeSpan retryAttempt(int attemptNumber)
		{
			return TimeSpan.FromSeconds(Math.Pow(2.0, attemptNumber));
		}
	}

	protected static Task AttemptAndRetry(Func<Task> action, CancellationToken cancellationToken, int numRetries = 3)
	{
		Func<Exception, TimeSpan, Task> onRetryAsync = (Exception e, TimeSpan t) => Task.Factory.StartNew(() =>
		{
		});
		return Policy.Handle<Exception>(shouldHandleException).WaitAndRetryAsync(numRetries, retryAttempt, onRetryAsync).ExecuteAsync((CancellationToken token) => action(), cancellationToken);
		static TimeSpan retryAttempt(int attemptNumber)
		{
			return TimeSpan.FromSeconds(Math.Pow(2.0, attemptNumber));
		}
	}

	public static bool shouldHandleException(Exception exception)
	{
		if (exception is ApiException apiException)
		{
			return !is400or404Or401or(apiException);
		}
		return true;
		static bool is400or404Or401or(ApiException ex)
		{
			if (ex.StatusCode != HttpStatusCode.BadRequest && ex.StatusCode != HttpStatusCode.Forbidden && ex.StatusCode != HttpStatusCode.Unauthorized)
			{
				return ex.StatusCode == HttpStatusCode.NotFound;
			}
			return true;
		}
	}
}
