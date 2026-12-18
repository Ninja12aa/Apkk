using System;
using System.Collections.Generic;
using System.Threading.Tasks;
using Broxel.Core.Responses;
using Colibri.App.Data;
using Colibri.App.Features.Movements.Clarifications;
using Colibri.App.Helpers;
using Colibri.App.Models.Clarifications;
using Colibri.App.Models.ColibriClient;
using Colibri.App.Models.Controls;
using Colibri.App.Models.DataBase;
using Colibri.App.Models.Enums;
using Colibri.App.Models.Home;
using Colibri.App.Services.Contracts;
using Colibri.ClientRest;
using Colibri.Models.Enums;
using Colibri.Models.Models.Movements;
using Colibri.Models.Requests;
using Colibri.Models.Responses;
using CommunityToolkit.Mvvm.Input;
using Microsoft.Extensions.Configuration;
using Microsoft.Maui.Storage;

namespace Colibri.App.ViewModels.Movements;

public class ReplacementDueToTheftOrLossViewModel : BaseViewModel
{
	private List<PickerItem> _pickerOptions;

	private PickerItem _selectedOption;

	private bool _acceptTermsAndConditions;

	private string _replacementCost;

	public List<PickerItem> PickerOptions
	{
		get
		{
			return _pickerOptions;
		}
		set
		{
			_pickerOptions = value;
			OnPropertyChanged("PickerOptions");
		}
	}

	public PickerItem SelectedOption
	{
		get
		{
			return _selectedOption;
		}
		set
		{
			_selectedOption = value;
			OnPropertyChanged("SelectedOption");
			OnPropertyChanged("PickerDisplayText");
		}
	}

	public string PickerDisplayText
	{
		get
		{
			string text;
			if (_selectedOption == null)
			{
				text = TextResourceProvider.GetCopy("LBTSOC");
				if (text == null)
				{
					return "Selecciona la opción correcta";
				}
			}
			else
			{
				text = _selectedOption.Text;
			}
			return text;
		}
	}

	public bool AcceptTyc
	{
		get
		{
			return _acceptTermsAndConditions;
		}
		set
		{
			_acceptTermsAndConditions = value;
			OnPropertyChanged("AcceptTyc");
		}
	}

	public string ReplacementCost
	{
		get
		{
			return _replacementCost;
		}
		set
		{
			_replacementCost = value;
			OnPropertyChanged("ReplacementCost");
		}
	}

	public IAsyncRelayCommand TyCCommand => new AsyncRelayCommand(async () =>
	{
		ChangeCanExecuteCommand(canExecute: false, TyCCommand);
		string settingApp = _localDB.GetSettingApp(GetAppSettings.TyC.ToString());
		if (!string.IsNullOrEmpty(settingApp))
		{
			await _browserService.OpenUrlInExternalBrowserAsync(settingApp);
		}
		ChangeCanExecuteCommand(canExecute: true, TyCCommand);
	}, () => CanExecuteCommand);

	public IAsyncRelayCommand ContinueCommand => new AsyncRelayCommand(async () =>
	{
		_ = 1;
		try
		{
			ChangeCanExecuteCommand(canExecute: false, ContinueCommand);
			_loadingService.ShowLoading();
			if (await ValidateInfoAsync())
			{
				await SendClarificationAsync();
			}
		}
		catch (Exception exception)
		{
			_logService.LogError("ContinueCommand", exception);
		}
		finally
		{
			_loadingService.HideLoading();
			ChangeCanExecuteCommand(canExecute: true, ContinueCommand);
		}
	}, () => CanExecuteCommand);

	public IAsyncRelayCommand CancelCommand => new AsyncRelayCommand(async () =>
	{
		ChangeCanExecuteCommand(canExecute: false, CancelCommand);
		await BaseViewModel.OnBackPagePressedCommandAsync();
		ChangeCanExecuteCommand(canExecute: true, CancelCommand);
	}, () => CanExecuteCommand);

	public ReplacementDueToTheftOrLossViewModel(IClarificationService clarificationService, IConfiguration configuration, ICardLogicService cardLogicService, LocalDbService localDb, ISettingsService settings)
	{
		Navigation = NavigationProvider.GetNavigation();
		_clarificationService = clarificationService;
		_configuration = configuration;
		_cardLogicService = cardLogicService;
		_localDB = localDb;
		_settings = settings;
	}

	public async Task LoadInitialDataAsync(Account account)
	{
		CurrentAccount = account;
		PickerOptions = new List<PickerItem>(2)
		{
			new PickerItem
			{
				Text = TextResourceProvider.GetCopy("PITRT"),
				Data = TextResourceProvider.GetCopy("PITRT")
			},
			new PickerItem
			{
				Text = TextResourceProvider.GetCopy("PITRL"),
				Data = TextResourceProvider.GetCopy("PITRL")
			}
		};
		await GetCostSettingAsync();
	}

	private async Task<bool> ValidateInfoAsync()
	{
		if (SelectedOption == null && !PickerOptions.Exists((PickerItem o) => o.Text == (string)SelectedOption?.Data))
		{
			await _alertService.ShowAlertAsync(TextResourceProvider.GetCopy("MGTSOR"));
			return false;
		}
		if (!AcceptTyc)
		{
			await _alertService.ShowAlertAsync(TextResourceProvider.GetCopy("LBTATC"));
			return false;
		}
		if (!(await ValidateCurrentAccountInfoAsync()))
		{
			return false;
		}
		return true;
	}

	private async Task<bool> ValidateCurrentAccountInfoAsync()
	{
		if (string.IsNullOrEmpty(CurrentAccount.AccountNumber) || string.IsNullOrEmpty(CurrentAccount.Masked) || string.IsNullOrEmpty(CurrentAccount.Product) || string.IsNullOrEmpty(CurrentAccount.CustomerKey))
		{
			await _alertService.ShowAlertAsync(TextResourceProvider.GetCopy("MGTMIC"));
			return false;
		}
		return true;
	}

	private async Task SendClarificationAsync()
	{
		Colibri.App.Models.Clarifications.Clarification clarification = new Colibri.App.Models.Clarifications.Clarification();
		string email = await SecureStorage.Default.GetAsync("EmailKey");
		string phone = await SecureStorage.Default.GetAsync("PhoneNumberKey");
		string text = await SecureStorage.Default.GetAsync("UserNameKey");
		TClarificationType tipificationByClarificationType = _clarificationService.GetTipificationByClarificationType(TypeOfClarification.ReplacementDueToTheftOrLoss);
		int channelInput = int.Parse(_configuration["ClarificationConfig:ChannelInput"]);
		string text2 = "Info App: Solicitud - " + (string)SelectedOption?.Data;
		if (string.IsNullOrEmpty(email) || string.IsNullOrEmpty(phone) || string.IsNullOrEmpty(text) || tipificationByClarificationType == null)
		{
			await _alertService.ShowAlertAsync(TextResourceProvider.GetCopy("LBTICLA"));
			return;
		}
		SendClarificationRequest request = new SendClarificationRequest
		{
			Description = text2,
			AccountNumberCC = CurrentAccount.AccountNumber,
			CardNumberCC = CurrentAccount.Masked,
			CustomerKeyCC = CurrentAccount.CustomerKey,
			ProductCodeCC = CurrentAccount.Product,
			ItIsCalledWithAccount = true,
			ChannelInput = channelInput,
			IdTypeService = tipificationByClarificationType.IdType,
			SubCategory = tipificationByClarificationType.IdSubCategory,
			Category = tipificationByClarificationType.IdCategory,
			Mail = email,
			Telephone = phone,
			Lada = "MX",
			AnalystName = email,
			Name = text,
			IdCallsProvider = 0,
			Clarification = new Colibri.Models.Models.Movements.Clarification
			{
				AccountNumber = CurrentAccount.AccountNumber,
				Comments = text2,
				OpsTypeId = 1431
			}
		};
		SendClarificationResponse sendClarificationResponse = await _clarificationService.SendClarificationAsync(request, TypeOfClarification.ReplacementDueToTheftOrLoss);
		if (sendClarificationResponse.Success)
		{
			int num = sendClarificationResponse.Data.IndexOf("folio ") + 6;
			int num2 = sendClarificationResponse.Data.IndexOf(',');
			clarification.Folio = sendClarificationResponse.Data.Substring(num, num2 - num);
			clarification.ClarificationType = TypeOfClarification.ReplacementDueToTheftOrLoss;
			clarification.Account = CurrentAccount;
			clarification.ProcessStatus = ProcessStatus.Success;
		}
		else if (!string.IsNullOrEmpty(sendClarificationResponse.Error.TagError) && sendClarificationResponse.Error.TagError.Equals("Timeout"))
		{
			clarification.ProcessStatus = ProcessStatus.Warning;
		}
		else
		{
			clarification.ProcessStatus = ProcessStatus.Error;
		}
		clarification.ClarificationType = TypeOfClarification.ReplacementDueToTheftOrLoss;
		clarification.Account = CurrentAccount;
		CardStatusOffAsync();
		ClarificationResult page = ServiceLocator.GetService<ClarificationResult>();
		await page.LoadInitialDataAsync(clarification, sendClarificationResponse.Success);
		await Navigation.PushAsync(page);
	}

	private async Task CardStatusOffAsync()
	{
		ChangeCardStatusRequestCore request = new ChangeCardStatusRequestCore
		{
			CardToken = CurrentAccount.Token
		};
		await _cardLogicService.DisableCardStatusAsync(request);
	}

	private async Task GetCostSettingAsync()
	{
		DataColibri<GetSettingProductCustomerByKeyResponse> dataColibri = await _settings.GetSettingProductCustomerByKeyAsync(new GetSettingProductCustomerByKeyRequest
		{
			ProductCode = CurrentAccount.Product,
			CustomerKey = CurrentAccount.CustomerKey,
			AffinityCode = CurrentAccount.AffinityCode,
			SettingKey = GetAppSettings.ReplacementCost.ToString()
		});
		if (dataColibri.Success && !string.IsNullOrEmpty(dataColibri.Data.SettingValue))
		{
			ReplacementCost = dataColibri.Data.SettingValue;
		}
		if (string.IsNullOrEmpty(ReplacementCost))
		{
			ReplacementCost = _configuration["ClarificationConfig:ReplacementCost"];
		}
	}
}
