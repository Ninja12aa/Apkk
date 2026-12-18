using System;
using System.Threading.Tasks;
using Colibri.App.AppServices.Contracts;
using Colibri.App.Services.Contracts;
using Microsoft.Maui.ApplicationModel;

namespace Colibri.App.Services.Implements;

public class BrowserService(ILogService logService, IAlertService alertService) : IBrowserService
{
	private readonly ILogService _logService = logService;

	private readonly IAlertService _alertService = alertService;

	public async Task OpenUrlInExternalBrowserAsync(string url, BrowserLaunchMode browserLaunchMode = BrowserLaunchMode.External)
	{
		_ = 1;
		try
		{
			if (!string.IsNullOrEmpty(url))
			{
				Uri uri = new Uri(url);
				await Browser.Default.OpenAsync(uri, browserLaunchMode);
			}
			else
			{
				await _alertService.ShowToastAsync("Ocurrió un error al abrir la url en el navegador");
			}
		}
		catch (Exception exception)
		{
			_logService.LogError("OpenUrlInExternalBrowserAsync", exception);
		}
	}

	public async Task OpenUrlWithOptionsBrowserAsync(string url, BrowserLaunchOptions options)
	{
		_ = 1;
		try
		{
			if (!string.IsNullOrEmpty(url))
			{
				Uri uri = new Uri(url);
				await Browser.Default.OpenAsync(uri, options);
			}
			else
			{
				await _alertService.ShowToastAsync("Ocurrió un error al abrir la url en el navegador");
			}
		}
		catch (Exception exception)
		{
			_logService.LogError("OpenUrlWithOptionsBrowser", exception);
		}
	}
}
