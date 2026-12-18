#define TRACE
using System;
using System.Collections.Generic;
using System.Diagnostics;
using System.Net.Http;
using System.Net.Http.Headers;
using System.Threading;
using System.Threading.Tasks;

namespace Broxel.Firebase.Api.HttpMessageHandlers;

public class HttpLoggingHandler(HttpMessageHandler? innerHandler = null) : DelegatingHandler(innerHandler ?? new HttpClientHandler())
{
	private readonly string[] types = new string[6] { "html", "text", "xml", "json", "txt", "x-www-form-urlencoded" };

	protected override async Task<HttpResponseMessage> SendAsync(HttpRequestMessage request, CancellationToken cancellationToken)
	{
		string id = Guid.NewGuid().ToString();
		string msg = "[" + id + " -   Request]";
		Trace.TraceInformation(msg + "========Start==========");
		Trace.TraceInformation(msg + " " + request.RequestUri?.Host);
		Trace.TraceInformation($"{msg} {request.RequestUri}");
		Trace.TraceInformation($"{msg} {request.Method} {request.RequestUri?.PathAndQuery} {request.RequestUri?.Scheme}/{request.Version}");
		Trace.TraceInformation($"{msg} Host: {request.RequestUri?.Scheme}://{request.RequestUri?.Host}");
		foreach (KeyValuePair<string, IEnumerable<string>> header in request.Headers)
		{
			Trace.TraceInformation($"{msg} {header.Key}: {string.Join(", ", header.Value)}");
		}
		if (request.Content != null)
		{
			foreach (KeyValuePair<string, IEnumerable<string>> header2 in request.Content.Headers)
			{
				Trace.TraceInformation($"{msg} {header2.Key}: {string.Join(", ", header2.Value)}");
			}
			if (request.Content is StringContent || IsTextBasedContentType(request.Headers) || IsTextBasedContentType(request.Content.Headers))
			{
				string text = await request.Content.ReadAsStringAsync(cancellationToken);
				Trace.TraceInformation(msg + " Content:");
				Trace.TraceInformation(msg + " " + text);
			}
		}
		DateTime start = DateTime.Now;
		HttpResponseMessage response = await base.SendAsync(request, cancellationToken).ConfigureAwait(false);
		DateTime now = DateTime.Now;
		Trace.TraceInformation($"{msg} Duration: {now - start}");
		Trace.TraceInformation(msg + "==========End==========");
		msg = "[" + id + " - Response]";
		Trace.TraceInformation(msg + "=========Start=========");
		HttpResponseMessage httpResponseMessage = response;
		Trace.TraceInformation($"{msg} {request.RequestUri?.Scheme.ToUpper()}/{httpResponseMessage.Version} {(int)httpResponseMessage.StatusCode} {httpResponseMessage.ReasonPhrase}");
		foreach (KeyValuePair<string, IEnumerable<string>> header3 in httpResponseMessage.Headers)
		{
			Trace.TraceInformation($"{msg} {header3.Key}: {string.Join(", ", header3.Value)}");
		}
		if (httpResponseMessage.Content != null)
		{
			foreach (KeyValuePair<string, IEnumerable<string>> header4 in httpResponseMessage.Content.Headers)
			{
				Trace.TraceInformation($"{msg} {header4.Key}: {string.Join(", ", header4.Value)}");
			}
			if (httpResponseMessage.Content is StringContent || IsTextBasedContentType(httpResponseMessage.Headers) || IsTextBasedContentType(httpResponseMessage.Content.Headers))
			{
				start = DateTime.Now;
				string text2 = await httpResponseMessage.Content.ReadAsStringAsync(cancellationToken);
				now = DateTime.Now;
				Trace.TraceInformation(msg + " Content:");
				Trace.TraceInformation(msg + " " + text2);
				Trace.TraceInformation($"{msg} Duration: {now - start}");
			}
		}
		Trace.TraceInformation(msg + "==========End==========");
		return response;
	}

	private bool IsTextBasedContentType(HttpHeaders headers)
	{
		if (!headers.TryGetValues("Content-Type", out IEnumerable<string> enumerable))
		{
			return false;
		}
		string header = string.Join(" ", enumerable).ToLowerInvariant();
		return Array.Exists(types, (string t) => header.Contains(t));
	}
}
