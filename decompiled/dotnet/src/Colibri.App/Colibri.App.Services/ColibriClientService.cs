using System;
using System.CodeDom.Compiler;
using System.Net.Http;
using System.Text.RegularExpressions;
using System.Text.RegularExpressions.Generated;
using System.Threading.Tasks;
using Colibri.App.AppServices.Contracts;
using Colibri.App.Data;
using Colibri.Models.Enums;
using Microsoft.Extensions.Configuration;
using Microsoft.Maui.ApplicationModel;
using Microsoft.Maui.Devices;
using Microsoft.Maui.Storage;
using Newtonsoft.Json;

namespace Colibri.App.Services;

internal class ColibriClientService(LocalDbService localDb, IHttpClientFactory httpClientFactory, ILogService logService, IConfiguration configuration)
{
	private readonly LocalDbService _localDb = localDb;

	private readonly IHttpClientFactory _httpClientFactory = httpClientFactory;

	private readonly ILogService _logService = logService;

	private readonly IConfiguration _configuration = configuration;

	[GeneratedRegex("[^a-zA-Z0-9]")]
	[GeneratedCode("System.Text.RegularExpressions.Generator", "10.0.14.32716")]
	private static Regex MyRegex()
	{
		return _003CRegexGenerator_g_003EFAEBA75AECD565C557FD0F7EEA5CC4C3570ECDC0E3B859FBB643DA469935D432F__MyRegex_0.Instance;
	}

	public async Task<HttpClient> GetHttpColibriClientConfigAsync(string clientName = "ColibriClient", string token = null)
	{
		string baseUrl = _localDb.GetSettingApp(GetAppSettings.BaseUrl.ToString());
		string correlationId = await GetCorrelationIdAsync();
		HttpClient httpClient = _httpClientFactory.CreateClient(clientName);
		httpClient.BaseAddress = new Uri(baseUrl);
		httpClient = await GetDefaultHeaders(httpClient, token);
		httpClient.DefaultRequestHeaders.Add("x-correlation-id", correlationId);
		return httpClient;
	}

	public async Task<string> GetCorrelationIdAsync()
	{
		string correlationId = Guid.NewGuid().ToString();
		try
		{
			correlationId += await SecureStorage.Default.GetAsync("EmailKey");
		}
		catch (Exception exception)
		{
			_logService.LogError("GetCorrelationIdAsync", exception);
		}
		return correlationId;
	}

	private async Task<HttpClient> GetDefaultHeaders(HttpClient httpClient, string token = null)
	{
		string text = await GetCorrelationIdAsync();
		string text2 = (string.IsNullOrWhiteSpace(token) ? _localDb.GetSettingApp(GetAppSettings.TokenBaseUrl.ToString()) : token);
		httpClient.DefaultRequestHeaders.Add("Authorization", "Bearer " + text2);
		httpClient.DefaultRequestHeaders.Add("x-correlation-id", text);
		httpClient.DefaultRequestHeaders.Add("x-idempotency-key", Guid.NewGuid().ToString("N"));
		httpClient.DefaultRequestHeaders.Add("x-app-version", AppInfo.Current.VersionString);
		httpClient.DefaultRequestHeaders.Add("x-client-platform", DeviceInfo.Current.Platform.ToString());
		httpClient.DefaultRequestHeaders.Add("x-os-version", DeviceInfo.Current.VersionString);
		httpClient.DefaultRequestHeaders.Add("x-device-model", DeviceInfo.Current.Model);
		SetUserAgentHeader(httpClient);
		_logService.LogInformation("GetDefaultHeaders", "Solicitud: " + JsonConvert.SerializeObject(httpClient.DefaultRequestHeaders));
		return httpClient;
	}

	private void SetUserAgentHeader(HttpClient httpClient)
	{
		string text = MyRegex().Replace(AppInfo.Current.Name ?? _configuration["ColibriConfig:AppName"], string.Empty);
		if (string.IsNullOrWhiteSpace(text))
		{
			text = "BroxelAppId" + _configuration["ColibriConfig:IdApp"];
		}
		string text2 = $"{text}/{AppInfo.Current.VersionString} (Platform/{DeviceInfo.Current.Platform}; OS/{DeviceInfo.Current.VersionString}; Device/{DeviceInfo.Current.Model};)";
		httpClient.DefaultRequestHeaders.UserAgent.Clear();
		httpClient.DefaultRequestHeaders.UserAgent.ParseAdd(text2);
	}
}
