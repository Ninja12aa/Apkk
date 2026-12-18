using System;
using System.Collections.Generic;
using System.Linq;
using System.Net;
using System.Net.Http;
using System.Text;
using System.Threading.Tasks;
using Colibri.App.AppServices.Contracts;
using Colibri.App.Data;
using Colibri.App.Helpers;
using Colibri.App.Models.Azure;
using Colibri.App.Models.Enums;
using Colibri.App.Services.Contracts;
using Colibri.Models.Enums;
using Java.Net;
using Microsoft.Extensions.Configuration;
using Microsoft.Maui.ApplicationModel;
using Newtonsoft.Json;

namespace Colibri.App.Services.Implements;

public class AppStatusService(ILogService logService, LocalDbService localDB, IHttpClientFactory httpClientFactory, IConnectivityService connectivityService, IConfiguration configuration, IAlertService alertService) : IAppStatusService
{
	private readonly ILogService _logService = logService;

	private readonly IConfiguration _configuration = configuration;

	private readonly IAlertService _alertService = alertService;

	private readonly IConnectivityService _connectivityService = connectivityService;

	private readonly IHttpClientFactory _httpClientFactory = httpClientFactory;

	private readonly LocalDbService _localDB = localDB;

	private const string ConnectionErrorMsg = "Se perdió la conexión con el servidor. Inténtalo de nuevo.";

	public IConfiguration Configuration => _configuration;

	public async Task<List<ResponseAppMnto>> GetAppStatusAsync(RequestAppMnto request)
	{
		List<ResponseAppMnto> response = new List<ResponseAppMnto>();
		try
		{
			using HttpClient client = _httpClientFactory.CreateClient("CutomAppHttpClient");
			string settingApp = _localDB.GetSettingApp(GetAppSettings.UrlAppStatus.ToString());
			client.BaseAddress = new Uri(settingApp);
			string text = JsonConvert.SerializeObject(request);
			StringContent stringContent = new StringContent(text, Encoding.UTF8, "application/json");
			using HttpResponseMessage responseService = await client.PostAsync(string.Empty, stringContent);
			response = JsonConvert.DeserializeObject<List<ResponseAppMnto>>(await responseService.Content.ReadAsStringAsync());
			_logService.LogInformation("GetAppStatusAsync", $"Status: {response?.FirstOrDefault()?.Status}");
			if (response == null)
			{
				response = new List<ResponseAppMnto>();
			}
			return response;
		}
		catch (HttpRequestException ex) when (ex.InnerException is SocketTimeoutException)
		{
			_logService.LogError("GetAppStatusAsync", ex);
			await _alertService.ShowToastAsync("Se perdió la conexión con el servidor. Inténtalo de nuevo.");
		}
		catch (HttpRequestException ex2) when (ex2.InnerException is UnknownHostException)
		{
			_logService.LogError("GetAppStatusAsync", ex2);
			await _alertService.ShowToastAsync("Se perdió la conexión con el servidor. Inténtalo de nuevo.");
		}
		catch (WebException exception)
		{
			_logService.LogError("GetAppStatusAsync", exception);
			await _alertService.ShowToastAsync("Se perdió la conexión con el servidor. Inténtalo de nuevo.");
		}
		catch (HttpRequestException exception2)
		{
			_logService.LogError("GetAppStatusAsync", exception2);
			await _alertService.ShowToastAsync(TextResourceProvider.GetCopy("MGTCIC"));
		}
		catch (Exception exception3)
		{
			_logService.LogError("GetAppStatusAsync", exception3);
		}
		return response;
	}

	public async Task<(bool, string)> InvalidAppStatusAsync()
	{
		(bool, string Empty) validAppStatus = (false, Empty: string.Empty);
		try
		{
			if (!(await _connectivityService.ValidateConnectivityAsync()))
			{
				return (false, string.Empty);
			}
			int.TryParse(_configuration["AppStatus:IdApp"], out var result);
			int? num = (await GetAppStatusAsync(new RequestAppMnto
			{
				IdApp = result,
				Version = AppInfo.Current.VersionString
			}))?.FirstOrDefault()?.Status;
			if (num.HasValue && num > 0)
			{
				if (num == 128)
				{
					return validAppStatus;
				}
				ValidateAppStatusAzure validateAppStatusAzure = new ValidateAppStatusAzure(num.Value);
				if (!string.IsNullOrEmpty(validateAppStatusAzure.Message) && (validateAppStatusAzure.StatusApp == StatusAppCodes.InMaintenance || validateAppStatusAzure.StatusApp == StatusAppCodes.NoAccess))
				{
					_logService.LogInformation("InvalidAppStatusAsync", "Estatus de aplicativo no valido.");
					return (true, validateAppStatusAzure.Message);
				}
			}
		}
		catch (Exception exception)
		{
			_logService.LogError("InvalidAppStatusAsync", exception);
		}
		return validAppStatus;
	}
}
