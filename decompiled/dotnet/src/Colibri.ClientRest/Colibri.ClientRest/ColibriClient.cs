using System;
using System.CodeDom.Compiler;
using System.Collections.Generic;
using System.Globalization;
using System.IO;
using System.Linq;
using System.Net.Http;
using System.Net.Http.Headers;
using System.Reflection;
using System.Runtime.Serialization;
using System.Text;
using System.Threading;
using System.Threading.Tasks;
using Newtonsoft.Json;

namespace Colibri.ClientRest;

[GeneratedCode("NSwag", "13.18.2.0 (NJsonSchema v10.8.0.0 (Newtonsoft.Json v13.0.0.0))")]
public class ColibriClient
{
	protected struct ObjectResponseResult<T>(T responseObject, string responseText)
	{
		public T Object { get; } = responseObject;

		public string Text { get; } = responseText;
	}

	private string _baseUrl = "";

	private HttpClient _httpClient;

	private Lazy<JsonSerializerSettings> _settings;

	public string BaseUrl
	{
		get
		{
			return _baseUrl;
		}
		set
		{
			_baseUrl = value;
		}
	}

	protected JsonSerializerSettings JsonSerializerSettings => _settings.Value;

	public bool ReadResponseAsString { get; set; }

	public ColibriClient(string baseUrl, HttpClient httpClient)
	{
		BaseUrl = baseUrl;
		_httpClient = httpClient;
		_settings = new Lazy<JsonSerializerSettings>(CreateSerializerSettings);
	}

	private JsonSerializerSettings CreateSerializerSettings()
	{
		return new JsonSerializerSettings();
	}

	public virtual Task<BooleanPublisherResponse> GetAccountsAsync(string x_correlation_id, GetAccountRequestPublisherRequest body)
	{
		return GetAccountsAsync(x_correlation_id, body, CancellationToken.None);
	}

	public virtual async Task<BooleanPublisherResponse> GetAccountsAsync(string x_correlation_id, GetAccountRequestPublisherRequest body, CancellationToken cancellationToken)
	{
		StringBuilder stringBuilder = new StringBuilder();
		stringBuilder.Append((BaseUrl != null) ? BaseUrl.TrimEnd('/') : "").Append("/Accounts/GetAccounts");
		HttpClient client_ = _httpClient;
		bool disposeClient_ = false;
		try
		{
			using HttpRequestMessage request_ = new HttpRequestMessage();
			if (x_correlation_id != null)
			{
				request_.Headers.TryAddWithoutValidation("x-correlation-id", ConvertToString(x_correlation_id, CultureInfo.InvariantCulture));
			}
			StringContent stringContent = new StringContent(JsonConvert.SerializeObject(body, _settings.Value));
			stringContent.Headers.ContentType = MediaTypeHeaderValue.Parse("application/json");
			request_.Content = stringContent;
			request_.Method = new HttpMethod("POST");
			request_.Headers.Accept.Add(MediaTypeWithQualityHeaderValue.Parse("text/plain"));
			string uriString = stringBuilder.ToString();
			request_.RequestUri = new Uri(uriString, UriKind.RelativeOrAbsolute);
			HttpResponseMessage response_ = await client_.SendAsync(request_, HttpCompletionOption.ResponseHeadersRead, cancellationToken).ConfigureAwait(false);
			bool disposeResponse_ = true;
			try
			{
				Dictionary<string, IEnumerable<string>> headers_ = response_.Headers.ToDictionary((KeyValuePair<string, IEnumerable<string>> h_) => h_.Key, (KeyValuePair<string, IEnumerable<string>> h_) => h_.Value);
				if (response_.Content != null && response_.Content.Headers != null)
				{
					foreach (KeyValuePair<string, IEnumerable<string>> header in response_.Content.Headers)
					{
						headers_[header.Key] = header.Value;
					}
				}
				int status_ = (int)response_.StatusCode;
				if (status_ == 200)
				{
					ObjectResponseResult<BooleanPublisherResponse> objectResponseResult = await ReadObjectResponseAsync<BooleanPublisherResponse>(response_, headers_, cancellationToken).ConfigureAwait(false);
					if (objectResponseResult.Object == null)
					{
						throw new ApiException("Response was null which was not expected.", status_, objectResponseResult.Text, headers_, null);
					}
					return objectResponseResult.Object;
				}
				string text = ((response_.Content != null) ? (await response_.Content.ReadAsStringAsync().ConfigureAwait(false)) : null);
				string response = text;
				throw new ApiException("The HTTP status code of the response was not expected (" + status_ + ").", status_, response, headers_, null);
			}
			finally
			{
				if (disposeResponse_)
				{
					response_.Dispose();
				}
			}
		}
		finally
		{
			if (disposeClient_)
			{
				client_.Dispose();
			}
		}
	}

	public virtual Task<UspSelAccountInfoByAccountNumberListColibriResponse> GetAccountByAccountNumberAsync(string x_correlation_id, GetAccountByAccountNumberRequest body)
	{
		return GetAccountByAccountNumberAsync(x_correlation_id, body, CancellationToken.None);
	}

	public virtual async Task<UspSelAccountInfoByAccountNumberListColibriResponse> GetAccountByAccountNumberAsync(string x_correlation_id, GetAccountByAccountNumberRequest body, CancellationToken cancellationToken)
	{
		StringBuilder stringBuilder = new StringBuilder();
		stringBuilder.Append((BaseUrl != null) ? BaseUrl.TrimEnd('/') : "").Append("/Accounts/GetAccountByAccountNumber");
		HttpClient client_ = _httpClient;
		bool disposeClient_ = false;
		try
		{
			using HttpRequestMessage request_ = new HttpRequestMessage();
			if (x_correlation_id != null)
			{
				request_.Headers.TryAddWithoutValidation("x-correlation-id", ConvertToString(x_correlation_id, CultureInfo.InvariantCulture));
			}
			StringContent stringContent = new StringContent(JsonConvert.SerializeObject(body, _settings.Value));
			stringContent.Headers.ContentType = MediaTypeHeaderValue.Parse("application/json");
			request_.Content = stringContent;
			request_.Method = new HttpMethod("POST");
			request_.Headers.Accept.Add(MediaTypeWithQualityHeaderValue.Parse("text/plain"));
			string uriString = stringBuilder.ToString();
			request_.RequestUri = new Uri(uriString, UriKind.RelativeOrAbsolute);
			HttpResponseMessage response_ = await client_.SendAsync(request_, HttpCompletionOption.ResponseHeadersRead, cancellationToken).ConfigureAwait(false);
			bool disposeResponse_ = true;
			try
			{
				Dictionary<string, IEnumerable<string>> headers_ = response_.Headers.ToDictionary((KeyValuePair<string, IEnumerable<string>> h_) => h_.Key, (KeyValuePair<string, IEnumerable<string>> h_) => h_.Value);
				if (response_.Content != null && response_.Content.Headers != null)
				{
					foreach (KeyValuePair<string, IEnumerable<string>> header in response_.Content.Headers)
					{
						headers_[header.Key] = header.Value;
					}
				}
				int status_ = (int)response_.StatusCode;
				if (status_ == 200)
				{
					ObjectResponseResult<UspSelAccountInfoByAccountNumberListColibriResponse> objectResponseResult = await ReadObjectResponseAsync<UspSelAccountInfoByAccountNumberListColibriResponse>(response_, headers_, cancellationToken).ConfigureAwait(false);
					if (objectResponseResult.Object == null)
					{
						throw new ApiException("Response was null which was not expected.", status_, objectResponseResult.Text, headers_, null);
					}
					return objectResponseResult.Object;
				}
				string text = ((response_.Content != null) ? (await response_.Content.ReadAsStringAsync().ConfigureAwait(false)) : null);
				string response = text;
				throw new ApiException("The HTTP status code of the response was not expected (" + status_ + ").", status_, response, headers_, null);
			}
			finally
			{
				if (disposeResponse_)
				{
					response_.Dispose();
				}
			}
		}
		finally
		{
			if (disposeClient_)
			{
				client_.Dispose();
			}
		}
	}

	public virtual Task<IDictionary<string, string>> GetAppSettingsAsync(string x_correlation_id, Int32ColibriRequest body)
	{
		return GetAppSettingsAsync(x_correlation_id, body, CancellationToken.None);
	}

	public virtual async Task<IDictionary<string, string>> GetAppSettingsAsync(string x_correlation_id, Int32ColibriRequest body, CancellationToken cancellationToken)
	{
		StringBuilder stringBuilder = new StringBuilder();
		stringBuilder.Append((BaseUrl != null) ? BaseUrl.TrimEnd('/') : "").Append("/AppSettings/GetAppSettings");
		HttpClient client_ = _httpClient;
		bool disposeClient_ = false;
		try
		{
			using HttpRequestMessage request_ = new HttpRequestMessage();
			if (x_correlation_id != null)
			{
				request_.Headers.TryAddWithoutValidation("x-correlation-id", ConvertToString(x_correlation_id, CultureInfo.InvariantCulture));
			}
			StringContent stringContent = new StringContent(JsonConvert.SerializeObject(body, _settings.Value));
			stringContent.Headers.ContentType = MediaTypeHeaderValue.Parse("application/json");
			request_.Content = stringContent;
			request_.Method = new HttpMethod("POST");
			request_.Headers.Accept.Add(MediaTypeWithQualityHeaderValue.Parse("text/plain"));
			string uriString = stringBuilder.ToString();
			request_.RequestUri = new Uri(uriString, UriKind.RelativeOrAbsolute);
			HttpResponseMessage response_ = await client_.SendAsync(request_, HttpCompletionOption.ResponseHeadersRead, cancellationToken).ConfigureAwait(false);
			bool disposeResponse_ = true;
			try
			{
				Dictionary<string, IEnumerable<string>> headers_ = response_.Headers.ToDictionary((KeyValuePair<string, IEnumerable<string>> h_) => h_.Key, (KeyValuePair<string, IEnumerable<string>> h_) => h_.Value);
				if (response_.Content != null && response_.Content.Headers != null)
				{
					foreach (KeyValuePair<string, IEnumerable<string>> header in response_.Content.Headers)
					{
						headers_[header.Key] = header.Value;
					}
				}
				int status_ = (int)response_.StatusCode;
				if (status_ == 200)
				{
					ObjectResponseResult<IDictionary<string, string>> objectResponseResult = await ReadObjectResponseAsync<IDictionary<string, string>>(response_, headers_, cancellationToken).ConfigureAwait(false);
					if (objectResponseResult.Object == null)
					{
						throw new ApiException("Response was null which was not expected.", status_, objectResponseResult.Text, headers_, null);
					}
					return objectResponseResult.Object;
				}
				string text = ((response_.Content != null) ? (await response_.Content.ReadAsStringAsync().ConfigureAwait(false)) : null);
				string response = text;
				throw new ApiException("The HTTP status code of the response was not expected (" + status_ + ").", status_, response, headers_, null);
			}
			finally
			{
				if (disposeResponse_)
				{
					response_.Dispose();
				}
			}
		}
		finally
		{
			if (disposeClient_)
			{
				client_.Dispose();
			}
		}
	}

	public virtual Task<StringColibriResponse> UpdateFullAppSettingsAsync(string x_correlation_id, UpdateAppSettingsRequestV2 body)
	{
		return UpdateFullAppSettingsAsync(x_correlation_id, body, CancellationToken.None);
	}

	public virtual async Task<StringColibriResponse> UpdateFullAppSettingsAsync(string x_correlation_id, UpdateAppSettingsRequestV2 body, CancellationToken cancellationToken)
	{
		StringBuilder stringBuilder = new StringBuilder();
		stringBuilder.Append((BaseUrl != null) ? BaseUrl.TrimEnd('/') : "").Append("/AppSettings/UpdateFullAppSettings");
		HttpClient client_ = _httpClient;
		bool disposeClient_ = false;
		try
		{
			using HttpRequestMessage request_ = new HttpRequestMessage();
			if (x_correlation_id != null)
			{
				request_.Headers.TryAddWithoutValidation("x-correlation-id", ConvertToString(x_correlation_id, CultureInfo.InvariantCulture));
			}
			StringContent stringContent = new StringContent(JsonConvert.SerializeObject(body, _settings.Value));
			stringContent.Headers.ContentType = MediaTypeHeaderValue.Parse("application/json");
			request_.Content = stringContent;
			request_.Method = new HttpMethod("POST");
			request_.Headers.Accept.Add(MediaTypeWithQualityHeaderValue.Parse("text/plain"));
			string uriString = stringBuilder.ToString();
			request_.RequestUri = new Uri(uriString, UriKind.RelativeOrAbsolute);
			HttpResponseMessage response_ = await client_.SendAsync(request_, HttpCompletionOption.ResponseHeadersRead, cancellationToken).ConfigureAwait(false);
			bool disposeResponse_ = true;
			try
			{
				Dictionary<string, IEnumerable<string>> headers_ = response_.Headers.ToDictionary((KeyValuePair<string, IEnumerable<string>> h_) => h_.Key, (KeyValuePair<string, IEnumerable<string>> h_) => h_.Value);
				if (response_.Content != null && response_.Content.Headers != null)
				{
					foreach (KeyValuePair<string, IEnumerable<string>> header in response_.Content.Headers)
					{
						headers_[header.Key] = header.Value;
					}
				}
				int status_ = (int)response_.StatusCode;
				if (status_ == 200)
				{
					ObjectResponseResult<StringColibriResponse> objectResponseResult = await ReadObjectResponseAsync<StringColibriResponse>(response_, headers_, cancellationToken).ConfigureAwait(false);
					if (objectResponseResult.Object == null)
					{
						throw new ApiException("Response was null which was not expected.", status_, objectResponseResult.Text, headers_, null);
					}
					return objectResponseResult.Object;
				}
				string text = ((response_.Content != null) ? (await response_.Content.ReadAsStringAsync().ConfigureAwait(false)) : null);
				string response = text;
				throw new ApiException("The HTTP status code of the response was not expected (" + status_ + ").", status_, response, headers_, null);
			}
			finally
			{
				if (disposeResponse_)
				{
					response_.Dispose();
				}
			}
		}
		finally
		{
			if (disposeClient_)
			{
				client_.Dispose();
			}
		}
	}

	public virtual Task<BooleanPublisherResponse> GetBalanceAsync(string x_correlation_id, GetBalanceRequestPublisherRequest body)
	{
		return GetBalanceAsync(x_correlation_id, body, CancellationToken.None);
	}

	public virtual async Task<BooleanPublisherResponse> GetBalanceAsync(string x_correlation_id, GetBalanceRequestPublisherRequest body, CancellationToken cancellationToken)
	{
		StringBuilder stringBuilder = new StringBuilder();
		stringBuilder.Append((BaseUrl != null) ? BaseUrl.TrimEnd('/') : "").Append("/Balance/GetBalance");
		HttpClient client_ = _httpClient;
		bool disposeClient_ = false;
		try
		{
			using HttpRequestMessage request_ = new HttpRequestMessage();
			if (x_correlation_id != null)
			{
				request_.Headers.TryAddWithoutValidation("x-correlation-id", ConvertToString(x_correlation_id, CultureInfo.InvariantCulture));
			}
			StringContent stringContent = new StringContent(JsonConvert.SerializeObject(body, _settings.Value));
			stringContent.Headers.ContentType = MediaTypeHeaderValue.Parse("application/json");
			request_.Content = stringContent;
			request_.Method = new HttpMethod("POST");
			request_.Headers.Accept.Add(MediaTypeWithQualityHeaderValue.Parse("text/plain"));
			string uriString = stringBuilder.ToString();
			request_.RequestUri = new Uri(uriString, UriKind.RelativeOrAbsolute);
			HttpResponseMessage response_ = await client_.SendAsync(request_, HttpCompletionOption.ResponseHeadersRead, cancellationToken).ConfigureAwait(false);
			bool disposeResponse_ = true;
			try
			{
				Dictionary<string, IEnumerable<string>> headers_ = response_.Headers.ToDictionary((KeyValuePair<string, IEnumerable<string>> h_) => h_.Key, (KeyValuePair<string, IEnumerable<string>> h_) => h_.Value);
				if (response_.Content != null && response_.Content.Headers != null)
				{
					foreach (KeyValuePair<string, IEnumerable<string>> header in response_.Content.Headers)
					{
						headers_[header.Key] = header.Value;
					}
				}
				int status_ = (int)response_.StatusCode;
				if (status_ == 200)
				{
					ObjectResponseResult<BooleanPublisherResponse> objectResponseResult = await ReadObjectResponseAsync<BooleanPublisherResponse>(response_, headers_, cancellationToken).ConfigureAwait(false);
					if (objectResponseResult.Object == null)
					{
						throw new ApiException("Response was null which was not expected.", status_, objectResponseResult.Text, headers_, null);
					}
					return objectResponseResult.Object;
				}
				string text = ((response_.Content != null) ? (await response_.Content.ReadAsStringAsync().ConfigureAwait(false)) : null);
				string response = text;
				throw new ApiException("The HTTP status code of the response was not expected (" + status_ + ").", status_, response, headers_, null);
			}
			finally
			{
				if (disposeResponse_)
				{
					response_.Dispose();
				}
			}
		}
		finally
		{
			if (disposeClient_)
			{
				client_.Dispose();
			}
		}
	}

	public virtual Task<GetBalanceResponseColibriResponse> GetBalanceSyncAsync(string x_correlation_id, GetBalancePubRequest body)
	{
		return GetBalanceSyncAsync(x_correlation_id, body, CancellationToken.None);
	}

	public virtual async Task<GetBalanceResponseColibriResponse> GetBalanceSyncAsync(string x_correlation_id, GetBalancePubRequest body, CancellationToken cancellationToken)
	{
		StringBuilder stringBuilder = new StringBuilder();
		stringBuilder.Append((BaseUrl != null) ? BaseUrl.TrimEnd('/') : "").Append("/Balance/GetBalanceSync");
		HttpClient client_ = _httpClient;
		bool disposeClient_ = false;
		try
		{
			using HttpRequestMessage request_ = new HttpRequestMessage();
			if (x_correlation_id != null)
			{
				request_.Headers.TryAddWithoutValidation("x-correlation-id", ConvertToString(x_correlation_id, CultureInfo.InvariantCulture));
			}
			StringContent stringContent = new StringContent(JsonConvert.SerializeObject(body, _settings.Value));
			stringContent.Headers.ContentType = MediaTypeHeaderValue.Parse("application/json");
			request_.Content = stringContent;
			request_.Method = new HttpMethod("POST");
			request_.Headers.Accept.Add(MediaTypeWithQualityHeaderValue.Parse("text/plain"));
			string uriString = stringBuilder.ToString();
			request_.RequestUri = new Uri(uriString, UriKind.RelativeOrAbsolute);
			HttpResponseMessage response_ = await client_.SendAsync(request_, HttpCompletionOption.ResponseHeadersRead, cancellationToken).ConfigureAwait(false);
			bool disposeResponse_ = true;
			try
			{
				Dictionary<string, IEnumerable<string>> headers_ = response_.Headers.ToDictionary((KeyValuePair<string, IEnumerable<string>> h_) => h_.Key, (KeyValuePair<string, IEnumerable<string>> h_) => h_.Value);
				if (response_.Content != null && response_.Content.Headers != null)
				{
					foreach (KeyValuePair<string, IEnumerable<string>> header in response_.Content.Headers)
					{
						headers_[header.Key] = header.Value;
					}
				}
				int status_ = (int)response_.StatusCode;
				if (status_ == 200)
				{
					ObjectResponseResult<GetBalanceResponseColibriResponse> objectResponseResult = await ReadObjectResponseAsync<GetBalanceResponseColibriResponse>(response_, headers_, cancellationToken).ConfigureAwait(false);
					if (objectResponseResult.Object == null)
					{
						throw new ApiException("Response was null which was not expected.", status_, objectResponseResult.Text, headers_, null);
					}
					return objectResponseResult.Object;
				}
				string text = ((response_.Content != null) ? (await response_.Content.ReadAsStringAsync().ConfigureAwait(false)) : null);
				string response = text;
				throw new ApiException("The HTTP status code of the response was not expected (" + status_ + ").", status_, response, headers_, null);
			}
			finally
			{
				if (disposeResponse_)
				{
					response_.Dispose();
				}
			}
		}
		finally
		{
			if (disposeClient_)
			{
				client_.Dispose();
			}
		}
	}

	public virtual Task<GetBalanceResponseColibriResponse> GetBalanceByPhoneAsync(string x_correlation_id, GetBalanceByPhoneRequest body)
	{
		return GetBalanceByPhoneAsync(x_correlation_id, body, CancellationToken.None);
	}

	public virtual async Task<GetBalanceResponseColibriResponse> GetBalanceByPhoneAsync(string x_correlation_id, GetBalanceByPhoneRequest body, CancellationToken cancellationToken)
	{
		StringBuilder stringBuilder = new StringBuilder();
		stringBuilder.Append((BaseUrl != null) ? BaseUrl.TrimEnd('/') : "").Append("/Balance/GetBalanceByPhone");
		HttpClient client_ = _httpClient;
		bool disposeClient_ = false;
		try
		{
			using HttpRequestMessage request_ = new HttpRequestMessage();
			if (x_correlation_id != null)
			{
				request_.Headers.TryAddWithoutValidation("x-correlation-id", ConvertToString(x_correlation_id, CultureInfo.InvariantCulture));
			}
			StringContent stringContent = new StringContent(JsonConvert.SerializeObject(body, _settings.Value));
			stringContent.Headers.ContentType = MediaTypeHeaderValue.Parse("application/json");
			request_.Content = stringContent;
			request_.Method = new HttpMethod("POST");
			request_.Headers.Accept.Add(MediaTypeWithQualityHeaderValue.Parse("text/plain"));
			string uriString = stringBuilder.ToString();
			request_.RequestUri = new Uri(uriString, UriKind.RelativeOrAbsolute);
			HttpResponseMessage response_ = await client_.SendAsync(request_, HttpCompletionOption.ResponseHeadersRead, cancellationToken).ConfigureAwait(false);
			bool disposeResponse_ = true;
			try
			{
				Dictionary<string, IEnumerable<string>> headers_ = response_.Headers.ToDictionary((KeyValuePair<string, IEnumerable<string>> h_) => h_.Key, (KeyValuePair<string, IEnumerable<string>> h_) => h_.Value);
				if (response_.Content != null && response_.Content.Headers != null)
				{
					foreach (KeyValuePair<string, IEnumerable<string>> header in response_.Content.Headers)
					{
						headers_[header.Key] = header.Value;
					}
				}
				int status_ = (int)response_.StatusCode;
				if (status_ == 200)
				{
					ObjectResponseResult<GetBalanceResponseColibriResponse> objectResponseResult = await ReadObjectResponseAsync<GetBalanceResponseColibriResponse>(response_, headers_, cancellationToken).ConfigureAwait(false);
					if (objectResponseResult.Object == null)
					{
						throw new ApiException("Response was null which was not expected.", status_, objectResponseResult.Text, headers_, null);
					}
					return objectResponseResult.Object;
				}
				string text = ((response_.Content != null) ? (await response_.Content.ReadAsStringAsync().ConfigureAwait(false)) : null);
				string response = text;
				throw new ApiException("The HTTP status code of the response was not expected (" + status_ + ").", status_, response, headers_, null);
			}
			finally
			{
				if (disposeResponse_)
				{
					response_.Dispose();
				}
			}
		}
		finally
		{
			if (disposeClient_)
			{
				client_.Dispose();
			}
		}
	}

	public virtual Task<BooleanPublisherResponse> GetCardStatusAsync(string x_correlation_id, GetCardRequestPublisherRequest body)
	{
		return GetCardStatusAsync(x_correlation_id, body, CancellationToken.None);
	}

	public virtual async Task<BooleanPublisherResponse> GetCardStatusAsync(string x_correlation_id, GetCardRequestPublisherRequest body, CancellationToken cancellationToken)
	{
		StringBuilder stringBuilder = new StringBuilder();
		stringBuilder.Append((BaseUrl != null) ? BaseUrl.TrimEnd('/') : "").Append("/Cards/GetCardStatus");
		HttpClient client_ = _httpClient;
		bool disposeClient_ = false;
		try
		{
			using HttpRequestMessage request_ = new HttpRequestMessage();
			if (x_correlation_id != null)
			{
				request_.Headers.TryAddWithoutValidation("x-correlation-id", ConvertToString(x_correlation_id, CultureInfo.InvariantCulture));
			}
			StringContent stringContent = new StringContent(JsonConvert.SerializeObject(body, _settings.Value));
			stringContent.Headers.ContentType = MediaTypeHeaderValue.Parse("application/json");
			request_.Content = stringContent;
			request_.Method = new HttpMethod("POST");
			request_.Headers.Accept.Add(MediaTypeWithQualityHeaderValue.Parse("text/plain"));
			string uriString = stringBuilder.ToString();
			request_.RequestUri = new Uri(uriString, UriKind.RelativeOrAbsolute);
			HttpResponseMessage response_ = await client_.SendAsync(request_, HttpCompletionOption.ResponseHeadersRead, cancellationToken).ConfigureAwait(false);
			bool disposeResponse_ = true;
			try
			{
				Dictionary<string, IEnumerable<string>> headers_ = response_.Headers.ToDictionary((KeyValuePair<string, IEnumerable<string>> h_) => h_.Key, (KeyValuePair<string, IEnumerable<string>> h_) => h_.Value);
				if (response_.Content != null && response_.Content.Headers != null)
				{
					foreach (KeyValuePair<string, IEnumerable<string>> header in response_.Content.Headers)
					{
						headers_[header.Key] = header.Value;
					}
				}
				int status_ = (int)response_.StatusCode;
				if (status_ == 200)
				{
					ObjectResponseResult<BooleanPublisherResponse> objectResponseResult = await ReadObjectResponseAsync<BooleanPublisherResponse>(response_, headers_, cancellationToken).ConfigureAwait(false);
					if (objectResponseResult.Object == null)
					{
						throw new ApiException("Response was null which was not expected.", status_, objectResponseResult.Text, headers_, null);
					}
					return objectResponseResult.Object;
				}
				string text = ((response_.Content != null) ? (await response_.Content.ReadAsStringAsync().ConfigureAwait(false)) : null);
				string response = text;
				throw new ApiException("The HTTP status code of the response was not expected (" + status_ + ").", status_, response, headers_, null);
			}
			finally
			{
				if (disposeResponse_)
				{
					response_.Dispose();
				}
			}
		}
		finally
		{
			if (disposeClient_)
			{
				client_.Dispose();
			}
		}
	}

	public virtual Task<BooleanColibriResponse> ActivateCardStatusAsync(string x_correlation_id, ChangeCardStatusRequestCore body)
	{
		return ActivateCardStatusAsync(x_correlation_id, body, CancellationToken.None);
	}

	public virtual async Task<BooleanColibriResponse> ActivateCardStatusAsync(string x_correlation_id, ChangeCardStatusRequestCore body, CancellationToken cancellationToken)
	{
		StringBuilder stringBuilder = new StringBuilder();
		stringBuilder.Append((BaseUrl != null) ? BaseUrl.TrimEnd('/') : "").Append("/Cards/ActivateCardStatus");
		HttpClient client_ = _httpClient;
		bool disposeClient_ = false;
		try
		{
			using HttpRequestMessage request_ = new HttpRequestMessage();
			if (x_correlation_id != null)
			{
				request_.Headers.TryAddWithoutValidation("x-correlation-id", ConvertToString(x_correlation_id, CultureInfo.InvariantCulture));
			}
			StringContent stringContent = new StringContent(JsonConvert.SerializeObject(body, _settings.Value));
			stringContent.Headers.ContentType = MediaTypeHeaderValue.Parse("application/json");
			request_.Content = stringContent;
			request_.Method = new HttpMethod("POST");
			request_.Headers.Accept.Add(MediaTypeWithQualityHeaderValue.Parse("text/plain"));
			string uriString = stringBuilder.ToString();
			request_.RequestUri = new Uri(uriString, UriKind.RelativeOrAbsolute);
			HttpResponseMessage response_ = await client_.SendAsync(request_, HttpCompletionOption.ResponseHeadersRead, cancellationToken).ConfigureAwait(false);
			bool disposeResponse_ = true;
			try
			{
				Dictionary<string, IEnumerable<string>> headers_ = response_.Headers.ToDictionary((KeyValuePair<string, IEnumerable<string>> h_) => h_.Key, (KeyValuePair<string, IEnumerable<string>> h_) => h_.Value);
				if (response_.Content != null && response_.Content.Headers != null)
				{
					foreach (KeyValuePair<string, IEnumerable<string>> header in response_.Content.Headers)
					{
						headers_[header.Key] = header.Value;
					}
				}
				int status_ = (int)response_.StatusCode;
				if (status_ == 200)
				{
					ObjectResponseResult<BooleanColibriResponse> objectResponseResult = await ReadObjectResponseAsync<BooleanColibriResponse>(response_, headers_, cancellationToken).ConfigureAwait(false);
					if (objectResponseResult.Object == null)
					{
						throw new ApiException("Response was null which was not expected.", status_, objectResponseResult.Text, headers_, null);
					}
					return objectResponseResult.Object;
				}
				string text = ((response_.Content != null) ? (await response_.Content.ReadAsStringAsync().ConfigureAwait(false)) : null);
				string response = text;
				throw new ApiException("The HTTP status code of the response was not expected (" + status_ + ").", status_, response, headers_, null);
			}
			finally
			{
				if (disposeResponse_)
				{
					response_.Dispose();
				}
			}
		}
		finally
		{
			if (disposeClient_)
			{
				client_.Dispose();
			}
		}
	}

	public virtual Task<BooleanColibriResponse> LockCardStatusAsync(string x_correlation_id, ChangeCardStatusRequestCore body)
	{
		return LockCardStatusAsync(x_correlation_id, body, CancellationToken.None);
	}

	public virtual async Task<BooleanColibriResponse> LockCardStatusAsync(string x_correlation_id, ChangeCardStatusRequestCore body, CancellationToken cancellationToken)
	{
		StringBuilder stringBuilder = new StringBuilder();
		stringBuilder.Append((BaseUrl != null) ? BaseUrl.TrimEnd('/') : "").Append("/Cards/LockCardStatus");
		HttpClient client_ = _httpClient;
		bool disposeClient_ = false;
		try
		{
			using HttpRequestMessage request_ = new HttpRequestMessage();
			if (x_correlation_id != null)
			{
				request_.Headers.TryAddWithoutValidation("x-correlation-id", ConvertToString(x_correlation_id, CultureInfo.InvariantCulture));
			}
			StringContent stringContent = new StringContent(JsonConvert.SerializeObject(body, _settings.Value));
			stringContent.Headers.ContentType = MediaTypeHeaderValue.Parse("application/json");
			request_.Content = stringContent;
			request_.Method = new HttpMethod("POST");
			request_.Headers.Accept.Add(MediaTypeWithQualityHeaderValue.Parse("text/plain"));
			string uriString = stringBuilder.ToString();
			request_.RequestUri = new Uri(uriString, UriKind.RelativeOrAbsolute);
			HttpResponseMessage response_ = await client_.SendAsync(request_, HttpCompletionOption.ResponseHeadersRead, cancellationToken).ConfigureAwait(false);
			bool disposeResponse_ = true;
			try
			{
				Dictionary<string, IEnumerable<string>> headers_ = response_.Headers.ToDictionary((KeyValuePair<string, IEnumerable<string>> h_) => h_.Key, (KeyValuePair<string, IEnumerable<string>> h_) => h_.Value);
				if (response_.Content != null && response_.Content.Headers != null)
				{
					foreach (KeyValuePair<string, IEnumerable<string>> header in response_.Content.Headers)
					{
						headers_[header.Key] = header.Value;
					}
				}
				int status_ = (int)response_.StatusCode;
				if (status_ == 200)
				{
					ObjectResponseResult<BooleanColibriResponse> objectResponseResult = await ReadObjectResponseAsync<BooleanColibriResponse>(response_, headers_, cancellationToken).ConfigureAwait(false);
					if (objectResponseResult.Object == null)
					{
						throw new ApiException("Response was null which was not expected.", status_, objectResponseResult.Text, headers_, null);
					}
					return objectResponseResult.Object;
				}
				string text = ((response_.Content != null) ? (await response_.Content.ReadAsStringAsync().ConfigureAwait(false)) : null);
				string response = text;
				throw new ApiException("The HTTP status code of the response was not expected (" + status_ + ").", status_, response, headers_, null);
			}
			finally
			{
				if (disposeResponse_)
				{
					response_.Dispose();
				}
			}
		}
		finally
		{
			if (disposeClient_)
			{
				client_.Dispose();
			}
		}
	}

	public virtual Task<GetCardResponseColibriResponse> GetCardAsync(string tokenCard, string x_correlation_id)
	{
		return GetCardAsync(tokenCard, x_correlation_id, CancellationToken.None);
	}

	public virtual async Task<GetCardResponseColibriResponse> GetCardAsync(string tokenCard, string x_correlation_id, CancellationToken cancellationToken)
	{
		if (tokenCard == null)
		{
			throw new ArgumentNullException("tokenCard");
		}
		StringBuilder stringBuilder = new StringBuilder();
		stringBuilder.Append((BaseUrl != null) ? BaseUrl.TrimEnd('/') : "").Append("/Cards/GetCard?");
		stringBuilder.Append(Uri.EscapeDataString("TokenCard") + "=").Append(Uri.EscapeDataString(ConvertToString(tokenCard, CultureInfo.InvariantCulture))).Append("&");
		stringBuilder.Length--;
		HttpClient client_ = _httpClient;
		bool disposeClient_ = false;
		try
		{
			using HttpRequestMessage request_ = new HttpRequestMessage();
			if (x_correlation_id != null)
			{
				request_.Headers.TryAddWithoutValidation("x-correlation-id", ConvertToString(x_correlation_id, CultureInfo.InvariantCulture));
			}
			request_.Method = new HttpMethod("GET");
			request_.Headers.Accept.Add(MediaTypeWithQualityHeaderValue.Parse("text/plain"));
			string uriString = stringBuilder.ToString();
			request_.RequestUri = new Uri(uriString, UriKind.RelativeOrAbsolute);
			HttpResponseMessage response_ = await client_.SendAsync(request_, HttpCompletionOption.ResponseHeadersRead, cancellationToken).ConfigureAwait(false);
			bool disposeResponse_ = true;
			try
			{
				Dictionary<string, IEnumerable<string>> headers_ = response_.Headers.ToDictionary((KeyValuePair<string, IEnumerable<string>> h_) => h_.Key, (KeyValuePair<string, IEnumerable<string>> h_) => h_.Value);
				if (response_.Content != null && response_.Content.Headers != null)
				{
					foreach (KeyValuePair<string, IEnumerable<string>> header in response_.Content.Headers)
					{
						headers_[header.Key] = header.Value;
					}
				}
				int status_ = (int)response_.StatusCode;
				if (status_ == 200)
				{
					ObjectResponseResult<GetCardResponseColibriResponse> objectResponseResult = await ReadObjectResponseAsync<GetCardResponseColibriResponse>(response_, headers_, cancellationToken).ConfigureAwait(false);
					if (objectResponseResult.Object == null)
					{
						throw new ApiException("Response was null which was not expected.", status_, objectResponseResult.Text, headers_, null);
					}
					return objectResponseResult.Object;
				}
				string text = ((response_.Content != null) ? (await response_.Content.ReadAsStringAsync().ConfigureAwait(false)) : null);
				string response = text;
				throw new ApiException("The HTTP status code of the response was not expected (" + status_ + ").", status_, response, headers_, null);
			}
			finally
			{
				if (disposeResponse_)
				{
					response_.Dispose();
				}
			}
		}
		finally
		{
			if (disposeClient_)
			{
				client_.Dispose();
			}
		}
	}

	public virtual Task<RegisterCardResponseColibriResponse> RegisterAsync(string x_correlation_id, AddCardRequest body)
	{
		return RegisterAsync(x_correlation_id, body, CancellationToken.None);
	}

	public virtual async Task<RegisterCardResponseColibriResponse> RegisterAsync(string x_correlation_id, AddCardRequest body, CancellationToken cancellationToken)
	{
		StringBuilder stringBuilder = new StringBuilder();
		stringBuilder.Append((BaseUrl != null) ? BaseUrl.TrimEnd('/') : "").Append("/Cards/Register");
		HttpClient client_ = _httpClient;
		bool disposeClient_ = false;
		try
		{
			using HttpRequestMessage request_ = new HttpRequestMessage();
			if (x_correlation_id != null)
			{
				request_.Headers.TryAddWithoutValidation("x-correlation-id", ConvertToString(x_correlation_id, CultureInfo.InvariantCulture));
			}
			StringContent stringContent = new StringContent(JsonConvert.SerializeObject(body, _settings.Value));
			stringContent.Headers.ContentType = MediaTypeHeaderValue.Parse("application/json");
			request_.Content = stringContent;
			request_.Method = new HttpMethod("POST");
			request_.Headers.Accept.Add(MediaTypeWithQualityHeaderValue.Parse("text/plain"));
			string uriString = stringBuilder.ToString();
			request_.RequestUri = new Uri(uriString, UriKind.RelativeOrAbsolute);
			HttpResponseMessage response_ = await client_.SendAsync(request_, HttpCompletionOption.ResponseHeadersRead, cancellationToken).ConfigureAwait(false);
			bool disposeResponse_ = true;
			try
			{
				Dictionary<string, IEnumerable<string>> headers_ = response_.Headers.ToDictionary((KeyValuePair<string, IEnumerable<string>> h_) => h_.Key, (KeyValuePair<string, IEnumerable<string>> h_) => h_.Value);
				if (response_.Content != null && response_.Content.Headers != null)
				{
					foreach (KeyValuePair<string, IEnumerable<string>> header in response_.Content.Headers)
					{
						headers_[header.Key] = header.Value;
					}
				}
				int status_ = (int)response_.StatusCode;
				if (status_ == 200)
				{
					ObjectResponseResult<RegisterCardResponseColibriResponse> objectResponseResult = await ReadObjectResponseAsync<RegisterCardResponseColibriResponse>(response_, headers_, cancellationToken).ConfigureAwait(false);
					if (objectResponseResult.Object == null)
					{
						throw new ApiException("Response was null which was not expected.", status_, objectResponseResult.Text, headers_, null);
					}
					return objectResponseResult.Object;
				}
				string text = ((response_.Content != null) ? (await response_.Content.ReadAsStringAsync().ConfigureAwait(false)) : null);
				string response = text;
				throw new ApiException("The HTTP status code of the response was not expected (" + status_ + ").", status_, response, headers_, null);
			}
			finally
			{
				if (disposeResponse_)
				{
					response_.Dispose();
				}
			}
		}
		finally
		{
			if (disposeClient_)
			{
				client_.Dispose();
			}
		}
	}

	public virtual Task<ResponseDataRenominationListColibriResponse> GetCurrentDayDataCardForRenominationAsync(string x_correlation_id)
	{
		return GetCurrentDayDataCardForRenominationAsync(x_correlation_id, CancellationToken.None);
	}

	public virtual async Task<ResponseDataRenominationListColibriResponse> GetCurrentDayDataCardForRenominationAsync(string x_correlation_id, CancellationToken cancellationToken)
	{
		StringBuilder stringBuilder = new StringBuilder();
		stringBuilder.Append((BaseUrl != null) ? BaseUrl.TrimEnd('/') : "").Append("/Cards/GetCurrentDayDataCardForRenomination");
		HttpClient client_ = _httpClient;
		bool disposeClient_ = false;
		try
		{
			using HttpRequestMessage request_ = new HttpRequestMessage();
			if (x_correlation_id != null)
			{
				request_.Headers.TryAddWithoutValidation("x-correlation-id", ConvertToString(x_correlation_id, CultureInfo.InvariantCulture));
			}
			request_.Method = new HttpMethod("GET");
			request_.Headers.Accept.Add(MediaTypeWithQualityHeaderValue.Parse("text/plain"));
			string uriString = stringBuilder.ToString();
			request_.RequestUri = new Uri(uriString, UriKind.RelativeOrAbsolute);
			HttpResponseMessage response_ = await client_.SendAsync(request_, HttpCompletionOption.ResponseHeadersRead, cancellationToken).ConfigureAwait(false);
			bool disposeResponse_ = true;
			try
			{
				Dictionary<string, IEnumerable<string>> headers_ = response_.Headers.ToDictionary((KeyValuePair<string, IEnumerable<string>> h_) => h_.Key, (KeyValuePair<string, IEnumerable<string>> h_) => h_.Value);
				if (response_.Content != null && response_.Content.Headers != null)
				{
					foreach (KeyValuePair<string, IEnumerable<string>> header in response_.Content.Headers)
					{
						headers_[header.Key] = header.Value;
					}
				}
				int status_ = (int)response_.StatusCode;
				if (status_ == 200)
				{
					ObjectResponseResult<ResponseDataRenominationListColibriResponse> objectResponseResult = await ReadObjectResponseAsync<ResponseDataRenominationListColibriResponse>(response_, headers_, cancellationToken).ConfigureAwait(false);
					if (objectResponseResult.Object == null)
					{
						throw new ApiException("Response was null which was not expected.", status_, objectResponseResult.Text, headers_, null);
					}
					return objectResponseResult.Object;
				}
				string text = ((response_.Content != null) ? (await response_.Content.ReadAsStringAsync().ConfigureAwait(false)) : null);
				string response = text;
				throw new ApiException("The HTTP status code of the response was not expected (" + status_ + ").", status_, response, headers_, null);
			}
			finally
			{
				if (disposeResponse_)
				{
					response_.Dispose();
				}
			}
		}
		finally
		{
			if (disposeClient_)
			{
				client_.Dispose();
			}
		}
	}

	public virtual Task<BooleanColibriResponse> UpdateFolioRenominationAsync(string x_correlation_id, UpdateFolioRenomination body)
	{
		return UpdateFolioRenominationAsync(x_correlation_id, body, CancellationToken.None);
	}

	public virtual async Task<BooleanColibriResponse> UpdateFolioRenominationAsync(string x_correlation_id, UpdateFolioRenomination body, CancellationToken cancellationToken)
	{
		StringBuilder stringBuilder = new StringBuilder();
		stringBuilder.Append((BaseUrl != null) ? BaseUrl.TrimEnd('/') : "").Append("/Cards/UpdateFolioRenomination");
		HttpClient client_ = _httpClient;
		bool disposeClient_ = false;
		try
		{
			using HttpRequestMessage request_ = new HttpRequestMessage();
			if (x_correlation_id != null)
			{
				request_.Headers.TryAddWithoutValidation("x-correlation-id", ConvertToString(x_correlation_id, CultureInfo.InvariantCulture));
			}
			StringContent stringContent = new StringContent(JsonConvert.SerializeObject(body, _settings.Value));
			stringContent.Headers.ContentType = MediaTypeHeaderValue.Parse("application/json");
			request_.Content = stringContent;
			request_.Method = new HttpMethod("POST");
			request_.Headers.Accept.Add(MediaTypeWithQualityHeaderValue.Parse("text/plain"));
			string uriString = stringBuilder.ToString();
			request_.RequestUri = new Uri(uriString, UriKind.RelativeOrAbsolute);
			HttpResponseMessage response_ = await client_.SendAsync(request_, HttpCompletionOption.ResponseHeadersRead, cancellationToken).ConfigureAwait(false);
			bool disposeResponse_ = true;
			try
			{
				Dictionary<string, IEnumerable<string>> headers_ = response_.Headers.ToDictionary((KeyValuePair<string, IEnumerable<string>> h_) => h_.Key, (KeyValuePair<string, IEnumerable<string>> h_) => h_.Value);
				if (response_.Content != null && response_.Content.Headers != null)
				{
					foreach (KeyValuePair<string, IEnumerable<string>> header in response_.Content.Headers)
					{
						headers_[header.Key] = header.Value;
					}
				}
				int status_ = (int)response_.StatusCode;
				if (status_ == 200)
				{
					ObjectResponseResult<BooleanColibriResponse> objectResponseResult = await ReadObjectResponseAsync<BooleanColibriResponse>(response_, headers_, cancellationToken).ConfigureAwait(false);
					if (objectResponseResult.Object == null)
					{
						throw new ApiException("Response was null which was not expected.", status_, objectResponseResult.Text, headers_, null);
					}
					return objectResponseResult.Object;
				}
				string text = ((response_.Content != null) ? (await response_.Content.ReadAsStringAsync().ConfigureAwait(false)) : null);
				string response = text;
				throw new ApiException("The HTTP status code of the response was not expected (" + status_ + ").", status_, response, headers_, null);
			}
			finally
			{
				if (disposeResponse_)
				{
					response_.Dispose();
				}
			}
		}
		finally
		{
			if (disposeClient_)
			{
				client_.Dispose();
			}
		}
	}

	public virtual Task HealthAsync()
	{
		return HealthAsync(CancellationToken.None);
	}

	public virtual async Task HealthAsync(CancellationToken cancellationToken)
	{
		StringBuilder stringBuilder = new StringBuilder();
		stringBuilder.Append((BaseUrl != null) ? BaseUrl.TrimEnd('/') : "").Append("/health");
		HttpClient client_ = _httpClient;
		bool disposeClient_ = false;
		try
		{
			using HttpRequestMessage request_ = new HttpRequestMessage();
			request_.Method = new HttpMethod("GET");
			string uriString = stringBuilder.ToString();
			request_.RequestUri = new Uri(uriString, UriKind.RelativeOrAbsolute);
			HttpResponseMessage response_ = await client_.SendAsync(request_, HttpCompletionOption.ResponseHeadersRead, cancellationToken).ConfigureAwait(false);
			bool disposeResponse_ = true;
			try
			{
				Dictionary<string, IEnumerable<string>> headers_ = response_.Headers.ToDictionary((KeyValuePair<string, IEnumerable<string>> h_) => h_.Key, (KeyValuePair<string, IEnumerable<string>> h_) => h_.Value);
				if (response_.Content != null && response_.Content.Headers != null)
				{
					foreach (KeyValuePair<string, IEnumerable<string>> header in response_.Content.Headers)
					{
						headers_[header.Key] = header.Value;
					}
				}
				int status_ = (int)response_.StatusCode;
				if (status_ == 200)
				{
					return;
				}
				string text = ((response_.Content != null) ? (await response_.Content.ReadAsStringAsync().ConfigureAwait(false)) : null);
				string response = text;
				throw new ApiException("The HTTP status code of the response was not expected (" + status_ + ").", status_, response, headers_, null);
			}
			finally
			{
				if (disposeResponse_)
				{
					response_.Dispose();
				}
			}
		}
		finally
		{
			if (disposeClient_)
			{
				client_.Dispose();
			}
		}
	}

	public virtual Task<BooleanPublisherResponse> GetCurrentDayMovementsAsync(string x_correlation_id, GetCurrentDayMovementsRequestPublisherRequest body)
	{
		return GetCurrentDayMovementsAsync(x_correlation_id, body, CancellationToken.None);
	}

	public virtual async Task<BooleanPublisherResponse> GetCurrentDayMovementsAsync(string x_correlation_id, GetCurrentDayMovementsRequestPublisherRequest body, CancellationToken cancellationToken)
	{
		StringBuilder stringBuilder = new StringBuilder();
		stringBuilder.Append((BaseUrl != null) ? BaseUrl.TrimEnd('/') : "").Append("/Movements/GetCurrentDayMovements");
		HttpClient client_ = _httpClient;
		bool disposeClient_ = false;
		try
		{
			using HttpRequestMessage request_ = new HttpRequestMessage();
			if (x_correlation_id != null)
			{
				request_.Headers.TryAddWithoutValidation("x-correlation-id", ConvertToString(x_correlation_id, CultureInfo.InvariantCulture));
			}
			StringContent stringContent = new StringContent(JsonConvert.SerializeObject(body, _settings.Value));
			stringContent.Headers.ContentType = MediaTypeHeaderValue.Parse("application/json");
			request_.Content = stringContent;
			request_.Method = new HttpMethod("POST");
			request_.Headers.Accept.Add(MediaTypeWithQualityHeaderValue.Parse("text/plain"));
			string uriString = stringBuilder.ToString();
			request_.RequestUri = new Uri(uriString, UriKind.RelativeOrAbsolute);
			HttpResponseMessage response_ = await client_.SendAsync(request_, HttpCompletionOption.ResponseHeadersRead, cancellationToken).ConfigureAwait(false);
			bool disposeResponse_ = true;
			try
			{
				Dictionary<string, IEnumerable<string>> headers_ = response_.Headers.ToDictionary((KeyValuePair<string, IEnumerable<string>> h_) => h_.Key, (KeyValuePair<string, IEnumerable<string>> h_) => h_.Value);
				if (response_.Content != null && response_.Content.Headers != null)
				{
					foreach (KeyValuePair<string, IEnumerable<string>> header in response_.Content.Headers)
					{
						headers_[header.Key] = header.Value;
					}
				}
				int status_ = (int)response_.StatusCode;
				if (status_ == 200)
				{
					ObjectResponseResult<BooleanPublisherResponse> objectResponseResult = await ReadObjectResponseAsync<BooleanPublisherResponse>(response_, headers_, cancellationToken).ConfigureAwait(false);
					if (objectResponseResult.Object == null)
					{
						throw new ApiException("Response was null which was not expected.", status_, objectResponseResult.Text, headers_, null);
					}
					return objectResponseResult.Object;
				}
				string text = ((response_.Content != null) ? (await response_.Content.ReadAsStringAsync().ConfigureAwait(false)) : null);
				string response = text;
				throw new ApiException("The HTTP status code of the response was not expected (" + status_ + ").", status_, response, headers_, null);
			}
			finally
			{
				if (disposeResponse_)
				{
					response_.Dispose();
				}
			}
		}
		finally
		{
			if (disposeClient_)
			{
				client_.Dispose();
			}
		}
	}

	public virtual Task<BooleanPublisherResponse> GetMovementsAsync(string x_correlation_id, GetMovementsRequestPublisherRequest body)
	{
		return GetMovementsAsync(x_correlation_id, body, CancellationToken.None);
	}

	public virtual async Task<BooleanPublisherResponse> GetMovementsAsync(string x_correlation_id, GetMovementsRequestPublisherRequest body, CancellationToken cancellationToken)
	{
		StringBuilder stringBuilder = new StringBuilder();
		stringBuilder.Append((BaseUrl != null) ? BaseUrl.TrimEnd('/') : "").Append("/Movements/GetMovements");
		HttpClient client_ = _httpClient;
		bool disposeClient_ = false;
		try
		{
			using HttpRequestMessage request_ = new HttpRequestMessage();
			if (x_correlation_id != null)
			{
				request_.Headers.TryAddWithoutValidation("x-correlation-id", ConvertToString(x_correlation_id, CultureInfo.InvariantCulture));
			}
			StringContent stringContent = new StringContent(JsonConvert.SerializeObject(body, _settings.Value));
			stringContent.Headers.ContentType = MediaTypeHeaderValue.Parse("application/json");
			request_.Content = stringContent;
			request_.Method = new HttpMethod("POST");
			request_.Headers.Accept.Add(MediaTypeWithQualityHeaderValue.Parse("text/plain"));
			string uriString = stringBuilder.ToString();
			request_.RequestUri = new Uri(uriString, UriKind.RelativeOrAbsolute);
			HttpResponseMessage response_ = await client_.SendAsync(request_, HttpCompletionOption.ResponseHeadersRead, cancellationToken).ConfigureAwait(false);
			bool disposeResponse_ = true;
			try
			{
				Dictionary<string, IEnumerable<string>> headers_ = response_.Headers.ToDictionary((KeyValuePair<string, IEnumerable<string>> h_) => h_.Key, (KeyValuePair<string, IEnumerable<string>> h_) => h_.Value);
				if (response_.Content != null && response_.Content.Headers != null)
				{
					foreach (KeyValuePair<string, IEnumerable<string>> header in response_.Content.Headers)
					{
						headers_[header.Key] = header.Value;
					}
				}
				int status_ = (int)response_.StatusCode;
				if (status_ == 200)
				{
					ObjectResponseResult<BooleanPublisherResponse> objectResponseResult = await ReadObjectResponseAsync<BooleanPublisherResponse>(response_, headers_, cancellationToken).ConfigureAwait(false);
					if (objectResponseResult.Object == null)
					{
						throw new ApiException("Response was null which was not expected.", status_, objectResponseResult.Text, headers_, null);
					}
					return objectResponseResult.Object;
				}
				string text = ((response_.Content != null) ? (await response_.Content.ReadAsStringAsync().ConfigureAwait(false)) : null);
				string response = text;
				throw new ApiException("The HTTP status code of the response was not expected (" + status_ + ").", status_, response, headers_, null);
			}
			finally
			{
				if (disposeResponse_)
				{
					response_.Dispose();
				}
			}
		}
		finally
		{
			if (disposeClient_)
			{
				client_.Dispose();
			}
		}
	}

	public virtual Task<RegisterNotificationResponseColibriResponse> RegisterTokenDeviceAsync(string x_correlation_id, RegisterDeviceIdRequest body)
	{
		return RegisterTokenDeviceAsync(x_correlation_id, body, CancellationToken.None);
	}

	public virtual async Task<RegisterNotificationResponseColibriResponse> RegisterTokenDeviceAsync(string x_correlation_id, RegisterDeviceIdRequest body, CancellationToken cancellationToken)
	{
		StringBuilder stringBuilder = new StringBuilder();
		stringBuilder.Append((BaseUrl != null) ? BaseUrl.TrimEnd('/') : "").Append("/Notifications/RegisterTokenDevice");
		HttpClient client_ = _httpClient;
		bool disposeClient_ = false;
		try
		{
			using HttpRequestMessage request_ = new HttpRequestMessage();
			if (x_correlation_id != null)
			{
				request_.Headers.TryAddWithoutValidation("x-correlation-id", ConvertToString(x_correlation_id, CultureInfo.InvariantCulture));
			}
			StringContent stringContent = new StringContent(JsonConvert.SerializeObject(body, _settings.Value));
			stringContent.Headers.ContentType = MediaTypeHeaderValue.Parse("application/json");
			request_.Content = stringContent;
			request_.Method = new HttpMethod("POST");
			request_.Headers.Accept.Add(MediaTypeWithQualityHeaderValue.Parse("text/plain"));
			string uriString = stringBuilder.ToString();
			request_.RequestUri = new Uri(uriString, UriKind.RelativeOrAbsolute);
			HttpResponseMessage response_ = await client_.SendAsync(request_, HttpCompletionOption.ResponseHeadersRead, cancellationToken).ConfigureAwait(false);
			bool disposeResponse_ = true;
			try
			{
				Dictionary<string, IEnumerable<string>> headers_ = response_.Headers.ToDictionary((KeyValuePair<string, IEnumerable<string>> h_) => h_.Key, (KeyValuePair<string, IEnumerable<string>> h_) => h_.Value);
				if (response_.Content != null && response_.Content.Headers != null)
				{
					foreach (KeyValuePair<string, IEnumerable<string>> header in response_.Content.Headers)
					{
						headers_[header.Key] = header.Value;
					}
				}
				int status_ = (int)response_.StatusCode;
				if (status_ == 200)
				{
					ObjectResponseResult<RegisterNotificationResponseColibriResponse> objectResponseResult = await ReadObjectResponseAsync<RegisterNotificationResponseColibriResponse>(response_, headers_, cancellationToken).ConfigureAwait(false);
					if (objectResponseResult.Object == null)
					{
						throw new ApiException("Response was null which was not expected.", status_, objectResponseResult.Text, headers_, null);
					}
					return objectResponseResult.Object;
				}
				string text = ((response_.Content != null) ? (await response_.Content.ReadAsStringAsync().ConfigureAwait(false)) : null);
				string response = text;
				throw new ApiException("The HTTP status code of the response was not expected (" + status_ + ").", status_, response, headers_, null);
			}
			finally
			{
				if (disposeResponse_)
				{
					response_.Dispose();
				}
			}
		}
		finally
		{
			if (disposeClient_)
			{
				client_.Dispose();
			}
		}
	}

	public virtual Task<RegisterNotificationResponseColibriResponse> UpdatePushNotificationAsync(string x_correlation_id, UpdatePushNotificationRequest body)
	{
		return UpdatePushNotificationAsync(x_correlation_id, body, CancellationToken.None);
	}

	public virtual async Task<RegisterNotificationResponseColibriResponse> UpdatePushNotificationAsync(string x_correlation_id, UpdatePushNotificationRequest body, CancellationToken cancellationToken)
	{
		StringBuilder stringBuilder = new StringBuilder();
		stringBuilder.Append((BaseUrl != null) ? BaseUrl.TrimEnd('/') : "").Append("/Notifications/UpdatePushNotification");
		HttpClient client_ = _httpClient;
		bool disposeClient_ = false;
		try
		{
			using HttpRequestMessage request_ = new HttpRequestMessage();
			if (x_correlation_id != null)
			{
				request_.Headers.TryAddWithoutValidation("x-correlation-id", ConvertToString(x_correlation_id, CultureInfo.InvariantCulture));
			}
			StringContent stringContent = new StringContent(JsonConvert.SerializeObject(body, _settings.Value));
			stringContent.Headers.ContentType = MediaTypeHeaderValue.Parse("application/json");
			request_.Content = stringContent;
			request_.Method = new HttpMethod("PUT");
			request_.Headers.Accept.Add(MediaTypeWithQualityHeaderValue.Parse("text/plain"));
			string uriString = stringBuilder.ToString();
			request_.RequestUri = new Uri(uriString, UriKind.RelativeOrAbsolute);
			HttpResponseMessage response_ = await client_.SendAsync(request_, HttpCompletionOption.ResponseHeadersRead, cancellationToken).ConfigureAwait(false);
			bool disposeResponse_ = true;
			try
			{
				Dictionary<string, IEnumerable<string>> headers_ = response_.Headers.ToDictionary((KeyValuePair<string, IEnumerable<string>> h_) => h_.Key, (KeyValuePair<string, IEnumerable<string>> h_) => h_.Value);
				if (response_.Content != null && response_.Content.Headers != null)
				{
					foreach (KeyValuePair<string, IEnumerable<string>> header in response_.Content.Headers)
					{
						headers_[header.Key] = header.Value;
					}
				}
				int status_ = (int)response_.StatusCode;
				if (status_ == 200)
				{
					ObjectResponseResult<RegisterNotificationResponseColibriResponse> objectResponseResult = await ReadObjectResponseAsync<RegisterNotificationResponseColibriResponse>(response_, headers_, cancellationToken).ConfigureAwait(false);
					if (objectResponseResult.Object == null)
					{
						throw new ApiException("Response was null which was not expected.", status_, objectResponseResult.Text, headers_, null);
					}
					return objectResponseResult.Object;
				}
				string text = ((response_.Content != null) ? (await response_.Content.ReadAsStringAsync().ConfigureAwait(false)) : null);
				string response = text;
				throw new ApiException("The HTTP status code of the response was not expected (" + status_ + ").", status_, response, headers_, null);
			}
			finally
			{
				if (disposeResponse_)
				{
					response_.Dispose();
				}
			}
		}
		finally
		{
			if (disposeClient_)
			{
				client_.Dispose();
			}
		}
	}

	public virtual Task<GetPushNotificationResponseListColibriResponse> GetPushNotificationAsync(int? pushNotificationId, DateTimeOffset? entryDateInit, DateTimeOffset? entryDateEnd, string x_correlation_id)
	{
		return GetPushNotificationAsync(pushNotificationId, entryDateInit, entryDateEnd, x_correlation_id, CancellationToken.None);
	}

	public virtual async Task<GetPushNotificationResponseListColibriResponse> GetPushNotificationAsync(int? pushNotificationId, DateTimeOffset? entryDateInit, DateTimeOffset? entryDateEnd, string x_correlation_id, CancellationToken cancellationToken)
	{
		StringBuilder stringBuilder = new StringBuilder();
		stringBuilder.Append((BaseUrl != null) ? BaseUrl.TrimEnd('/') : "").Append("/Notifications/GetPushNotification?");
		if (pushNotificationId.HasValue)
		{
			stringBuilder.Append(Uri.EscapeDataString("PushNotificationId") + "=").Append(Uri.EscapeDataString(ConvertToString(pushNotificationId, CultureInfo.InvariantCulture))).Append("&");
		}
		if (entryDateInit.HasValue)
		{
			stringBuilder.Append(Uri.EscapeDataString("EntryDateInit") + "=").Append(Uri.EscapeDataString(entryDateInit.Value.ToString("s", CultureInfo.InvariantCulture))).Append("&");
		}
		if (entryDateEnd.HasValue)
		{
			stringBuilder.Append(Uri.EscapeDataString("EntryDateEnd") + "=").Append(Uri.EscapeDataString(entryDateEnd.Value.ToString("s", CultureInfo.InvariantCulture))).Append("&");
		}
		stringBuilder.Length--;
		HttpClient client_ = _httpClient;
		bool disposeClient_ = false;
		try
		{
			using HttpRequestMessage request_ = new HttpRequestMessage();
			if (x_correlation_id != null)
			{
				request_.Headers.TryAddWithoutValidation("x-correlation-id", ConvertToString(x_correlation_id, CultureInfo.InvariantCulture));
			}
			request_.Method = new HttpMethod("GET");
			request_.Headers.Accept.Add(MediaTypeWithQualityHeaderValue.Parse("text/plain"));
			string uriString = stringBuilder.ToString();
			request_.RequestUri = new Uri(uriString, UriKind.RelativeOrAbsolute);
			HttpResponseMessage response_ = await client_.SendAsync(request_, HttpCompletionOption.ResponseHeadersRead, cancellationToken).ConfigureAwait(false);
			bool disposeResponse_ = true;
			try
			{
				Dictionary<string, IEnumerable<string>> headers_ = response_.Headers.ToDictionary((KeyValuePair<string, IEnumerable<string>> h_) => h_.Key, (KeyValuePair<string, IEnumerable<string>> h_) => h_.Value);
				if (response_.Content != null && response_.Content.Headers != null)
				{
					foreach (KeyValuePair<string, IEnumerable<string>> header in response_.Content.Headers)
					{
						headers_[header.Key] = header.Value;
					}
				}
				int status_ = (int)response_.StatusCode;
				if (status_ == 200)
				{
					ObjectResponseResult<GetPushNotificationResponseListColibriResponse> objectResponseResult = await ReadObjectResponseAsync<GetPushNotificationResponseListColibriResponse>(response_, headers_, cancellationToken).ConfigureAwait(false);
					if (objectResponseResult.Object == null)
					{
						throw new ApiException("Response was null which was not expected.", status_, objectResponseResult.Text, headers_, null);
					}
					return objectResponseResult.Object;
				}
				string text = ((response_.Content != null) ? (await response_.Content.ReadAsStringAsync().ConfigureAwait(false)) : null);
				string response = text;
				throw new ApiException("The HTTP status code of the response was not expected (" + status_ + ").", status_, response, headers_, null);
			}
			finally
			{
				if (disposeResponse_)
				{
					response_.Dispose();
				}
			}
		}
		finally
		{
			if (disposeClient_)
			{
				client_.Dispose();
			}
		}
	}

	public virtual Task<RegisterNotificationPushNotificationIdResponseColibriResponse> SendPushNotificationWithEmailAsync(string x_correlation_id, RegisterLogPushNotificationWithEmailRequest body)
	{
		return SendPushNotificationWithEmailAsync(x_correlation_id, body, CancellationToken.None);
	}

	public virtual async Task<RegisterNotificationPushNotificationIdResponseColibriResponse> SendPushNotificationWithEmailAsync(string x_correlation_id, RegisterLogPushNotificationWithEmailRequest body, CancellationToken cancellationToken)
	{
		StringBuilder stringBuilder = new StringBuilder();
		stringBuilder.Append((BaseUrl != null) ? BaseUrl.TrimEnd('/') : "").Append("/Notifications/SendPushNotificationWithEmail");
		HttpClient client_ = _httpClient;
		bool disposeClient_ = false;
		try
		{
			using HttpRequestMessage request_ = new HttpRequestMessage();
			if (x_correlation_id != null)
			{
				request_.Headers.TryAddWithoutValidation("x-correlation-id", ConvertToString(x_correlation_id, CultureInfo.InvariantCulture));
			}
			StringContent stringContent = new StringContent(JsonConvert.SerializeObject(body, _settings.Value));
			stringContent.Headers.ContentType = MediaTypeHeaderValue.Parse("application/json");
			request_.Content = stringContent;
			request_.Method = new HttpMethod("POST");
			request_.Headers.Accept.Add(MediaTypeWithQualityHeaderValue.Parse("text/plain"));
			string uriString = stringBuilder.ToString();
			request_.RequestUri = new Uri(uriString, UriKind.RelativeOrAbsolute);
			HttpResponseMessage response_ = await client_.SendAsync(request_, HttpCompletionOption.ResponseHeadersRead, cancellationToken).ConfigureAwait(false);
			bool disposeResponse_ = true;
			try
			{
				Dictionary<string, IEnumerable<string>> headers_ = response_.Headers.ToDictionary((KeyValuePair<string, IEnumerable<string>> h_) => h_.Key, (KeyValuePair<string, IEnumerable<string>> h_) => h_.Value);
				if (response_.Content != null && response_.Content.Headers != null)
				{
					foreach (KeyValuePair<string, IEnumerable<string>> header in response_.Content.Headers)
					{
						headers_[header.Key] = header.Value;
					}
				}
				int status_ = (int)response_.StatusCode;
				if (status_ == 200)
				{
					ObjectResponseResult<RegisterNotificationPushNotificationIdResponseColibriResponse> objectResponseResult = await ReadObjectResponseAsync<RegisterNotificationPushNotificationIdResponseColibriResponse>(response_, headers_, cancellationToken).ConfigureAwait(false);
					if (objectResponseResult.Object == null)
					{
						throw new ApiException("Response was null which was not expected.", status_, objectResponseResult.Text, headers_, null);
					}
					return objectResponseResult.Object;
				}
				string text = ((response_.Content != null) ? (await response_.Content.ReadAsStringAsync().ConfigureAwait(false)) : null);
				string response = text;
				throw new ApiException("The HTTP status code of the response was not expected (" + status_ + ").", status_, response, headers_, null);
			}
			finally
			{
				if (disposeResponse_)
				{
					response_.Dispose();
				}
			}
		}
		finally
		{
			if (disposeClient_)
			{
				client_.Dispose();
			}
		}
	}

	public virtual Task<RegisterNotificationPushNotificationIdResponseColibriResponse> SendPushNotificationWithCurpAsync(string x_correlation_id, RegisterLogPushNotificationWithCurpRequest body)
	{
		return SendPushNotificationWithCurpAsync(x_correlation_id, body, CancellationToken.None);
	}

	public virtual async Task<RegisterNotificationPushNotificationIdResponseColibriResponse> SendPushNotificationWithCurpAsync(string x_correlation_id, RegisterLogPushNotificationWithCurpRequest body, CancellationToken cancellationToken)
	{
		StringBuilder stringBuilder = new StringBuilder();
		stringBuilder.Append((BaseUrl != null) ? BaseUrl.TrimEnd('/') : "").Append("/Notifications/SendPushNotificationWithCurp");
		HttpClient client_ = _httpClient;
		bool disposeClient_ = false;
		try
		{
			using HttpRequestMessage request_ = new HttpRequestMessage();
			if (x_correlation_id != null)
			{
				request_.Headers.TryAddWithoutValidation("x-correlation-id", ConvertToString(x_correlation_id, CultureInfo.InvariantCulture));
			}
			StringContent stringContent = new StringContent(JsonConvert.SerializeObject(body, _settings.Value));
			stringContent.Headers.ContentType = MediaTypeHeaderValue.Parse("application/json");
			request_.Content = stringContent;
			request_.Method = new HttpMethod("POST");
			request_.Headers.Accept.Add(MediaTypeWithQualityHeaderValue.Parse("text/plain"));
			string uriString = stringBuilder.ToString();
			request_.RequestUri = new Uri(uriString, UriKind.RelativeOrAbsolute);
			HttpResponseMessage response_ = await client_.SendAsync(request_, HttpCompletionOption.ResponseHeadersRead, cancellationToken).ConfigureAwait(false);
			bool disposeResponse_ = true;
			try
			{
				Dictionary<string, IEnumerable<string>> headers_ = response_.Headers.ToDictionary((KeyValuePair<string, IEnumerable<string>> h_) => h_.Key, (KeyValuePair<string, IEnumerable<string>> h_) => h_.Value);
				if (response_.Content != null && response_.Content.Headers != null)
				{
					foreach (KeyValuePair<string, IEnumerable<string>> header in response_.Content.Headers)
					{
						headers_[header.Key] = header.Value;
					}
				}
				int status_ = (int)response_.StatusCode;
				if (status_ == 200)
				{
					ObjectResponseResult<RegisterNotificationPushNotificationIdResponseColibriResponse> objectResponseResult = await ReadObjectResponseAsync<RegisterNotificationPushNotificationIdResponseColibriResponse>(response_, headers_, cancellationToken).ConfigureAwait(false);
					if (objectResponseResult.Object == null)
					{
						throw new ApiException("Response was null which was not expected.", status_, objectResponseResult.Text, headers_, null);
					}
					return objectResponseResult.Object;
				}
				string text = ((response_.Content != null) ? (await response_.Content.ReadAsStringAsync().ConfigureAwait(false)) : null);
				string response = text;
				throw new ApiException("The HTTP status code of the response was not expected (" + status_ + ").", status_, response, headers_, null);
			}
			finally
			{
				if (disposeResponse_)
				{
					response_.Dispose();
				}
			}
		}
		finally
		{
			if (disposeClient_)
			{
				client_.Dispose();
			}
		}
	}

	public virtual Task<RegisterNotificationPushNotificationIdResponseColibriResponse> SendPushNotificationWithPhoneNumberAsync(string x_correlation_id, RegisterLogPushNotificationWithPhoneNumberRequest body)
	{
		return SendPushNotificationWithPhoneNumberAsync(x_correlation_id, body, CancellationToken.None);
	}

	public virtual async Task<RegisterNotificationPushNotificationIdResponseColibriResponse> SendPushNotificationWithPhoneNumberAsync(string x_correlation_id, RegisterLogPushNotificationWithPhoneNumberRequest body, CancellationToken cancellationToken)
	{
		StringBuilder stringBuilder = new StringBuilder();
		stringBuilder.Append((BaseUrl != null) ? BaseUrl.TrimEnd('/') : "").Append("/Notifications/SendPushNotificationWithPhoneNumber");
		HttpClient client_ = _httpClient;
		bool disposeClient_ = false;
		try
		{
			using HttpRequestMessage request_ = new HttpRequestMessage();
			if (x_correlation_id != null)
			{
				request_.Headers.TryAddWithoutValidation("x-correlation-id", ConvertToString(x_correlation_id, CultureInfo.InvariantCulture));
			}
			StringContent stringContent = new StringContent(JsonConvert.SerializeObject(body, _settings.Value));
			stringContent.Headers.ContentType = MediaTypeHeaderValue.Parse("application/json");
			request_.Content = stringContent;
			request_.Method = new HttpMethod("POST");
			request_.Headers.Accept.Add(MediaTypeWithQualityHeaderValue.Parse("text/plain"));
			string uriString = stringBuilder.ToString();
			request_.RequestUri = new Uri(uriString, UriKind.RelativeOrAbsolute);
			HttpResponseMessage response_ = await client_.SendAsync(request_, HttpCompletionOption.ResponseHeadersRead, cancellationToken).ConfigureAwait(false);
			bool disposeResponse_ = true;
			try
			{
				Dictionary<string, IEnumerable<string>> headers_ = response_.Headers.ToDictionary((KeyValuePair<string, IEnumerable<string>> h_) => h_.Key, (KeyValuePair<string, IEnumerable<string>> h_) => h_.Value);
				if (response_.Content != null && response_.Content.Headers != null)
				{
					foreach (KeyValuePair<string, IEnumerable<string>> header in response_.Content.Headers)
					{
						headers_[header.Key] = header.Value;
					}
				}
				int status_ = (int)response_.StatusCode;
				if (status_ == 200)
				{
					ObjectResponseResult<RegisterNotificationPushNotificationIdResponseColibriResponse> objectResponseResult = await ReadObjectResponseAsync<RegisterNotificationPushNotificationIdResponseColibriResponse>(response_, headers_, cancellationToken).ConfigureAwait(false);
					if (objectResponseResult.Object == null)
					{
						throw new ApiException("Response was null which was not expected.", status_, objectResponseResult.Text, headers_, null);
					}
					return objectResponseResult.Object;
				}
				string text = ((response_.Content != null) ? (await response_.Content.ReadAsStringAsync().ConfigureAwait(false)) : null);
				string response = text;
				throw new ApiException("The HTTP status code of the response was not expected (" + status_ + ").", status_, response, headers_, null);
			}
			finally
			{
				if (disposeResponse_)
				{
					response_.Dispose();
				}
			}
		}
		finally
		{
			if (disposeClient_)
			{
				client_.Dispose();
			}
		}
	}

	public virtual Task<RegisterNotificationPushNotificationIdResponseColibriResponse> SendPushNotificationWithAccountNumberAsync(string x_correlation_id, RegisterLogPushNotificationWithAccountNumberRequest body)
	{
		return SendPushNotificationWithAccountNumberAsync(x_correlation_id, body, CancellationToken.None);
	}

	public virtual async Task<RegisterNotificationPushNotificationIdResponseColibriResponse> SendPushNotificationWithAccountNumberAsync(string x_correlation_id, RegisterLogPushNotificationWithAccountNumberRequest body, CancellationToken cancellationToken)
	{
		StringBuilder stringBuilder = new StringBuilder();
		stringBuilder.Append((BaseUrl != null) ? BaseUrl.TrimEnd('/') : "").Append("/Notifications/SendPushNotificationWithAccountNumber");
		HttpClient client_ = _httpClient;
		bool disposeClient_ = false;
		try
		{
			using HttpRequestMessage request_ = new HttpRequestMessage();
			if (x_correlation_id != null)
			{
				request_.Headers.TryAddWithoutValidation("x-correlation-id", ConvertToString(x_correlation_id, CultureInfo.InvariantCulture));
			}
			StringContent stringContent = new StringContent(JsonConvert.SerializeObject(body, _settings.Value));
			stringContent.Headers.ContentType = MediaTypeHeaderValue.Parse("application/json");
			request_.Content = stringContent;
			request_.Method = new HttpMethod("POST");
			request_.Headers.Accept.Add(MediaTypeWithQualityHeaderValue.Parse("text/plain"));
			string uriString = stringBuilder.ToString();
			request_.RequestUri = new Uri(uriString, UriKind.RelativeOrAbsolute);
			HttpResponseMessage response_ = await client_.SendAsync(request_, HttpCompletionOption.ResponseHeadersRead, cancellationToken).ConfigureAwait(false);
			bool disposeResponse_ = true;
			try
			{
				Dictionary<string, IEnumerable<string>> headers_ = response_.Headers.ToDictionary((KeyValuePair<string, IEnumerable<string>> h_) => h_.Key, (KeyValuePair<string, IEnumerable<string>> h_) => h_.Value);
				if (response_.Content != null && response_.Content.Headers != null)
				{
					foreach (KeyValuePair<string, IEnumerable<string>> header in response_.Content.Headers)
					{
						headers_[header.Key] = header.Value;
					}
				}
				int status_ = (int)response_.StatusCode;
				if (status_ == 200)
				{
					ObjectResponseResult<RegisterNotificationPushNotificationIdResponseColibriResponse> objectResponseResult = await ReadObjectResponseAsync<RegisterNotificationPushNotificationIdResponseColibriResponse>(response_, headers_, cancellationToken).ConfigureAwait(false);
					if (objectResponseResult.Object == null)
					{
						throw new ApiException("Response was null which was not expected.", status_, objectResponseResult.Text, headers_, null);
					}
					return objectResponseResult.Object;
				}
				string text = ((response_.Content != null) ? (await response_.Content.ReadAsStringAsync().ConfigureAwait(false)) : null);
				string response = text;
				throw new ApiException("The HTTP status code of the response was not expected (" + status_ + ").", status_, response, headers_, null);
			}
			finally
			{
				if (disposeResponse_)
				{
					response_.Dispose();
				}
			}
		}
		finally
		{
			if (disposeClient_)
			{
				client_.Dispose();
			}
		}
	}

	public virtual Task<GetLogPushNotificationResponseListColibriResponse> GetLogPushNotificationAsync(long? logPushNotificationId, int? pushNotificationId, string userId, string accountNumber, string curp, string email, string phoneNumber, DateTimeOffset? entryDateInit, DateTimeOffset? entryDateEnd, DateTimeOffset? dispatchDateInit, DateTimeOffset? dispatchDateEnd, string x_correlation_id)
	{
		return GetLogPushNotificationAsync(logPushNotificationId, pushNotificationId, userId, accountNumber, curp, email, phoneNumber, entryDateInit, entryDateEnd, dispatchDateInit, dispatchDateEnd, x_correlation_id, CancellationToken.None);
	}

	public virtual async Task<GetLogPushNotificationResponseListColibriResponse> GetLogPushNotificationAsync(long? logPushNotificationId, int? pushNotificationId, string userId, string accountNumber, string curp, string email, string phoneNumber, DateTimeOffset? entryDateInit, DateTimeOffset? entryDateEnd, DateTimeOffset? dispatchDateInit, DateTimeOffset? dispatchDateEnd, string x_correlation_id, CancellationToken cancellationToken)
	{
		StringBuilder stringBuilder = new StringBuilder();
		stringBuilder.Append((BaseUrl != null) ? BaseUrl.TrimEnd('/') : "").Append("/Notifications/GetLogPushNotification?");
		if (logPushNotificationId.HasValue)
		{
			stringBuilder.Append(Uri.EscapeDataString("LogPushNotificationId") + "=").Append(Uri.EscapeDataString(ConvertToString(logPushNotificationId, CultureInfo.InvariantCulture))).Append("&");
		}
		if (pushNotificationId.HasValue)
		{
			stringBuilder.Append(Uri.EscapeDataString("PushNotificationId") + "=").Append(Uri.EscapeDataString(ConvertToString(pushNotificationId, CultureInfo.InvariantCulture))).Append("&");
		}
		if (userId != null)
		{
			stringBuilder.Append(Uri.EscapeDataString("UserId") + "=").Append(Uri.EscapeDataString(ConvertToString(userId, CultureInfo.InvariantCulture))).Append("&");
		}
		if (accountNumber != null)
		{
			stringBuilder.Append(Uri.EscapeDataString("AccountNumber") + "=").Append(Uri.EscapeDataString(ConvertToString(accountNumber, CultureInfo.InvariantCulture))).Append("&");
		}
		if (curp != null)
		{
			stringBuilder.Append(Uri.EscapeDataString("Curp") + "=").Append(Uri.EscapeDataString(ConvertToString(curp, CultureInfo.InvariantCulture))).Append("&");
		}
		if (email != null)
		{
			stringBuilder.Append(Uri.EscapeDataString("Email") + "=").Append(Uri.EscapeDataString(ConvertToString(email, CultureInfo.InvariantCulture))).Append("&");
		}
		if (phoneNumber != null)
		{
			stringBuilder.Append(Uri.EscapeDataString("PhoneNumber") + "=").Append(Uri.EscapeDataString(ConvertToString(phoneNumber, CultureInfo.InvariantCulture))).Append("&");
		}
		if (entryDateInit.HasValue)
		{
			stringBuilder.Append(Uri.EscapeDataString("EntryDateInit") + "=").Append(Uri.EscapeDataString(entryDateInit.Value.ToString("s", CultureInfo.InvariantCulture))).Append("&");
		}
		if (entryDateEnd.HasValue)
		{
			stringBuilder.Append(Uri.EscapeDataString("EntryDateEnd") + "=").Append(Uri.EscapeDataString(entryDateEnd.Value.ToString("s", CultureInfo.InvariantCulture))).Append("&");
		}
		if (dispatchDateInit.HasValue)
		{
			stringBuilder.Append(Uri.EscapeDataString("DispatchDateInit") + "=").Append(Uri.EscapeDataString(dispatchDateInit.Value.ToString("s", CultureInfo.InvariantCulture))).Append("&");
		}
		if (dispatchDateEnd.HasValue)
		{
			stringBuilder.Append(Uri.EscapeDataString("DispatchDateEnd") + "=").Append(Uri.EscapeDataString(dispatchDateEnd.Value.ToString("s", CultureInfo.InvariantCulture))).Append("&");
		}
		stringBuilder.Length--;
		HttpClient client_ = _httpClient;
		bool disposeClient_ = false;
		try
		{
			using HttpRequestMessage request_ = new HttpRequestMessage();
			if (x_correlation_id != null)
			{
				request_.Headers.TryAddWithoutValidation("x-correlation-id", ConvertToString(x_correlation_id, CultureInfo.InvariantCulture));
			}
			request_.Method = new HttpMethod("GET");
			request_.Headers.Accept.Add(MediaTypeWithQualityHeaderValue.Parse("text/plain"));
			string uriString = stringBuilder.ToString();
			request_.RequestUri = new Uri(uriString, UriKind.RelativeOrAbsolute);
			HttpResponseMessage response_ = await client_.SendAsync(request_, HttpCompletionOption.ResponseHeadersRead, cancellationToken).ConfigureAwait(false);
			bool disposeResponse_ = true;
			try
			{
				Dictionary<string, IEnumerable<string>> headers_ = response_.Headers.ToDictionary((KeyValuePair<string, IEnumerable<string>> h_) => h_.Key, (KeyValuePair<string, IEnumerable<string>> h_) => h_.Value);
				if (response_.Content != null && response_.Content.Headers != null)
				{
					foreach (KeyValuePair<string, IEnumerable<string>> header in response_.Content.Headers)
					{
						headers_[header.Key] = header.Value;
					}
				}
				int status_ = (int)response_.StatusCode;
				if (status_ == 200)
				{
					ObjectResponseResult<GetLogPushNotificationResponseListColibriResponse> objectResponseResult = await ReadObjectResponseAsync<GetLogPushNotificationResponseListColibriResponse>(response_, headers_, cancellationToken).ConfigureAwait(false);
					if (objectResponseResult.Object == null)
					{
						throw new ApiException("Response was null which was not expected.", status_, objectResponseResult.Text, headers_, null);
					}
					return objectResponseResult.Object;
				}
				string text = ((response_.Content != null) ? (await response_.Content.ReadAsStringAsync().ConfigureAwait(false)) : null);
				string response = text;
				throw new ApiException("The HTTP status code of the response was not expected (" + status_ + ").", status_, response, headers_, null);
			}
			finally
			{
				if (disposeResponse_)
				{
					response_.Dispose();
				}
			}
		}
		finally
		{
			if (disposeClient_)
			{
				client_.Dispose();
			}
		}
	}

	public virtual Task<GetLogPushNotificationForiOSResponseListColibriResponse> GetLogPushNotificationForiOSAsync(string x_correlation_id, GetSendPushNotificationToiOSRequest body)
	{
		return GetLogPushNotificationForiOSAsync(x_correlation_id, body, CancellationToken.None);
	}

	public virtual async Task<GetLogPushNotificationForiOSResponseListColibriResponse> GetLogPushNotificationForiOSAsync(string x_correlation_id, GetSendPushNotificationToiOSRequest body, CancellationToken cancellationToken)
	{
		StringBuilder stringBuilder = new StringBuilder();
		stringBuilder.Append((BaseUrl != null) ? BaseUrl.TrimEnd('/') : "").Append("/Notifications/GetLogPushNotificationForiOS");
		HttpClient client_ = _httpClient;
		bool disposeClient_ = false;
		try
		{
			using HttpRequestMessage request_ = new HttpRequestMessage();
			if (x_correlation_id != null)
			{
				request_.Headers.TryAddWithoutValidation("x-correlation-id", ConvertToString(x_correlation_id, CultureInfo.InvariantCulture));
			}
			StringContent stringContent = new StringContent(JsonConvert.SerializeObject(body, _settings.Value));
			stringContent.Headers.ContentType = MediaTypeHeaderValue.Parse("application/json");
			request_.Content = stringContent;
			request_.Method = new HttpMethod("POST");
			request_.Headers.Accept.Add(MediaTypeWithQualityHeaderValue.Parse("text/plain"));
			string uriString = stringBuilder.ToString();
			request_.RequestUri = new Uri(uriString, UriKind.RelativeOrAbsolute);
			HttpResponseMessage response_ = await client_.SendAsync(request_, HttpCompletionOption.ResponseHeadersRead, cancellationToken).ConfigureAwait(false);
			bool disposeResponse_ = true;
			try
			{
				Dictionary<string, IEnumerable<string>> headers_ = response_.Headers.ToDictionary((KeyValuePair<string, IEnumerable<string>> h_) => h_.Key, (KeyValuePair<string, IEnumerable<string>> h_) => h_.Value);
				if (response_.Content != null && response_.Content.Headers != null)
				{
					foreach (KeyValuePair<string, IEnumerable<string>> header in response_.Content.Headers)
					{
						headers_[header.Key] = header.Value;
					}
				}
				int status_ = (int)response_.StatusCode;
				if (status_ == 200)
				{
					ObjectResponseResult<GetLogPushNotificationForiOSResponseListColibriResponse> objectResponseResult = await ReadObjectResponseAsync<GetLogPushNotificationForiOSResponseListColibriResponse>(response_, headers_, cancellationToken).ConfigureAwait(false);
					if (objectResponseResult.Object == null)
					{
						throw new ApiException("Response was null which was not expected.", status_, objectResponseResult.Text, headers_, null);
					}
					return objectResponseResult.Object;
				}
				string text = ((response_.Content != null) ? (await response_.Content.ReadAsStringAsync().ConfigureAwait(false)) : null);
				string response = text;
				throw new ApiException("The HTTP status code of the response was not expected (" + status_ + ").", status_, response, headers_, null);
			}
			finally
			{
				if (disposeResponse_)
				{
					response_.Dispose();
				}
			}
		}
		finally
		{
			if (disposeClient_)
			{
				client_.Dispose();
			}
		}
	}

	public virtual Task<StringListColibriResponse> GetCanReceivePushNotificationAsync(string x_correlation_id, GetCanReceivePushNotificationRequest body)
	{
		return GetCanReceivePushNotificationAsync(x_correlation_id, body, CancellationToken.None);
	}

	public virtual async Task<StringListColibriResponse> GetCanReceivePushNotificationAsync(string x_correlation_id, GetCanReceivePushNotificationRequest body, CancellationToken cancellationToken)
	{
		StringBuilder stringBuilder = new StringBuilder();
		stringBuilder.Append((BaseUrl != null) ? BaseUrl.TrimEnd('/') : "").Append("/Notifications/GetCanReceivePushNotification");
		HttpClient client_ = _httpClient;
		bool disposeClient_ = false;
		try
		{
			using HttpRequestMessage request_ = new HttpRequestMessage();
			if (x_correlation_id != null)
			{
				request_.Headers.TryAddWithoutValidation("x-correlation-id", ConvertToString(x_correlation_id, CultureInfo.InvariantCulture));
			}
			StringContent stringContent = new StringContent(JsonConvert.SerializeObject(body, _settings.Value));
			stringContent.Headers.ContentType = MediaTypeHeaderValue.Parse("application/json");
			request_.Content = stringContent;
			request_.Method = new HttpMethod("POST");
			request_.Headers.Accept.Add(MediaTypeWithQualityHeaderValue.Parse("text/plain"));
			string uriString = stringBuilder.ToString();
			request_.RequestUri = new Uri(uriString, UriKind.RelativeOrAbsolute);
			HttpResponseMessage response_ = await client_.SendAsync(request_, HttpCompletionOption.ResponseHeadersRead, cancellationToken).ConfigureAwait(false);
			bool disposeResponse_ = true;
			try
			{
				Dictionary<string, IEnumerable<string>> headers_ = response_.Headers.ToDictionary((KeyValuePair<string, IEnumerable<string>> h_) => h_.Key, (KeyValuePair<string, IEnumerable<string>> h_) => h_.Value);
				if (response_.Content != null && response_.Content.Headers != null)
				{
					foreach (KeyValuePair<string, IEnumerable<string>> header in response_.Content.Headers)
					{
						headers_[header.Key] = header.Value;
					}
				}
				int status_ = (int)response_.StatusCode;
				if (status_ == 200)
				{
					ObjectResponseResult<StringListColibriResponse> objectResponseResult = await ReadObjectResponseAsync<StringListColibriResponse>(response_, headers_, cancellationToken).ConfigureAwait(false);
					if (objectResponseResult.Object == null)
					{
						throw new ApiException("Response was null which was not expected.", status_, objectResponseResult.Text, headers_, null);
					}
					return objectResponseResult.Object;
				}
				string text = ((response_.Content != null) ? (await response_.Content.ReadAsStringAsync().ConfigureAwait(false)) : null);
				string response = text;
				throw new ApiException("The HTTP status code of the response was not expected (" + status_ + ").", status_, response, headers_, null);
			}
			finally
			{
				if (disposeResponse_)
				{
					response_.Dispose();
				}
			}
		}
		finally
		{
			if (disposeClient_)
			{
				client_.Dispose();
			}
		}
	}

	public virtual Task<GetBalanceResponseColibriResponse> GetBalancePaystudioAsync(GetBalancePubRequest body)
	{
		return GetBalancePaystudioAsync(body, CancellationToken.None);
	}

	public virtual async Task<GetBalanceResponseColibriResponse> GetBalancePaystudioAsync(GetBalancePubRequest body, CancellationToken cancellationToken)
	{
		StringBuilder stringBuilder = new StringBuilder();
		stringBuilder.Append((BaseUrl != null) ? BaseUrl.TrimEnd('/') : "").Append("/PayStudio/GetBalancePaystudio");
		HttpClient client_ = _httpClient;
		bool disposeClient_ = false;
		try
		{
			using HttpRequestMessage request_ = new HttpRequestMessage();
			StringContent stringContent = new StringContent(JsonConvert.SerializeObject(body, _settings.Value));
			stringContent.Headers.ContentType = MediaTypeHeaderValue.Parse("application/json");
			request_.Content = stringContent;
			request_.Method = new HttpMethod("POST");
			request_.Headers.Accept.Add(MediaTypeWithQualityHeaderValue.Parse("text/plain"));
			string uriString = stringBuilder.ToString();
			request_.RequestUri = new Uri(uriString, UriKind.RelativeOrAbsolute);
			HttpResponseMessage response_ = await client_.SendAsync(request_, HttpCompletionOption.ResponseHeadersRead, cancellationToken).ConfigureAwait(false);
			bool disposeResponse_ = true;
			try
			{
				Dictionary<string, IEnumerable<string>> headers_ = response_.Headers.ToDictionary((KeyValuePair<string, IEnumerable<string>> h_) => h_.Key, (KeyValuePair<string, IEnumerable<string>> h_) => h_.Value);
				if (response_.Content != null && response_.Content.Headers != null)
				{
					foreach (KeyValuePair<string, IEnumerable<string>> header in response_.Content.Headers)
					{
						headers_[header.Key] = header.Value;
					}
				}
				int status_ = (int)response_.StatusCode;
				if (status_ == 200)
				{
					ObjectResponseResult<GetBalanceResponseColibriResponse> objectResponseResult = await ReadObjectResponseAsync<GetBalanceResponseColibriResponse>(response_, headers_, cancellationToken).ConfigureAwait(false);
					if (objectResponseResult.Object == null)
					{
						throw new ApiException("Response was null which was not expected.", status_, objectResponseResult.Text, headers_, null);
					}
					return objectResponseResult.Object;
				}
				string text = ((response_.Content != null) ? (await response_.Content.ReadAsStringAsync().ConfigureAwait(false)) : null);
				string response = text;
				throw new ApiException("The HTTP status code of the response was not expected (" + status_ + ").", status_, response, headers_, null);
			}
			finally
			{
				if (disposeResponse_)
				{
					response_.Dispose();
				}
			}
		}
		finally
		{
			if (disposeClient_)
			{
				client_.Dispose();
			}
		}
	}

	public virtual Task<string> GetMethodResolutionBalanceAsync()
	{
		return GetMethodResolutionBalanceAsync(CancellationToken.None);
	}

	public virtual async Task<string> GetMethodResolutionBalanceAsync(CancellationToken cancellationToken)
	{
		StringBuilder stringBuilder = new StringBuilder();
		stringBuilder.Append((BaseUrl != null) ? BaseUrl.TrimEnd('/') : "").Append("/PayStudio/GetMethodResolutionBalance");
		HttpClient client_ = _httpClient;
		bool disposeClient_ = false;
		try
		{
			using HttpRequestMessage request_ = new HttpRequestMessage();
			request_.Content = new StringContent(string.Empty, Encoding.UTF8, "text/plain");
			request_.Method = new HttpMethod("POST");
			request_.Headers.Accept.Add(MediaTypeWithQualityHeaderValue.Parse("text/plain"));
			string uriString = stringBuilder.ToString();
			request_.RequestUri = new Uri(uriString, UriKind.RelativeOrAbsolute);
			HttpResponseMessage response_ = await client_.SendAsync(request_, HttpCompletionOption.ResponseHeadersRead, cancellationToken).ConfigureAwait(false);
			bool disposeResponse_ = true;
			try
			{
				Dictionary<string, IEnumerable<string>> headers_ = response_.Headers.ToDictionary((KeyValuePair<string, IEnumerable<string>> h_) => h_.Key, (KeyValuePair<string, IEnumerable<string>> h_) => h_.Value);
				if (response_.Content != null && response_.Content.Headers != null)
				{
					foreach (KeyValuePair<string, IEnumerable<string>> header in response_.Content.Headers)
					{
						headers_[header.Key] = header.Value;
					}
				}
				int status_ = (int)response_.StatusCode;
				if (status_ == 200)
				{
					ObjectResponseResult<string> objectResponseResult = await ReadObjectResponseAsync<string>(response_, headers_, cancellationToken).ConfigureAwait(false);
					if (objectResponseResult.Object == null)
					{
						throw new ApiException("Response was null which was not expected.", status_, objectResponseResult.Text, headers_, null);
					}
					return objectResponseResult.Object;
				}
				string text = ((response_.Content != null) ? (await response_.Content.ReadAsStringAsync().ConfigureAwait(false)) : null);
				string response = text;
				throw new ApiException("The HTTP status code of the response was not expected (" + status_ + ").", status_, response, headers_, null);
			}
			finally
			{
				if (disposeResponse_)
				{
					response_.Dispose();
				}
			}
		}
		finally
		{
			if (disposeClient_)
			{
				client_.Dispose();
			}
		}
	}

	public virtual Task<string> GoToDatabaseAsync()
	{
		return GoToDatabaseAsync(CancellationToken.None);
	}

	public virtual async Task<string> GoToDatabaseAsync(CancellationToken cancellationToken)
	{
		StringBuilder stringBuilder = new StringBuilder();
		stringBuilder.Append((BaseUrl != null) ? BaseUrl.TrimEnd('/') : "").Append("/PayStudio/GoToDatabase");
		HttpClient client_ = _httpClient;
		bool disposeClient_ = false;
		try
		{
			using HttpRequestMessage request_ = new HttpRequestMessage();
			request_.Content = new StringContent(string.Empty, Encoding.UTF8, "text/plain");
			request_.Method = new HttpMethod("POST");
			request_.Headers.Accept.Add(MediaTypeWithQualityHeaderValue.Parse("text/plain"));
			string uriString = stringBuilder.ToString();
			request_.RequestUri = new Uri(uriString, UriKind.RelativeOrAbsolute);
			HttpResponseMessage response_ = await client_.SendAsync(request_, HttpCompletionOption.ResponseHeadersRead, cancellationToken).ConfigureAwait(false);
			bool disposeResponse_ = true;
			try
			{
				Dictionary<string, IEnumerable<string>> headers_ = response_.Headers.ToDictionary((KeyValuePair<string, IEnumerable<string>> h_) => h_.Key, (KeyValuePair<string, IEnumerable<string>> h_) => h_.Value);
				if (response_.Content != null && response_.Content.Headers != null)
				{
					foreach (KeyValuePair<string, IEnumerable<string>> header in response_.Content.Headers)
					{
						headers_[header.Key] = header.Value;
					}
				}
				int status_ = (int)response_.StatusCode;
				if (status_ == 200)
				{
					ObjectResponseResult<string> objectResponseResult = await ReadObjectResponseAsync<string>(response_, headers_, cancellationToken).ConfigureAwait(false);
					if (objectResponseResult.Object == null)
					{
						throw new ApiException("Response was null which was not expected.", status_, objectResponseResult.Text, headers_, null);
					}
					return objectResponseResult.Object;
				}
				string text = ((response_.Content != null) ? (await response_.Content.ReadAsStringAsync().ConfigureAwait(false)) : null);
				string response = text;
				throw new ApiException("The HTTP status code of the response was not expected (" + status_ + ").", status_, response, headers_, null);
			}
			finally
			{
				if (disposeResponse_)
				{
					response_.Dispose();
				}
			}
		}
		finally
		{
			if (disposeClient_)
			{
				client_.Dispose();
			}
		}
	}

	public virtual Task<string> GoToServicesAsync()
	{
		return GoToServicesAsync(CancellationToken.None);
	}

	public virtual async Task<string> GoToServicesAsync(CancellationToken cancellationToken)
	{
		StringBuilder stringBuilder = new StringBuilder();
		stringBuilder.Append((BaseUrl != null) ? BaseUrl.TrimEnd('/') : "").Append("/PayStudio/GoToServices");
		HttpClient client_ = _httpClient;
		bool disposeClient_ = false;
		try
		{
			using HttpRequestMessage request_ = new HttpRequestMessage();
			request_.Content = new StringContent(string.Empty, Encoding.UTF8, "text/plain");
			request_.Method = new HttpMethod("POST");
			request_.Headers.Accept.Add(MediaTypeWithQualityHeaderValue.Parse("text/plain"));
			string uriString = stringBuilder.ToString();
			request_.RequestUri = new Uri(uriString, UriKind.RelativeOrAbsolute);
			HttpResponseMessage response_ = await client_.SendAsync(request_, HttpCompletionOption.ResponseHeadersRead, cancellationToken).ConfigureAwait(false);
			bool disposeResponse_ = true;
			try
			{
				Dictionary<string, IEnumerable<string>> headers_ = response_.Headers.ToDictionary((KeyValuePair<string, IEnumerable<string>> h_) => h_.Key, (KeyValuePair<string, IEnumerable<string>> h_) => h_.Value);
				if (response_.Content != null && response_.Content.Headers != null)
				{
					foreach (KeyValuePair<string, IEnumerable<string>> header in response_.Content.Headers)
					{
						headers_[header.Key] = header.Value;
					}
				}
				int status_ = (int)response_.StatusCode;
				if (status_ == 200)
				{
					ObjectResponseResult<string> objectResponseResult = await ReadObjectResponseAsync<string>(response_, headers_, cancellationToken).ConfigureAwait(false);
					if (objectResponseResult.Object == null)
					{
						throw new ApiException("Response was null which was not expected.", status_, objectResponseResult.Text, headers_, null);
					}
					return objectResponseResult.Object;
				}
				string text = ((response_.Content != null) ? (await response_.Content.ReadAsStringAsync().ConfigureAwait(false)) : null);
				string response = text;
				throw new ApiException("The HTTP status code of the response was not expected (" + status_ + ").", status_, response, headers_, null);
			}
			finally
			{
				if (disposeResponse_)
				{
					response_.Dispose();
				}
			}
		}
		finally
		{
			if (disposeClient_)
			{
				client_.Dispose();
			}
		}
	}

	public virtual Task<BooleanColibriResponse> RunAsync(string product, bool? seeLogsRedis, int? totalThreadsConcurret)
	{
		return RunAsync(product, seeLogsRedis, totalThreadsConcurret, CancellationToken.None);
	}

	public virtual async Task<BooleanColibriResponse> RunAsync(string product, bool? seeLogsRedis, int? totalThreadsConcurret, CancellationToken cancellationToken)
	{
		StringBuilder stringBuilder = new StringBuilder();
		stringBuilder.Append((BaseUrl != null) ? BaseUrl.TrimEnd('/') : "").Append("/PayStudio/Run?");
		if (product != null)
		{
			stringBuilder.Append(Uri.EscapeDataString("product") + "=").Append(Uri.EscapeDataString(ConvertToString(product, CultureInfo.InvariantCulture))).Append("&");
		}
		if (seeLogsRedis.HasValue)
		{
			stringBuilder.Append(Uri.EscapeDataString("seeLogsRedis") + "=").Append(Uri.EscapeDataString(ConvertToString(seeLogsRedis, CultureInfo.InvariantCulture))).Append("&");
		}
		if (totalThreadsConcurret.HasValue)
		{
			stringBuilder.Append(Uri.EscapeDataString("totalThreadsConcurret") + "=").Append(Uri.EscapeDataString(ConvertToString(totalThreadsConcurret, CultureInfo.InvariantCulture))).Append("&");
		}
		stringBuilder.Length--;
		HttpClient client_ = _httpClient;
		bool disposeClient_ = false;
		try
		{
			using HttpRequestMessage request_ = new HttpRequestMessage();
			request_.Method = new HttpMethod("GET");
			request_.Headers.Accept.Add(MediaTypeWithQualityHeaderValue.Parse("text/plain"));
			string uriString = stringBuilder.ToString();
			request_.RequestUri = new Uri(uriString, UriKind.RelativeOrAbsolute);
			HttpResponseMessage response_ = await client_.SendAsync(request_, HttpCompletionOption.ResponseHeadersRead, cancellationToken).ConfigureAwait(false);
			bool disposeResponse_ = true;
			try
			{
				Dictionary<string, IEnumerable<string>> headers_ = response_.Headers.ToDictionary((KeyValuePair<string, IEnumerable<string>> h_) => h_.Key, (KeyValuePair<string, IEnumerable<string>> h_) => h_.Value);
				if (response_.Content != null && response_.Content.Headers != null)
				{
					foreach (KeyValuePair<string, IEnumerable<string>> header in response_.Content.Headers)
					{
						headers_[header.Key] = header.Value;
					}
				}
				int status_ = (int)response_.StatusCode;
				if (status_ == 200)
				{
					ObjectResponseResult<BooleanColibriResponse> objectResponseResult = await ReadObjectResponseAsync<BooleanColibriResponse>(response_, headers_, cancellationToken).ConfigureAwait(false);
					if (objectResponseResult.Object == null)
					{
						throw new ApiException("Response was null which was not expected.", status_, objectResponseResult.Text, headers_, null);
					}
					return objectResponseResult.Object;
				}
				string text = ((response_.Content != null) ? (await response_.Content.ReadAsStringAsync().ConfigureAwait(false)) : null);
				string response = text;
				throw new ApiException("The HTTP status code of the response was not expected (" + status_ + ").", status_, response, headers_, null);
			}
			finally
			{
				if (disposeResponse_)
				{
					response_.Dispose();
				}
			}
		}
		finally
		{
			if (disposeClient_)
			{
				client_.Dispose();
			}
		}
	}

	public virtual Task<BooleanColibriResponse> RunUpdateCacheBalanceAsync(string product, bool? seeLogsRedis, int? totalThreadsConcurret)
	{
		return RunUpdateCacheBalanceAsync(product, seeLogsRedis, totalThreadsConcurret, CancellationToken.None);
	}

	public virtual async Task<BooleanColibriResponse> RunUpdateCacheBalanceAsync(string product, bool? seeLogsRedis, int? totalThreadsConcurret, CancellationToken cancellationToken)
	{
		StringBuilder stringBuilder = new StringBuilder();
		stringBuilder.Append((BaseUrl != null) ? BaseUrl.TrimEnd('/') : "").Append("/PayStudio/RunUpdateCacheBalance?");
		if (product != null)
		{
			stringBuilder.Append(Uri.EscapeDataString("product") + "=").Append(Uri.EscapeDataString(ConvertToString(product, CultureInfo.InvariantCulture))).Append("&");
		}
		if (seeLogsRedis.HasValue)
		{
			stringBuilder.Append(Uri.EscapeDataString("seeLogsRedis") + "=").Append(Uri.EscapeDataString(ConvertToString(seeLogsRedis, CultureInfo.InvariantCulture))).Append("&");
		}
		if (totalThreadsConcurret.HasValue)
		{
			stringBuilder.Append(Uri.EscapeDataString("totalThreadsConcurret") + "=").Append(Uri.EscapeDataString(ConvertToString(totalThreadsConcurret, CultureInfo.InvariantCulture))).Append("&");
		}
		stringBuilder.Length--;
		HttpClient client_ = _httpClient;
		bool disposeClient_ = false;
		try
		{
			using HttpRequestMessage request_ = new HttpRequestMessage();
			request_.Method = new HttpMethod("GET");
			request_.Headers.Accept.Add(MediaTypeWithQualityHeaderValue.Parse("text/plain"));
			string uriString = stringBuilder.ToString();
			request_.RequestUri = new Uri(uriString, UriKind.RelativeOrAbsolute);
			HttpResponseMessage response_ = await client_.SendAsync(request_, HttpCompletionOption.ResponseHeadersRead, cancellationToken).ConfigureAwait(false);
			bool disposeResponse_ = true;
			try
			{
				Dictionary<string, IEnumerable<string>> headers_ = response_.Headers.ToDictionary((KeyValuePair<string, IEnumerable<string>> h_) => h_.Key, (KeyValuePair<string, IEnumerable<string>> h_) => h_.Value);
				if (response_.Content != null && response_.Content.Headers != null)
				{
					foreach (KeyValuePair<string, IEnumerable<string>> header in response_.Content.Headers)
					{
						headers_[header.Key] = header.Value;
					}
				}
				int status_ = (int)response_.StatusCode;
				if (status_ == 200)
				{
					ObjectResponseResult<BooleanColibriResponse> objectResponseResult = await ReadObjectResponseAsync<BooleanColibriResponse>(response_, headers_, cancellationToken).ConfigureAwait(false);
					if (objectResponseResult.Object == null)
					{
						throw new ApiException("Response was null which was not expected.", status_, objectResponseResult.Text, headers_, null);
					}
					return objectResponseResult.Object;
				}
				string text = ((response_.Content != null) ? (await response_.Content.ReadAsStringAsync().ConfigureAwait(false)) : null);
				string response = text;
				throw new ApiException("The HTTP status code of the response was not expected (" + status_ + ").", status_, response, headers_, null);
			}
			finally
			{
				if (disposeResponse_)
				{
					response_.Dispose();
				}
			}
		}
		finally
		{
			if (disposeClient_)
			{
				client_.Dispose();
			}
		}
	}

	public virtual Task<StringColibriResponse> GetCacheAsync(string accoutNumber)
	{
		return GetCacheAsync(accoutNumber, CancellationToken.None);
	}

	public virtual async Task<StringColibriResponse> GetCacheAsync(string accoutNumber, CancellationToken cancellationToken)
	{
		StringBuilder stringBuilder = new StringBuilder();
		stringBuilder.Append((BaseUrl != null) ? BaseUrl.TrimEnd('/') : "").Append("/PayStudio/GetCache?");
		if (accoutNumber != null)
		{
			stringBuilder.Append(Uri.EscapeDataString("accoutNumber") + "=").Append(Uri.EscapeDataString(ConvertToString(accoutNumber, CultureInfo.InvariantCulture))).Append("&");
		}
		stringBuilder.Length--;
		HttpClient client_ = _httpClient;
		bool disposeClient_ = false;
		try
		{
			using HttpRequestMessage request_ = new HttpRequestMessage();
			request_.Content = new StringContent(string.Empty, Encoding.UTF8, "text/plain");
			request_.Method = new HttpMethod("POST");
			request_.Headers.Accept.Add(MediaTypeWithQualityHeaderValue.Parse("text/plain"));
			string uriString = stringBuilder.ToString();
			request_.RequestUri = new Uri(uriString, UriKind.RelativeOrAbsolute);
			HttpResponseMessage response_ = await client_.SendAsync(request_, HttpCompletionOption.ResponseHeadersRead, cancellationToken).ConfigureAwait(false);
			bool disposeResponse_ = true;
			try
			{
				Dictionary<string, IEnumerable<string>> headers_ = response_.Headers.ToDictionary((KeyValuePair<string, IEnumerable<string>> h_) => h_.Key, (KeyValuePair<string, IEnumerable<string>> h_) => h_.Value);
				if (response_.Content != null && response_.Content.Headers != null)
				{
					foreach (KeyValuePair<string, IEnumerable<string>> header in response_.Content.Headers)
					{
						headers_[header.Key] = header.Value;
					}
				}
				int status_ = (int)response_.StatusCode;
				if (status_ == 200)
				{
					ObjectResponseResult<StringColibriResponse> objectResponseResult = await ReadObjectResponseAsync<StringColibriResponse>(response_, headers_, cancellationToken).ConfigureAwait(false);
					if (objectResponseResult.Object == null)
					{
						throw new ApiException("Response was null which was not expected.", status_, objectResponseResult.Text, headers_, null);
					}
					return objectResponseResult.Object;
				}
				string text = ((response_.Content != null) ? (await response_.Content.ReadAsStringAsync().ConfigureAwait(false)) : null);
				string response = text;
				throw new ApiException("The HTTP status code of the response was not expected (" + status_ + ").", status_, response, headers_, null);
			}
			finally
			{
				if (disposeResponse_)
				{
					response_.Dispose();
				}
			}
		}
		finally
		{
			if (disposeClient_)
			{
				client_.Dispose();
			}
		}
	}

	public virtual Task<SearchResponseListColibriResponse> SearchAsync(string x_correlation_id, SearchRequest body)
	{
		return SearchAsync(x_correlation_id, body, CancellationToken.None);
	}

	public virtual async Task<SearchResponseListColibriResponse> SearchAsync(string x_correlation_id, SearchRequest body, CancellationToken cancellationToken)
	{
		StringBuilder stringBuilder = new StringBuilder();
		stringBuilder.Append((BaseUrl != null) ? BaseUrl.TrimEnd('/') : "").Append("/SearchBar/Search");
		HttpClient client_ = _httpClient;
		bool disposeClient_ = false;
		try
		{
			using HttpRequestMessage request_ = new HttpRequestMessage();
			if (x_correlation_id != null)
			{
				request_.Headers.TryAddWithoutValidation("x-correlation-id", ConvertToString(x_correlation_id, CultureInfo.InvariantCulture));
			}
			StringContent stringContent = new StringContent(JsonConvert.SerializeObject(body, _settings.Value));
			stringContent.Headers.ContentType = MediaTypeHeaderValue.Parse("application/json");
			request_.Content = stringContent;
			request_.Method = new HttpMethod("POST");
			request_.Headers.Accept.Add(MediaTypeWithQualityHeaderValue.Parse("text/plain"));
			string uriString = stringBuilder.ToString();
			request_.RequestUri = new Uri(uriString, UriKind.RelativeOrAbsolute);
			HttpResponseMessage response_ = await client_.SendAsync(request_, HttpCompletionOption.ResponseHeadersRead, cancellationToken).ConfigureAwait(false);
			bool disposeResponse_ = true;
			try
			{
				Dictionary<string, IEnumerable<string>> headers_ = response_.Headers.ToDictionary((KeyValuePair<string, IEnumerable<string>> h_) => h_.Key, (KeyValuePair<string, IEnumerable<string>> h_) => h_.Value);
				if (response_.Content != null && response_.Content.Headers != null)
				{
					foreach (KeyValuePair<string, IEnumerable<string>> header in response_.Content.Headers)
					{
						headers_[header.Key] = header.Value;
					}
				}
				int status_ = (int)response_.StatusCode;
				if (status_ == 200)
				{
					ObjectResponseResult<SearchResponseListColibriResponse> objectResponseResult = await ReadObjectResponseAsync<SearchResponseListColibriResponse>(response_, headers_, cancellationToken).ConfigureAwait(false);
					if (objectResponseResult.Object == null)
					{
						throw new ApiException("Response was null which was not expected.", status_, objectResponseResult.Text, headers_, null);
					}
					return objectResponseResult.Object;
				}
				string text = ((response_.Content != null) ? (await response_.Content.ReadAsStringAsync().ConfigureAwait(false)) : null);
				string response = text;
				throw new ApiException("The HTTP status code of the response was not expected (" + status_ + ").", status_, response, headers_, null);
			}
			finally
			{
				if (disposeResponse_)
				{
					response_.Dispose();
				}
			}
		}
		finally
		{
			if (disposeClient_)
			{
				client_.Dispose();
			}
		}
	}

	public virtual Task<BooleanColibriResponse> UpdateClientAsync(string x_correlation_id, UpdateClientRequest body)
	{
		return UpdateClientAsync(x_correlation_id, body, CancellationToken.None);
	}

	public virtual async Task<BooleanColibriResponse> UpdateClientAsync(string x_correlation_id, UpdateClientRequest body, CancellationToken cancellationToken)
	{
		StringBuilder stringBuilder = new StringBuilder();
		stringBuilder.Append((BaseUrl != null) ? BaseUrl.TrimEnd('/') : "").Append("/SearchBar/UpdateClient");
		HttpClient client_ = _httpClient;
		bool disposeClient_ = false;
		try
		{
			using HttpRequestMessage request_ = new HttpRequestMessage();
			if (x_correlation_id != null)
			{
				request_.Headers.TryAddWithoutValidation("x-correlation-id", ConvertToString(x_correlation_id, CultureInfo.InvariantCulture));
			}
			StringContent stringContent = new StringContent(JsonConvert.SerializeObject(body, _settings.Value));
			stringContent.Headers.ContentType = MediaTypeHeaderValue.Parse("application/json");
			request_.Content = stringContent;
			request_.Method = new HttpMethod("POST");
			request_.Headers.Accept.Add(MediaTypeWithQualityHeaderValue.Parse("text/plain"));
			string uriString = stringBuilder.ToString();
			request_.RequestUri = new Uri(uriString, UriKind.RelativeOrAbsolute);
			HttpResponseMessage response_ = await client_.SendAsync(request_, HttpCompletionOption.ResponseHeadersRead, cancellationToken).ConfigureAwait(false);
			bool disposeResponse_ = true;
			try
			{
				Dictionary<string, IEnumerable<string>> headers_ = response_.Headers.ToDictionary((KeyValuePair<string, IEnumerable<string>> h_) => h_.Key, (KeyValuePair<string, IEnumerable<string>> h_) => h_.Value);
				if (response_.Content != null && response_.Content.Headers != null)
				{
					foreach (KeyValuePair<string, IEnumerable<string>> header in response_.Content.Headers)
					{
						headers_[header.Key] = header.Value;
					}
				}
				int status_ = (int)response_.StatusCode;
				if (status_ == 200)
				{
					ObjectResponseResult<BooleanColibriResponse> objectResponseResult = await ReadObjectResponseAsync<BooleanColibriResponse>(response_, headers_, cancellationToken).ConfigureAwait(false);
					if (objectResponseResult.Object == null)
					{
						throw new ApiException("Response was null which was not expected.", status_, objectResponseResult.Text, headers_, null);
					}
					return objectResponseResult.Object;
				}
				string text = ((response_.Content != null) ? (await response_.Content.ReadAsStringAsync().ConfigureAwait(false)) : null);
				string response = text;
				throw new ApiException("The HTTP status code of the response was not expected (" + status_ + ").", status_, response, headers_, null);
			}
			finally
			{
				if (disposeResponse_)
				{
					response_.Dispose();
				}
			}
		}
		finally
		{
			if (disposeClient_)
			{
				client_.Dispose();
			}
		}
	}

	public virtual Task<TransferResponseColibriResponse> C2CAsync(string x_correlation_id, TransferRequest body)
	{
		return C2CAsync(x_correlation_id, body, CancellationToken.None);
	}

	public virtual async Task<TransferResponseColibriResponse> C2CAsync(string x_correlation_id, TransferRequest body, CancellationToken cancellationToken)
	{
		StringBuilder stringBuilder = new StringBuilder();
		stringBuilder.Append((BaseUrl != null) ? BaseUrl.TrimEnd('/') : "").Append("/Transfer/C2C");
		HttpClient client_ = _httpClient;
		bool disposeClient_ = false;
		try
		{
			using HttpRequestMessage request_ = new HttpRequestMessage();
			if (x_correlation_id != null)
			{
				request_.Headers.TryAddWithoutValidation("x-correlation-id", ConvertToString(x_correlation_id, CultureInfo.InvariantCulture));
			}
			StringContent stringContent = new StringContent(JsonConvert.SerializeObject(body, _settings.Value));
			stringContent.Headers.ContentType = MediaTypeHeaderValue.Parse("application/json");
			request_.Content = stringContent;
			request_.Method = new HttpMethod("POST");
			request_.Headers.Accept.Add(MediaTypeWithQualityHeaderValue.Parse("text/plain"));
			string uriString = stringBuilder.ToString();
			request_.RequestUri = new Uri(uriString, UriKind.RelativeOrAbsolute);
			HttpResponseMessage response_ = await client_.SendAsync(request_, HttpCompletionOption.ResponseHeadersRead, cancellationToken).ConfigureAwait(false);
			bool disposeResponse_ = true;
			try
			{
				Dictionary<string, IEnumerable<string>> headers_ = response_.Headers.ToDictionary((KeyValuePair<string, IEnumerable<string>> h_) => h_.Key, (KeyValuePair<string, IEnumerable<string>> h_) => h_.Value);
				if (response_.Content != null && response_.Content.Headers != null)
				{
					foreach (KeyValuePair<string, IEnumerable<string>> header in response_.Content.Headers)
					{
						headers_[header.Key] = header.Value;
					}
				}
				int status_ = (int)response_.StatusCode;
				if (status_ == 200)
				{
					ObjectResponseResult<TransferResponseColibriResponse> objectResponseResult = await ReadObjectResponseAsync<TransferResponseColibriResponse>(response_, headers_, cancellationToken).ConfigureAwait(false);
					if (objectResponseResult.Object == null)
					{
						throw new ApiException("Response was null which was not expected.", status_, objectResponseResult.Text, headers_, null);
					}
					return objectResponseResult.Object;
				}
				string text = ((response_.Content != null) ? (await response_.Content.ReadAsStringAsync().ConfigureAwait(false)) : null);
				string response = text;
				throw new ApiException("The HTTP status code of the response was not expected (" + status_ + ").", status_, response, headers_, null);
			}
			finally
			{
				if (disposeResponse_)
				{
					response_.Dispose();
				}
			}
		}
		finally
		{
			if (disposeClient_)
			{
				client_.Dispose();
			}
		}
	}

	public virtual Task<BooleanColibriResponse> RegisterDestinationAccountAsync(string x_correlation_id, RegisterDestinationAccountRequest body)
	{
		return RegisterDestinationAccountAsync(x_correlation_id, body, CancellationToken.None);
	}

	public virtual async Task<BooleanColibriResponse> RegisterDestinationAccountAsync(string x_correlation_id, RegisterDestinationAccountRequest body, CancellationToken cancellationToken)
	{
		StringBuilder stringBuilder = new StringBuilder();
		stringBuilder.Append((BaseUrl != null) ? BaseUrl.TrimEnd('/') : "").Append("/Transfer/RegisterDestinationAccount");
		HttpClient client_ = _httpClient;
		bool disposeClient_ = false;
		try
		{
			using HttpRequestMessage request_ = new HttpRequestMessage();
			if (x_correlation_id != null)
			{
				request_.Headers.TryAddWithoutValidation("x-correlation-id", ConvertToString(x_correlation_id, CultureInfo.InvariantCulture));
			}
			StringContent stringContent = new StringContent(JsonConvert.SerializeObject(body, _settings.Value));
			stringContent.Headers.ContentType = MediaTypeHeaderValue.Parse("application/json");
			request_.Content = stringContent;
			request_.Method = new HttpMethod("POST");
			request_.Headers.Accept.Add(MediaTypeWithQualityHeaderValue.Parse("text/plain"));
			string uriString = stringBuilder.ToString();
			request_.RequestUri = new Uri(uriString, UriKind.RelativeOrAbsolute);
			HttpResponseMessage response_ = await client_.SendAsync(request_, HttpCompletionOption.ResponseHeadersRead, cancellationToken).ConfigureAwait(false);
			bool disposeResponse_ = true;
			try
			{
				Dictionary<string, IEnumerable<string>> headers_ = response_.Headers.ToDictionary((KeyValuePair<string, IEnumerable<string>> h_) => h_.Key, (KeyValuePair<string, IEnumerable<string>> h_) => h_.Value);
				if (response_.Content != null && response_.Content.Headers != null)
				{
					foreach (KeyValuePair<string, IEnumerable<string>> header in response_.Content.Headers)
					{
						headers_[header.Key] = header.Value;
					}
				}
				int status_ = (int)response_.StatusCode;
				if (status_ == 200)
				{
					ObjectResponseResult<BooleanColibriResponse> objectResponseResult = await ReadObjectResponseAsync<BooleanColibriResponse>(response_, headers_, cancellationToken).ConfigureAwait(false);
					if (objectResponseResult.Object == null)
					{
						throw new ApiException("Response was null which was not expected.", status_, objectResponseResult.Text, headers_, null);
					}
					return objectResponseResult.Object;
				}
				string text = ((response_.Content != null) ? (await response_.Content.ReadAsStringAsync().ConfigureAwait(false)) : null);
				string response = text;
				throw new ApiException("The HTTP status code of the response was not expected (" + status_ + ").", status_, response, headers_, null);
			}
			finally
			{
				if (disposeResponse_)
				{
					response_.Dispose();
				}
			}
		}
		finally
		{
			if (disposeClient_)
			{
				client_.Dispose();
			}
		}
	}

	public virtual Task<GetUserTransferResponseListColibriResponse> GetAccountsDestinationByUserIdAsync(string userId, string x_correlation_id)
	{
		return GetAccountsDestinationByUserIdAsync(userId, x_correlation_id, CancellationToken.None);
	}

	public virtual async Task<GetUserTransferResponseListColibriResponse> GetAccountsDestinationByUserIdAsync(string userId, string x_correlation_id, CancellationToken cancellationToken)
	{
		StringBuilder stringBuilder = new StringBuilder();
		stringBuilder.Append((BaseUrl != null) ? BaseUrl.TrimEnd('/') : "").Append("/Transfer/GetAccountsDestinationByUserId?");
		if (userId != null)
		{
			stringBuilder.Append(Uri.EscapeDataString("userId") + "=").Append(Uri.EscapeDataString(ConvertToString(userId, CultureInfo.InvariantCulture))).Append("&");
		}
		stringBuilder.Length--;
		HttpClient client_ = _httpClient;
		bool disposeClient_ = false;
		try
		{
			using HttpRequestMessage request_ = new HttpRequestMessage();
			if (x_correlation_id != null)
			{
				request_.Headers.TryAddWithoutValidation("x-correlation-id", ConvertToString(x_correlation_id, CultureInfo.InvariantCulture));
			}
			request_.Content = new StringContent(string.Empty, Encoding.UTF8, "text/plain");
			request_.Method = new HttpMethod("POST");
			request_.Headers.Accept.Add(MediaTypeWithQualityHeaderValue.Parse("text/plain"));
			string uriString = stringBuilder.ToString();
			request_.RequestUri = new Uri(uriString, UriKind.RelativeOrAbsolute);
			HttpResponseMessage response_ = await client_.SendAsync(request_, HttpCompletionOption.ResponseHeadersRead, cancellationToken).ConfigureAwait(false);
			bool disposeResponse_ = true;
			try
			{
				Dictionary<string, IEnumerable<string>> headers_ = response_.Headers.ToDictionary((KeyValuePair<string, IEnumerable<string>> h_) => h_.Key, (KeyValuePair<string, IEnumerable<string>> h_) => h_.Value);
				if (response_.Content != null && response_.Content.Headers != null)
				{
					foreach (KeyValuePair<string, IEnumerable<string>> header in response_.Content.Headers)
					{
						headers_[header.Key] = header.Value;
					}
				}
				int status_ = (int)response_.StatusCode;
				if (status_ == 200)
				{
					ObjectResponseResult<GetUserTransferResponseListColibriResponse> objectResponseResult = await ReadObjectResponseAsync<GetUserTransferResponseListColibriResponse>(response_, headers_, cancellationToken).ConfigureAwait(false);
					if (objectResponseResult.Object == null)
					{
						throw new ApiException("Response was null which was not expected.", status_, objectResponseResult.Text, headers_, null);
					}
					return objectResponseResult.Object;
				}
				string text = ((response_.Content != null) ? (await response_.Content.ReadAsStringAsync().ConfigureAwait(false)) : null);
				string response = text;
				throw new ApiException("The HTTP status code of the response was not expected (" + status_ + ").", status_, response, headers_, null);
			}
			finally
			{
				if (disposeResponse_)
				{
					response_.Dispose();
				}
			}
		}
		finally
		{
			if (disposeClient_)
			{
				client_.Dispose();
			}
		}
	}

	protected virtual async Task<ObjectResponseResult<T>> ReadObjectResponseAsync<T>(HttpResponseMessage response, IReadOnlyDictionary<string, IEnumerable<string>> headers, CancellationToken cancellationToken)
	{
		if (response == null || response.Content == null)
		{
			return new ObjectResponseResult<T>(default, string.Empty);
		}
		if (ReadResponseAsString)
		{
			string text = await response.Content.ReadAsStringAsync().ConfigureAwait(false);
			try
			{
				T responseObject = JsonConvert.DeserializeObject<T>(text, JsonSerializerSettings);
				return new ObjectResponseResult<T>(responseObject, text);
			}
			catch (JsonException innerException)
			{
				throw new ApiException("Could not deserialize the response body string as " + typeof(T).FullName + ".", (int)response.StatusCode, text, headers, innerException);
			}
		}
		try
		{
			using Stream stream = await response.Content.ReadAsStreamAsync().ConfigureAwait(false);
			using StreamReader reader = new StreamReader(stream);
			using JsonTextReader reader2 = new JsonTextReader(reader);
			T responseObject2 = JsonSerializer.Create(JsonSerializerSettings).Deserialize<T>(reader2);
			return new ObjectResponseResult<T>(responseObject2, string.Empty);
		}
		catch (JsonException innerException2)
		{
			throw new ApiException("Could not deserialize the response body stream as " + typeof(T).FullName + ".", (int)response.StatusCode, string.Empty, headers, innerException2);
		}
	}

	private string ConvertToString(object value, CultureInfo cultureInfo)
	{
		if (value == null)
		{
			return "";
		}
		if (value is Enum)
		{
			string name = Enum.GetName(value.GetType(), value);
			if (name != null)
			{
				FieldInfo declaredField = value.GetType().GetTypeInfo().GetDeclaredField(name);
				if (declaredField != null && declaredField.GetCustomAttribute(typeof(EnumMemberAttribute)) is EnumMemberAttribute enumMemberAttribute)
				{
					if (enumMemberAttribute.Value == null)
					{
						return name;
					}
					return enumMemberAttribute.Value;
				}
				string text = Convert.ToString(Convert.ChangeType(value, Enum.GetUnderlyingType(value.GetType()), cultureInfo));
				if (text != null)
				{
					return text;
				}
				return string.Empty;
			}
		}
		else
		{
			if (value is bool)
			{
				return Convert.ToString((bool)value, cultureInfo).ToLowerInvariant();
			}
			if (value is byte[])
			{
				return Convert.ToBase64String((byte[])value);
			}
			if (value.GetType().IsArray)
			{
				IEnumerable<object> enumerable = ((Array)value).OfType<object>();
				return string.Join(",", enumerable.Select((object o) => ConvertToString(o, cultureInfo)));
			}
		}
		string text2 = Convert.ToString(value, cultureInfo);
		if (text2 != null)
		{
			return text2;
		}
		return "";
	}
}
