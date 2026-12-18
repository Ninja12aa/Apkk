using System;
using System.Collections.Generic;
using System.Net.Http;
using System.Threading;
using System.Threading.Tasks;

namespace Broxel.Firebase.Api.HttpMessageHandlers;

internal class CustomHeaderHandler : DelegatingHandler
{
	public IReadOnlyDictionary<string, Func<CancellationToken, Task<string?>>> CustomHeaderFactories { get; }

	public CustomHeaderHandler()
	{
		CustomHeaderFactories = new Dictionary<string, Func<CancellationToken, Task<string>>>(StringComparer.OrdinalIgnoreCase);
		InnerHandler = new HttpLoggingHandler();
	}

	public CustomHeaderHandler(IDictionary<string, string>? headers)
	{
		Dictionary<string, Func<CancellationToken, Task<string>>> dictionary = new Dictionary<string, Func<CancellationToken, Task<string>>>(StringComparer.OrdinalIgnoreCase);
		if (headers != null)
		{
			foreach (KeyValuePair<string, string> header in headers)
			{
				string value = header.Value;
				dictionary[header.Key] = (CancellationToken _) => Task.FromResult(value);
			}
		}
		CustomHeaderFactories = dictionary;
		InnerHandler = new HttpLoggingHandler();
	}

	public CustomHeaderHandler(IDictionary<string, Func<CancellationToken, Task<string?>>>? factories)
	{
		CustomHeaderFactories = ((factories != null) ? new Dictionary<string, Func<CancellationToken, Task<string>>>(factories, StringComparer.OrdinalIgnoreCase) : new Dictionary<string, Func<CancellationToken, Task<string>>>(StringComparer.OrdinalIgnoreCase));
		InnerHandler = new HttpLoggingHandler();
	}

	protected override async Task<HttpResponseMessage> SendAsync(HttpRequestMessage request, CancellationToken cancellationToken)
	{
		await AddCustomHeadersAsync(request, cancellationToken).ConfigureAwait(false);
		return await base.SendAsync(request, cancellationToken).ConfigureAwait(false);
	}

	private async Task AddCustomHeadersAsync(HttpRequestMessage request, CancellationToken cancellationToken)
	{
		if (CustomHeaderFactories == null)
		{
			return;
		}
		foreach (KeyValuePair<string, Func<CancellationToken, Task<string>>> kv in CustomHeaderFactories)
		{
			if (string.IsNullOrWhiteSpace(kv.Key))
			{
				continue;
			}
			Func<CancellationToken, Task<string>> value = kv.Value;
			if (value != null)
			{
				string text;
				try
				{
					text = await value(cancellationToken).ConfigureAwait(false);
				}
				catch
				{
					continue;
				}
				if (!string.IsNullOrWhiteSpace(text) && !request.Headers.Contains(kv.Key))
				{
					request.Headers.TryAddWithoutValidation(kv.Key, text);
				}
			}
		}
	}
}
