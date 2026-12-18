using System;
using System.Threading.Tasks;
using Colibri.App.AppServices.Managers;
using Colibri.App.Data;
using Colibri.App.Helpers;
using Colibri.App.Models.Card;
using Colibri.App.Models.Security;
using Colibri.App.Services;
using Colibri.Models.Enums;
using CommunityToolkit.Maui.Core;
using Microsoft.Extensions.Configuration;
using Microsoft.Maui.Controls;
using Microsoft.Maui.Devices;
using Microsoft.Maui.Storage;
using Newtonsoft.Json;

namespace Colibri.App.ViewModels.Home;

public class AddCardsPageViewModel : BaseViewModel
{
	private readonly SsoTokenClient _ssoTokenClient;

	private string _componentUrl = string.Empty;

	private WebViewSource _source;

	public string ComponentUrl
	{
		get
		{
			return _componentUrl;
		}
		set
		{
			_componentUrl = value;
			OnPropertyChanged("ComponentUrl");
		}
	}

	public WebViewSource Source
	{
		get
		{
			return _source;
		}
		set
		{
			if (!object.Equals(_source, value))
			{
				_source = value;
				OnPropertyChanged("Source");
			}
		}
	}

	public AddCardsPageViewModel(LocalDbService localDB, SsoTokenClient ssoTokenClient, IConfiguration configuration)
	{
		_localDB = localDB;
		_configuration = configuration;
		_ssoTokenClient = ssoTokenClient;
	}

	public async Task LoadInitialDataAsync()
	{
		string text = await SecureStorage.Default.GetAsync("EmailKey");
		string urlSetting = _localDB.GetSettingApp(GetAppSettings.SecureComponents.ToString());
		string text2 = _configuration["SSOConfig:TokenClient:CustomParamsByAppForToken:CustomApp"];
		if (!string.IsNullOrEmpty(urlSetting) && !string.IsNullOrEmpty(text) && !string.IsNullOrEmpty(text2))
		{
			GetTokenRequest getTokenRequest = new GetTokenRequest();
			getTokenRequest.Parameters.Add("custom.registryCard", "true");
			getTokenRequest.Parameters.Add("custom.app", text2);
			getTokenRequest.Parameters.Add("custom.culture", "es");
			getTokenRequest.Parameters.Add("custom.platform", DeviceInfo.Platform.ToString());
			getTokenRequest.Parameters.Add("custom.email", text);
			ResponseBaseSso responseBaseSso = await _ssoTokenClient.GetSSOTokenAsync(getTokenRequest);
			if (responseBaseSso.Success && !string.IsNullOrEmpty(responseBaseSso.BearerToken))
			{
				ComponentUrl = urlSetting + "RegisterCardComponent/Index?token=" + responseBaseSso.BearerToken;
				Source = new UrlWebViewSource
				{
					Url = ComponentUrl
				};
			}
		}
	}

	public async Task HandleEventResponseFromSCAsync(string data)
	{
		try
		{
			if (string.IsNullOrEmpty(data))
			{
				await DisplayMessageAsync(TextResourceProvider.GetCopy("MGTESTL"), exitComponent: true);
				return;
			}
			RegisterCardResponse registerCardResponse = JsonConvert.DeserializeObject<RegisterCardResponse>(data);
			switch (registerCardResponse.Message)
			{
			case "InitComponent":
				_loadingService.HideLoading();
				break;
			case "RegisterCardProcess":
				_loadingService.ShowLoading();
				break;
			case "RegisterCardSuccess":
				_loadingService.HideLoading();
				await DisplayMessageAsync(TextResourceProvider.GetCopy("MGTRSS"));
				await Task.Delay(3000);
				await SessionManager.Instance.LogOutSessionAsync();
				break;
			case "ErrorInvalidProduct":
				_loadingService.HideLoading();
				await RedirectToOnboardingAsync(registerCardResponse);
				await SessionManager.Instance.LogOutSessionAsync();
				break;
			case "CloseRegisterCard":
				_loadingService.HideLoading();
				await BaseViewModel.OnBackPagePressedCommandAsync();
				break;
			case "RegisterCardError":
			case "ErrorCardTypeB2B":
			case "ErrorCardTypeB2C":
			case "ErrorCardTypeInvalid":
			case "ErrorHasVirtualVault":
			case "ErrorInvalidDataInfo":
				await HandleCardRegistrationErrorAsync();
				break;
			case "ErrorComponentApi":
			case "ErrorService":
			case "ErrorComponent":
			case "ErrorTokenizer":
				await HandleServiceNotAvailableAsync();
				break;
			case "InvalidToken":
			case "BlockIpAddress":
				await HandleCriticalErrorAsync();
				break;
			default:
				_loadingService.HideLoading();
				await DisplayMessageAsync(TextResourceProvider.GetCopy("SVTNA"), exitComponent: true);
				break;
			}
		}
		catch (Exception ex)
		{
			_loadingService.HideLoading();
			await DisplayMessageAsync(TextResourceProvider.GetCopy("MGTOC") + ex.Message, exitComponent: true);
		}
	}

	private async Task HandleCardRegistrationErrorAsync()
	{
		_loadingService.HideLoading();
		await DisplayMessageAsync(TextResourceProvider.GetCopy("MGTERC"));
	}

	private async Task HandleServiceNotAvailableAsync()
	{
		_loadingService.HideLoading();
		await DisplayMessageAsync(TextResourceProvider.GetCopy("SVTNA"));
	}

	private async Task HandleCriticalErrorAsync()
	{
		_loadingService.HideLoading();
		await DisplayMessageAsync(TextResourceProvider.GetCopy("SVTNA"));
		await SessionManager.Instance.LogOutSessionAsync();
	}

	private async Task DisplayMessageAsync(string message = null, bool exitComponent = false)
	{
		string message2 = (string.IsNullOrEmpty(message) ? TextResourceProvider.GetCopy("MGTESTL") : message);
		await _alertService.ShowToastAsync(message2, ToastDuration.Long);
		if (exitComponent)
		{
			await BaseViewModel.OnBackPagePressedCommandAsync();
		}
	}

	private async Task RedirectToOnboardingAsync(RegisterCardResponse data)
	{
		if (string.IsNullOrEmpty(data.DataCard.Product))
		{
			await _alertService.ShowAlertAsync(TextResourceProvider.GetCopy("MGTS"), TextResourceProvider.GetCopy("MGTERCS"), TextResourceProvider.GetCopy("BNTA"));
			return;
		}
		_ = string.Empty;
		string copy = TextResourceProvider.GetCopy("MGTCA");
		string copy2 = TextResourceProvider.GetCopy("MGTERCL");
		string copy3 = TextResourceProvider.GetCopy("MGTGS");
		string urlSetting;
		switch (data.DataCard.Product)
		{
		case "K285":
			urlSetting = _localDB.GetSettingApp(GetAppSettings.OnbByProdK285.ToString());
			break;
		case "K191":
			urlSetting = _localDB.GetSettingApp(GetAppSettings.OnbByProdK191.ToString());
			break;
		case "K277":
			urlSetting = _localDB.GetSettingApp(GetAppSettings.OnbByProdK277.ToString());
			break;
		case "USA":
			urlSetting = _localDB.GetSettingApp(GetAppSettings.OnbByProdUSA.ToString());
			break;
		case "0":
			urlSetting = _localDB.GetSettingApp(GetAppSettings.LandingBxlPay.ToString());
			copy = TextResourceProvider.GetCopy("MGTAT");
			copy2 = TextResourceProvider.GetCopy("MGTECFB");
			copy3 = TextResourceProvider.GetCopy("MGTGS");
			break;
		default:
			urlSetting = _localDB.GetSettingApp(GetAppSettings.OnbByProdBxlPay.ToString());
			break;
		}
		if (string.IsNullOrEmpty(urlSetting))
		{
			return;
		}
		if (data.DataCard.Product.Equals("0"))
		{
			if (await _alertService.ShowConfirmAsync(copy, copy2, copy3, "Cancelar", null))
			{
				await _browserService.OpenUrlInExternalBrowserAsync(urlSetting);
			}
		}
		else
		{
			await _alertService.ShowAlertAsync(copy, copy2, copy3, null);
			await _browserService.OpenUrlInExternalBrowserAsync(urlSetting);
		}
	}
}
