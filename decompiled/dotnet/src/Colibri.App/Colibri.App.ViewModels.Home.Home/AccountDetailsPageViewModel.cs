using System;
using System.CodeDom.Compiler;
using System.Collections.Generic;
using System.Diagnostics.CodeAnalysis;
using System.Linq;
using System.Threading.Tasks;
using Colibri.App.AppServices.Managers;
using Colibri.App.Data;
using Colibri.App.Helpers;
using Colibri.App.Models.Card;
using Colibri.App.Models.ColibriClient;
using Colibri.App.Models.Controls;
using Colibri.App.Models.DataBase;
using Colibri.App.Models.Enums;
using Colibri.App.Models.Home;
using Colibri.App.Models.Security;
using Colibri.App.Services;
using Colibri.App.Services.Contracts;
using Colibri.ClientRest;
using Colibri.Models.Enums;
using Colibri.Models.Requests;
using Colibri.Models.Responses;
using CommunityToolkit.Maui.Core;
using CommunityToolkit.Mvvm.ComponentModel;
using CommunityToolkit.Mvvm.ComponentModel.__Internals;
using CommunityToolkit.Mvvm.Input;
using CommunityToolkit.Mvvm.Messaging;
using Microsoft.Extensions.Configuration;
using Microsoft.Maui.ApplicationModel;
using Microsoft.Maui.Devices;
using Microsoft.Maui.Storage;
using Newtonsoft.Json;

namespace Colibri.App.ViewModels.Home.Home;

public class AccountDetailsPageViewModel : BaseViewModel
{
	private readonly SsoTokenClient _ssoTokenClient;

	private readonly ISettingsService _settingsService;

	[ObservableProperty]
	private IEnumerable<ActionItem> itemSource;

	private string _componentUrl;

	private bool _cardOpStatusIsToggled;

	[ObservableProperty]
	private StatusLoadedObject isAvailableCvv;

	[ObservableProperty]
	private bool wildCardIsVisible;

	[ObservableProperty]
	private string wildCardTitle;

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

	public bool CardOpStatusIsToggled
	{
		get
		{
			return _cardOpStatusIsToggled;
		}
		set
		{
			_cardOpStatusIsToggled = value;
			OnPropertyChanged("CardOpStatusIsToggled");
			MainThread.BeginInvokeOnMainThread(async () =>
			{
				await OnCardOpStatusChangedAsync(CardOpStatusIsToggled);
			});
		}
	}

	public IAsyncRelayCommand ChangeNipCommand => new AsyncRelayCommand(async () =>
	{
		try
		{
			ChangeCanExecuteCommand(canExecute: false, ChangeNipCommand);
			await _actionsService.GoToChangeNIPAsync(CurrentAccount);
		}
		catch (Exception exception)
		{
			_logService.LogError("ChangeNipCommand", exception);
		}
		finally
		{
			ChangeCanExecuteCommand(canExecute: true, ChangeNipCommand);
		}
	}, () => CanExecuteCommand);

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public IEnumerable<ActionItem> ItemSource
	{
		get
		{
			return itemSource;
		}
		[MemberNotNull("itemSource")]
		set
		{
			if (!EqualityComparer<IEnumerable<ActionItem>>.Default.Equals(itemSource, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.ItemSource);
				itemSource = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.ItemSource);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public StatusLoadedObject IsAvailableCvv
	{
		get
		{
			return isAvailableCvv;
		}
		set
		{
			if (!EqualityComparer<StatusLoadedObject>.Default.Equals(isAvailableCvv, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.IsAvailableCvv);
				isAvailableCvv = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.IsAvailableCvv);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public bool WildCardIsVisible
	{
		get
		{
			return wildCardIsVisible;
		}
		set
		{
			if (!EqualityComparer<bool>.Default.Equals(wildCardIsVisible, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.WildCardIsVisible);
				wildCardIsVisible = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.WildCardIsVisible);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public string WildCardTitle
	{
		get
		{
			return wildCardTitle;
		}
		[MemberNotNull("wildCardTitle")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(wildCardTitle, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.WildCardTitle);
				wildCardTitle = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.WildCardTitle);
			}
		}
	}

	public AccountDetailsPageViewModel(LocalDbService localDB, SsoTokenClient ssoTokenClient, ICardLogicService cardLogicService, IConfiguration configuration, ISettingsService settingsService)
	{
		Navigation = NavigationProvider.GetNavigation();
		_localDB = localDB;
		_cardLogicService = cardLogicService;
		_configuration = configuration;
		_ssoTokenClient = ssoTokenClient;
		_settingsService = settingsService;
		RegisterRecipients();
	}

	public async Task LoadInitialData(Account account)
	{
		CurrentAccount = account;
		CardOpStatusIsToggled = CurrentAccount.CardOpStatus.CardStatus == true;
		CurrentAccount.CardOpStatus.CardOpStatusUpdated(CurrentAccount.CardOpStatus.CardStatus);
		ItemSource = GetAccountOptionsListForDetail();
		await LoadComponentDetailCardAsync();
		await GetCardOpStatusAsync();
		await GetWildCardDDetailAsync();
	}

	public async Task HandleEventResponseFromSCAsync(string data)
	{
		if (string.IsNullOrEmpty(data))
		{
			await DisplayMessageAsync(TextResourceProvider.GetCopy("MGTESTL2"), exitComponent: true);
			return;
		}
		try
		{
			if (JsonValidator.IsValidJson<Colibri.App.Models.Card.RegisterCardResponse>(data))
			{
				Colibri.App.Models.Card.RegisterCardResponse registerCardResponse = JsonConvert.DeserializeObject<Colibri.App.Models.Card.RegisterCardResponse>(data);
				data = registerCardResponse.Message;
			}
			_logService.LogInformation("HandleEventResponseFromSCAsync", "EVENT: " + data);
			switch (data)
			{
			case "InitComponent":
				_loadingService.HideLoading();
				break;
			case "ShowDataClicked":
				_loadingService.ShowLoading();
				break;
			case "SendOtpToUser":
				_loadingService.ShowLoading();
				break;
			case "OtpValidationCancel":
				_loadingService.HideLoading();
				break;
			case "OtpValidation":
				_loadingService.HideLoading();
				break;
			case "OtpValidationError":
				_loadingService.HideLoading();
				await DisplayMessageAsync(TextResourceProvider.GetCopy("MGTEII"));
				break;
			case "CardDataShowed":
				_loadingService.HideLoading();
				break;
			case "CardDataHidden":
				_loadingService.HideLoading();
				break;
			case "DynamicCvvError":
				_loadingService.HideLoading();
				await DisplayMessageAsync(TextResourceProvider.GetCopy("MGTETA"));
				break;
			case "DynamicCvvClicked":
				_loadingService.ShowLoading();
				break;
			case "DynamicCvvSuccess":
				_loadingService.HideLoading();
				break;
			case "FinishComponent":
				_loadingService.HideLoading();
				await Task.Run(() => LoadComponentDetailCardAsync());
				break;
			case "BlockIpAddress":
				_loadingService.HideLoading();
				await DisplayMessageAsync(TextResourceProvider.GetCopy("SVTNA"));
				await SessionManager.Instance.LogOutSessionAsync();
				break;
			case "CvcDisabledInactiveCard":
				_loadingService.HideLoading();
				await DisplayMessageAsync(TextResourceProvider.GetCopy("MGSDC"));
				break;
			default:
				_loadingService.HideLoading();
				await DisplayMessageAsync(TextResourceProvider.GetCopy("MGTTL"));
				break;
			}
		}
		catch (Exception ex)
		{
			_loadingService.HideLoading();
			await DisplayMessageAsync(TextResourceProvider.GetCopy("MGTOC") + ex.Message, exitComponent: true);
		}
	}

	public async Task OnCardOpStatusChangedAsync(bool value)
	{
		await ChangeCardOpStatusAsync(value);
	}

	private void RegisterRecipients()
	{
		WeakReferenceMessenger.Default.Register(this, (object r, CardOpStatus o) =>
		{
			OnMessageReceivedGetCardOpStatus(o);
		});
	}

	private List<ActionItem> GetAccountOptionsListForDetail()
	{
		List<ActionItem> list = new List<ActionItem>();
		GetControlsOption(list, CurrentAccount.Controls, CurrentAccount.Controls);
		GetChangeNipOption(list, CurrentAccount.CanChangeNip, CurrentAccount.CanChangeNip);
		GetShowPinOfflineOption(list, CurrentAccount.CanShowPinOffline, CurrentAccount.CanShowPinOffline);
		GetReplacementDueToTheftOrLoss(list, CurrentAccount.CanCardReplacement, CurrentAccount.CanCardReplacement);
		GetAffiliatedBusinessesOption(list, CurrentAccount.AffiliatedBusinesses, CurrentAccount.AffiliatedBusinesses);
		GetFaqsOption(list, CurrentAccount.Faqs, CurrentAccount.Faqs);
		GetAccountStatementOption(list, CurrentAccount.AccountStatement, CurrentAccount.AccountStatement);
		return list;
	}

	private void OnMessageReceivedGetCardOpStatus(CardOpStatus _cardOpStatus)
	{
		CurrentAccount.CardOpStatus.CardStatus = _cardOpStatus.CardStatus;
		CurrentAccount.CardOpStatus.CardStatusDescriptionAction = _cardOpStatus.CardStatusDescriptionAction;
		CurrentAccount.CardOpStatus.IsLoaded = _cardOpStatus.IsLoaded;
		CurrentAccount.CardOpStatus.StatusLoadedObject = _cardOpStatus.StatusLoadedObject;
		CurrentAccount.CardOpStatus.IsNotAvailable = _cardOpStatus.IsNotAvailable;
		CardOpStatusIsToggled = _cardOpStatus.CardStatus == true;
	}

	private async Task GetCardOpStatusAsync()
	{
		if (!CurrentAccount.CardOpStatus.CardStatusVisibility)
		{
			return;
		}
		try
		{
			await _cardLogicService.GetCardOpStatusAsync(new Colibri.ClientRest.GetCardRequest
			{
				TokenCard = CurrentAccount.Token
			});
		}
		catch (Exception exception)
		{
			_logService.LogError("GetCardOpStatusAsync", exception);
		}
	}

	private async Task ChangeCardOpStatusAsync(bool value)
	{
		if (IsBusy || !CurrentAccount.CardOpStatus.CardStatus.HasValue || (!CurrentAccount.CardOpStatus.CardStatus.HasValue && !CardOpStatusIsToggled) || value == CurrentAccount.CardOpStatus.CardStatus)
		{
			return;
		}
		_logService.LogInformation("ChangeCardOpStatusAsync", "Actualizando estatus de tarjeta...");
		try
		{
			IsBusy = true;
			_loadingService.ShowLoading();
			await HandleCardStatusResponseAsync(await UpdateCardStatusAsync(value), value);
		}
		catch (Exception exception)
		{
			_loadingService.HideLoading();
			_logService.LogError("ChangeCardOpStatusAsync", exception);
		}
		finally
		{
			CardOpStatusIsToggled = CurrentAccount.CardOpStatus.CardStatus == true;
			IsBusy = false;
		}
	}

	private async Task<BooleanColibriResponse> UpdateCardStatusAsync(bool value)
	{
		ChangeCardStatusRequestCore request = new ChangeCardStatusRequestCore
		{
			CardToken = CurrentAccount.Token
		};
		return (!value) ? (await _cardLogicService.DisableCardStatusAsync(request)) : (await _cardLogicService.EnableCardStatusAsync(request));
	}

	private async Task HandleCardStatusResponseAsync(BooleanColibriResponse response, bool value)
	{
		_ = string.Empty;
		TAccount tAccount = _localDB.GetTable<TAccount>().AsEnumerable().FirstOrDefault((TAccount o) => o.AccountNumber == CurrentAccount.AccountNumber);
		string message;
		if (response.Success)
		{
			if (tAccount != null)
			{
				tAccount.CardOpStatus = value;
				await _localDB.UpdateItemAsync(tAccount);
				CurrentAccount.CardOpStatus.CardOpStatusUpdated(value);
			}
			string text = (value ? TextResourceProvider.GetCopy("LBTSCACT") : TextResourceProvider.GetCopy("LBTSCDIS"));
			message = $"{TextResourceProvider.GetCopy("LBTSCOK1")} {text} {TextResourceProvider.GetCopy("LBTSCOK2")}";
		}
		else
		{
			if (tAccount != null)
			{
				CurrentAccount.CardOpStatus.CardOpStatusUpdated(tAccount.CardOpStatus);
			}
			message = TextResourceProvider.GetCopy("LBTSCNOOK");
		}
		_loadingService.HideLoading();
		await _alertService.ShowAlertAsync(TextResourceProvider.GetCopy("MGTW"), message, TextResourceProvider.GetCopy("BNTA"), null);
	}

	private async Task LoadComponentDetailCardAsync()
	{
		IsAvailableCvv = StatusLoadedObject.Loading;
		try
		{
			if (!CurrentAccount.CardDetailVisibility)
			{
				IsAvailableCvv = StatusLoadedObject.IsLoadedAndNotAvailable;
				return;
			}
			string value = await SecureStorage.Default.GetAsync("EmailKey");
			string urlSetting = _localDB.GetSettingApp(GetAppSettings.SecureComponents.ToString());
			string text = _configuration["SSOConfig:TokenClient:CustomParamsByAppForToken:CustomApp"];
			if (!string.IsNullOrEmpty(urlSetting) && !string.IsNullOrEmpty(CurrentAccount.Token) && !string.IsNullOrEmpty(text))
			{
				GetTokenRequest getTokenRequest = new GetTokenRequest();
				getTokenRequest.Parameters.Add("custom.tokenized_card", CurrentAccount.Token);
				getTokenRequest.Parameters.Add("custom.app", text);
				getTokenRequest.Parameters.Add("custom.culture", "es");
				getTokenRequest.Parameters.Add("custom.platform", DeviceInfo.Platform.ToString());
				getTokenRequest.Parameters.Add("custom.email", value);
				ResponseBaseSso responseBaseSso = await _ssoTokenClient.GetSSOTokenAsync(getTokenRequest);
				if (!responseBaseSso.Success || string.IsNullOrEmpty(responseBaseSso.BearerToken))
				{
					IsAvailableCvv = StatusLoadedObject.IsLoadedAndNotAvailable;
					return;
				}
				ComponentUrl = urlSetting + "CardDataComponent/Index?token=" + responseBaseSso.BearerToken;
				IsAvailableCvv = StatusLoadedObject.IsLoadedAndAvailable;
			}
			else
			{
				IsAvailableCvv = StatusLoadedObject.IsLoadedAndNotAvailable;
			}
		}
		catch (Exception exception)
		{
			IsAvailableCvv = StatusLoadedObject.IsLoadedAndNotAvailable;
			_logService.LogError("LoadComponentDetailCardAsync", exception);
		}
	}

	private async Task DisplayMessageAsync(string message = null, bool exitComponent = false)
	{
		string message2 = (string.IsNullOrEmpty(message) ? TextResourceProvider.GetCopy("MGTESTL2") : message);
		await _alertService.ShowToastAsync(message2, ToastDuration.Long);
		if (exitComponent)
		{
			await BaseViewModel.OnBackPagePressedCommandAsync();
		}
	}

	private async Task GetWildCardDDetailAsync()
	{
		if (string.IsNullOrEmpty(CurrentAccount.WildCard))
		{
			WildCardIsVisible = false;
			return;
		}
		WildCardIsVisible = true;
		WildCardTitle = _configuration["DefaultSettingsByKey:WildCardTitle"];
		DataColibri<GetSettingProductCustomerByKeyResponse> dataColibri = await _settingsService.GetSettingProductCustomerByKeyAsync(new GetSettingProductCustomerByKeyRequest
		{
			ProductCode = CurrentAccount.Product,
			CustomerKey = CurrentAccount.CustomerKey,
			AffinityCode = CurrentAccount.AffinityCode,
			SettingKey = "WildCardTitle"
		});
		if (dataColibri.Success && !string.IsNullOrEmpty(dataColibri.Data.SettingValue))
		{
			WildCardTitle = dataColibri.Data.SettingValue;
		}
		if (string.IsNullOrEmpty(WildCardTitle))
		{
			WildCardTitle = _configuration["DefaultSettingsByKey:WildCardTitle"];
		}
		OnPropertyChanged("WildCardIsVisible");
		OnPropertyChanged("WildCardTitle");
	}
}
