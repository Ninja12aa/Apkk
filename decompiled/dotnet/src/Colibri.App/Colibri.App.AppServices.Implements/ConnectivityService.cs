using System;
using System.Net.Http;
using System.Threading.Tasks;
using Colibri.App.AppServices.Contracts;
using Java.Net;
using Microsoft.Maui.Controls;
using Microsoft.Maui.Networking;

namespace Colibri.App.AppServices.Implements;

public class ConnectivityService(ILogService logService, IHttpClientFactory httpClientFactory, IAlertService alertService) : IConnectivityService
{
	private readonly ILogService _logService = logService;

	private readonly IHttpClientFactory _httpClientFactory = httpClientFactory;

	private readonly IAlertService _alertService = alertService;

	public async Task<bool> ValidateConnectivityAsync(bool closeApp = false, bool showToast = true, bool showAlert = false)
	{
		_logService.LogInformation("ValidateConnectivityAsync", "Validando conexión...");
		try
		{
			NetworkAccess networkAccess = Connectivity.Current.NetworkAccess;
			if (networkAccess != NetworkAccess.Internet)
			{
				_logService.LogInformation("ValidateConnectivityAsync", "Sin conexión a Wi-Fi, datos o punto de acceso.");
				await ShowConnectivityErrorAsync(showToast, showAlert, closeApp);
				return false;
			}
			if (!(await HasInternetAccessAsync()))
			{
				_logService.LogInformation("ValidateConnectivityAsync", "Sin acceso a internet.");
				await ShowConnectivityErrorAsync(showToast, showAlert, closeApp);
				return false;
			}
			return true;
		}
		catch (Exception exception)
		{
			_logService.LogError("ValidateConnectivityAsync", exception);
			return false;
		}
	}

	private async Task ShowConnectivityErrorAsync(bool showToast, bool showAlert, bool closeApp)
	{
		if (showToast)
		{
			await _alertService.ShowToastAsync("Verifica tu conexión a internet y vuelve a intentarlo.");
		}
		else if (showAlert)
		{
			await _alertService.ShowToastAsync("Verifica tu conexión a internet y vuelve a intentarlo.");
		}
		if (closeApp)
		{
			CloseApp();
		}
	}

	private async Task<bool> HasInternetAccessAsync(string host = "https://www.google.com")
	{
		try
		{
			using HttpClient client = _httpClientFactory.CreateClient("CutomAppHttpClient");
			using HttpResponseMessage httpResponseMessage = await client.GetAsync(host);
			if (httpResponseMessage.IsSuccessStatusCode)
			{
				return true;
			}
		}
		catch (HttpRequestException ex) when (ex.InnerException is SocketTimeoutException)
		{
			_logService.LogError("HasInternetAccessAsync", ex);
		}
		catch (HttpRequestException ex2) when (ex2.InnerException is UnknownHostException)
		{
			_logService.LogError("HasInternetAccessAsync", ex2);
		}
		catch (Exception exception)
		{
			_logService.LogError("HasInternetAccessAsync", exception);
		}
		return false;
	}

	private static void CloseApp()
	{
		Application.Current?.CloseWindow(Application.Current.Windows[0].Page.Window);
	}
}
