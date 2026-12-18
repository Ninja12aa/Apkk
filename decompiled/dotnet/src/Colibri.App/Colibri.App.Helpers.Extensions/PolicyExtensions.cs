using System;
using System.Net.Http;
using Polly;
using Polly.Extensions.Http;
using Polly.Retry;
using Polly.Timeout;

namespace Colibri.App.Helpers.Extensions;

public static class PolicyExtensions
{
	public static AsyncTimeoutPolicy<HttpResponseMessage> GetTimeoutPolicy(int seconds = 20)
	{
		return Policy.TimeoutAsync<HttpResponseMessage>(seconds);
	}

	public static AsyncRetryPolicy<HttpResponseMessage> GetRetryPolicy()
	{
		return HttpPolicyExtensions.HandleTransientHttpError().Or<TimeoutRejectedException>().WaitAndRetryAsync(new TimeSpan[3]
		{
			TimeSpan.FromSeconds(1L),
			TimeSpan.FromSeconds(2L),
			TimeSpan.FromSeconds(4L)
		}, (DelegateResult<HttpResponseMessage> response, TimeSpan time, int retryCount, Context context) =>
		{
		});
	}
}
