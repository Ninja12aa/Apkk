using System;
using System.Threading.Tasks;
using Colibri.App.Data;
using Colibri.App.Helpers;
using Colibri.App.Models.Card;
using Colibri.App.Models.Home;
using Colibri.App.Models.Security;
using Colibri.App.Services;
using Colibri.Models.Enums;
using CommunityToolkit.Maui.Core;
using Microsoft.Extensions.Configuration;
using Microsoft.Maui.Controls;
using Microsoft.Maui.Devices;
using Microsoft.Maui.Storage;
using Newtonsoft.Json;

namespace Colibri.App.ViewModels.Home.Home;

public class ShowPinOfflineViewModel : BaseViewModel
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

	public ShowPinOfflineViewModel(LocalDbService localDb, SsoTokenClient ssoTokenClient, IConfiguration configuration)
	{
		_localDB = localDb;
		_configuration = configuration;
		_ssoTokenClient = ssoTokenClient;
	}

	public async Task LoadInitialDataAsync(Account account)
	{
		string text = await SecureStorage.Default.GetAsync("EmailKey");
		string urlSetting = _localDB.GetSettingApp(GetAppSettings.SecureComponents.ToString());
		string text2 = _configuration["SSOConfig:TokenClient:CustomParamsByAppForToken:CustomApp"];
		if (!string.IsNullOrEmpty(urlSetting) && !string.IsNullOrEmpty(text) && !string.IsNullOrEmpty(text2))
		{
			GetTokenRequest getTokenRequest = new GetTokenRequest();
			getTokenRequest.Parameters.Add("custom.tokenized_card", account.Token);
			getTokenRequest.Parameters.Add("custom.email", text);
			getTokenRequest.Parameters.Add("custom.app", text2);
			getTokenRequest.Parameters.Add("custom.culture", "es");
			getTokenRequest.Parameters.Add("custom.platform", DeviceInfo.Platform.ToString());
			ResponseBaseSso responseBaseSso = await _ssoTokenClient.GetSSOTokenAsync(getTokenRequest);
			if (responseBaseSso.Success && !string.IsNullOrEmpty(responseBaseSso.BearerToken))
			{
				ComponentUrl = urlSetting + "PinComponent/Index?token=" + responseBaseSso.BearerToken;
				Source = new UrlWebViewSource
				{
					Url = ComponentUrl
				};
			}
		}
	}

	public async Task HandleEventResponseFromScAsync(string data)
	{
		try
		{
			if (string.IsNullOrEmpty(data))
			{
				await DisplayMessageAsync(TextResourceProvider.GetCopy("MGTESTL2"), exitComponent: true);
				return;
			}
			RegisterCardResponse registerCardResponse = JsonConvert.DeserializeObject<RegisterCardResponse>(data);
			switch (registerCardResponse.Message)
			{
			case "InitComponent":
				_loadingService.HideLoading();
				break;
			case "ShowPinSuccess":
				_loadingService.HideLoading();
				break;
			case "ShowPinError":
				_loadingService.HideLoading();
				await DisplayMessageAsync(TextResourceProvider.GetCopy("MGTSCE"), exitComponent: true);
				break;
			case "FinishComponent":
				_loadingService.HideLoading();
				await BaseViewModel.OnBackPagePressedCommandAsync();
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

	private async Task DisplayMessageAsync(string message = null, bool exitComponent = false)
	{
		string message2 = (string.IsNullOrEmpty(message) ? TextResourceProvider.GetCopy("MGTESTL") : message);
		await _alertService.ShowToastAsync(message2, ToastDuration.Long);
		if (exitComponent)
		{
			await BaseViewModel.OnBackPagePressedCommandAsync();
		}
	}
}
