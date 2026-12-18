using System;
using System.Threading.Tasks;
using Colibri.App.AppServices.Contracts;
using Colibri.App.Data;
using Colibri.App.Helpers;
using Colibri.Models.Enums;
using CommunityToolkit.Mvvm.Input;
using Microsoft.Extensions.Configuration;
using Microsoft.Maui.ApplicationModel;
using Microsoft.Maui.Controls;
using Microsoft.Maui.Devices;

namespace Colibri.App.ViewModels.Auth;

public class LoginPageViewModel : BaseViewModel
{
	private IAsyncRelayCommand _logInCommand;

	private IAsyncRelayCommand _registerCommand;

	public IAsyncRelayCommand LogInCommand => _logInCommand;

	public IAsyncRelayCommand RegisterCommand => _registerCommand;

	public LoginPageViewModel(LocalDbService localDB, IConnectivityService connectivityService, IConfiguration configuration)
	{
		_localDB = localDB;
		_connectivityService = connectivityService;
		_configuration = configuration;
		InitializeCommands();
	}

	private void InitializeCommands()
	{
		_logInCommand = new AsyncRelayCommand(async () =>
		{
			if (IsBusy)
			{
				return;
			}
			IsBusy = true;
			ChangeCanExecuteCommand(canExecute: false, _logInCommand);
			try
			{
				_loadingService.ShowLoading();
				await LogInProcessAsync();
			}
			catch (Exception exception)
			{
				_logService.LogError("LogInCommand", exception);
			}
			finally
			{
				_loadingService.HideLoading();
				ChangeCanExecuteCommand(canExecute: true, _logInCommand);
				IsBusy = false;
			}
		}, () => CanExecuteCommand && !IsBusy);
		_registerCommand = new AsyncRelayCommand(async () =>
		{
			if (IsBusy)
			{
				return;
			}
			IsBusy = true;
			ChangeCanExecuteCommand(canExecute: false, _registerCommand);
			try
			{
				_loadingService.ShowLoading();
				await RegisterProcessAsync();
			}
			catch (Exception exception)
			{
				_logService.LogError("RegisterCommand", exception);
			}
			finally
			{
				_loadingService.HideLoading();
				ChangeCanExecuteCommand(canExecute: true, _registerCommand);
				IsBusy = false;
			}
		}, () => CanExecuteCommand && !IsBusy);
	}

	private async Task RegisterProcessAsync()
	{
		_logService.LogInformation("RegisterProcessAsync", string.Empty);
		try
		{
			if (await _connectivityService.ValidateConnectivityAsync() && await _alertService.ShowConfirmAsync(TextResourceProvider.GetCopy("MGTIC"), TextResourceProvider.GetCopy("MGTAYC"), TextResourceProvider.GetCopy("BNTCL"), null))
			{
				string settingApp = _localDB.GetSettingApp(GetAppSettings.Onboarding.ToString());
				if (!string.IsNullOrEmpty(settingApp))
				{
					BrowserLaunchOptions options = new BrowserLaunchOptions
					{
						Flags = BrowserLaunchFlags.PresentAsPageSheet,
						LaunchMode = ((!(DeviceInfo.Platform == DevicePlatform.iOS)) ? BrowserLaunchMode.External : BrowserLaunchMode.SystemPreferred),
						TitleMode = BrowserTitleMode.Hide
					};
					await _browserService.OpenUrlWithOptionsBrowserAsync(settingApp, options);
				}
				else
				{
					await _alertService.ShowAlertAsync(TextResourceProvider.GetCopy("MGTS"), TextResourceProvider.GetCopy("MGTETL"), TextResourceProvider.GetCopy("BNTA"), null);
				}
			}
		}
		catch (Exception exception)
		{
			_logService.LogError("RegisterProcessAsync", exception);
		}
	}

	private async Task LogInProcessAsync()
	{
		try
		{
			if (await _connectivityService.ValidateConnectivityAsync())
			{
				((App)Application.Current).ShowEmailLoginPage();
			}
		}
		catch (Exception exception)
		{
			_logService.LogError("LogInProcessAsync", exception);
		}
	}
}
