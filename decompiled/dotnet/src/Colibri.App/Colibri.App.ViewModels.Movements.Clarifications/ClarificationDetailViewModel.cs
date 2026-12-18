using System;
using System.CodeDom.Compiler;
using System.Collections.Generic;
using System.Collections.ObjectModel;
using System.Diagnostics.CodeAnalysis;
using System.Globalization;
using System.Threading.Tasks;
using System.Windows.Input;
using Broxel.Core.Responses;
using Colibri.App.Features.Movements.Clarifications;
using Colibri.App.Helpers;
using Colibri.App.Models.Clarifications;
using Colibri.App.Models.Controls;
using Colibri.App.Models.DataBase;
using Colibri.App.Models.Enums;
using Colibri.App.Models.Home;
using Colibri.App.Services.Contracts;
using Colibri.ClientRest;
using Colibri.Models.Enums;
using Colibri.Models.Models.Movements;
using Colibri.Models.Requests;
using CommunityToolkit.Mvvm.ComponentModel;
using CommunityToolkit.Mvvm.ComponentModel.__Internals;
using CommunityToolkit.Mvvm.Input;
using Microsoft.Extensions.Configuration;
using Microsoft.Maui.Controls;
using Microsoft.Maui.Storage;

namespace Colibri.App.ViewModels.Movements.Clarifications;

public class ClarificationDetailViewModel : BaseViewModel
{
	private Colibri.App.Models.Clarifications.Clarification _clarificationData;

	[ObservableProperty]
	private decimal amount;

	private ActionItem _duplicateChargeItem;

	private ObservableCollection<DuplicateMovement> _duplicateCharges;

	public Colibri.App.Models.Clarifications.Clarification ClarificationData
	{
		get
		{
			return _clarificationData;
		}
		set
		{
			_clarificationData = value;
			OnPropertyChanged("ClarificationData");
		}
	}

	public ActionItem DuplicateChargeItem
	{
		get
		{
			return _duplicateChargeItem;
		}
		set
		{
			_duplicateChargeItem = value;
			OnPropertyChanged("DuplicateChargeItem");
		}
	}

	public ObservableCollection<DuplicateMovement> DuplicateCharges
	{
		get
		{
			return _duplicateCharges;
		}
		set
		{
			_duplicateCharges = value;
			OnPropertyChanged("DuplicateCharges");
		}
	}

	public IAsyncRelayCommand ContinueCommand => new AsyncRelayCommand(async () =>
	{
		_ = 1;
		try
		{
			ChangeCanExecuteCommand(canExecute: false, ContinueCommand);
			_loadingService.ShowLoading();
			if (await ValidateClarificationAsync())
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

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public decimal Amount
	{
		get
		{
			return amount;
		}
		set
		{
			if (!EqualityComparer<decimal>.Default.Equals(amount, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.Amount);
				amount = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.Amount);
			}
		}
	}

	public ClarificationDetailViewModel(IClarificationService clarificationService, IConfiguration configuration, ICardLogicService cardLogicService)
	{
		Navigation = NavigationProvider.GetNavigation();
		_clarificationService = clarificationService;
		_configuration = configuration;
		_cardLogicService = cardLogicService;
	}

	public ICommand AttachDuplicateChargeItemCommandAsync()
	{
		return new Command(async (object e) =>
		{
			try
			{
				ChangeCanExecuteCommand(canExecute: false, AttachDuplicateChargeItemCommandAsync());
				_loadingService.ShowLoading();
				DuplicateChargesBottomSheet service = ServiceLocator.GetService<DuplicateChargesBottomSheet>();
				service.LoadInitialDataAsync(this);
				await Navigation.PushAsync(service);
			}
			catch (Exception exception)
			{
				_logService.LogError("AttachDuplicateChargeItemCommandAsync", exception);
			}
			finally
			{
				_loadingService.HideLoading();
				ChangeCanExecuteCommand(canExecute: true, AttachDuplicateChargeItemCommandAsync());
			}
		}, (object e) => CanExecuteCommand);
	}

	public ICommand AttachCommandDuplicateMovementSelected()
	{
		return new Command(async (object e) =>
		{
			try
			{
				ChangeCanExecuteCommand(canExecute: false, AttachCommandDuplicateMovementSelected());
				_loadingService.ShowLoading();
				DuplicateMovement duplicateMovement = (DuplicateMovement)e;
				if (duplicateMovement != null)
				{
					DuplicateChargeItem = new ActionItem
					{
						Text = TextResourceProvider.GetCopy("AITDC"),
						Detail = duplicateMovement.Movement.BalanceFmt + " - " + duplicateMovement.Movement.Description,
						ImageRight = "ChevronDown",
						CustomDataTemplate = 1,
						Command = AttachDuplicateChargeItemCommandAsync(),
						Data = duplicateMovement.Movement
					};
					await BaseViewModel.OnBackPagePressedCommandAsync();
				}
			}
			catch (Exception exception)
			{
				_logService.LogError("AttachCommandDuplicateMovementSelected", exception);
			}
			finally
			{
				_loadingService.HideLoading();
				ChangeCanExecuteCommand(canExecute: true, AttachCommandDuplicateMovementSelected());
			}
		}, (object e) => CanExecuteCommand);
	}

	public void LoadInitialData(Colibri.App.Models.Clarifications.Clarification clarification, Account account)
	{
		ClarificationData = clarification;
		ClarificationData.Account = account;
		CurrentAccount = account;
		if (ClarificationData.ClarificationType == TypeOfClarification.DuplicateCharge)
		{
			BuildDuplicateChargeSelector();
		}
	}

	private async Task<bool> ValidateClarificationAsync()
	{
		if (!(await ValidateMovementInfoAsync()))
		{
			return false;
		}
		switch (ClarificationData.ClarificationType)
		{
		case TypeOfClarification.DuplicateCharge:
			if (!(await ValidateDuplicateChargeInfoAsync()))
			{
				return false;
			}
			break;
		case TypeOfClarification.WrongCharge:
			if (!(await ValidateWrongChargeInfoAsync()))
			{
				return false;
			}
			break;
		case TypeOfClarification.AtmWithdrawalUnsuccessful:
			if (!(await ValidateAtmWithdrawalInfoAsync()))
			{
				return false;
			}
			break;
		case TypeOfClarification.AtmWithdrawalUnrecognized:
			if (!(await ValidateAtmWithdrawalInfoAsync()))
			{
				return false;
			}
			break;
		}
		if (!(await ValidateCurrentAccountInfoAsync()))
		{
			return false;
		}
		return true;
	}

	private async Task<bool> ValidateMovementInfoAsync()
	{
		bool valid = false;
		if (!(ClarificationData.Movement.Balance > 0m) || string.IsNullOrEmpty(ClarificationData?.Movement?.AutorizationNumber) || string.IsNullOrEmpty(ClarificationData?.Movement?.Description) || !DateTime.TryParse(ClarificationData?.Movement?.Date, CultureInfo.CurrentUICulture, out var _))
		{
			await _alertService.ShowAlertAsync(TextResourceProvider.GetCopy("MGTVDM"));
		}
		else
		{
			valid = true;
		}
		return valid;
	}

	private async Task<bool> ValidateDuplicateChargeInfoAsync()
	{
		if (DuplicateChargeItem.Data == null)
		{
			await _alertService.ShowAlertAsync(TextResourceProvider.GetCopy("MGTSCD"));
			return false;
		}
		return true;
	}

	private async Task<bool> ValidateWrongChargeInfoAsync()
	{
		if (Amount <= 0m)
		{
			await _alertService.ShowAlertAsync(TextResourceProvider.GetCopy("MGTIIA"));
			return false;
		}
		return true;
	}

	private async Task<bool> ValidateAtmWithdrawalInfoAsync()
	{
		if (string.IsNullOrEmpty(ClarificationData.CardNumber) || ClarificationData.CardNumber.Length != 19)
		{
			await _alertService.ShowAlertAsync(TextResourceProvider.GetCopy("LBL_VLT_CARD"));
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
		string email = await SecureStorage.Default.GetAsync("EmailKey");
		string phone = await SecureStorage.Default.GetAsync("PhoneNumberKey");
		string text = await SecureStorage.Default.GetAsync("UserNameKey");
		TClarificationType tipificationByClarificationType = _clarificationService.GetTipificationByClarificationType(ClarificationData.ClarificationType);
		int channelInput = int.Parse(_configuration["ClarificationConfig:ChannelInput"]);
		string descriptionByClarificationType = GetDescriptionByClarificationType();
		if (string.IsNullOrEmpty(email) || string.IsNullOrEmpty(phone) || string.IsNullOrEmpty(text) || tipificationByClarificationType == null)
		{
			await _alertService.ShowAlertAsync(TextResourceProvider.GetCopy("MGTIIUC"));
			return;
		}
		SendClarificationRequest request = new SendClarificationRequest
		{
			Description = descriptionByClarificationType,
			AccountNumberCC = CurrentAccount.AccountNumber,
			CardNumberCC = CurrentAccount.Masked,
			CustomerKeyCC = CurrentAccount.CustomerKey,
			ProductCodeCC = CurrentAccount.Product,
			ItIsCalledWithAccount = true,
			ChannelInput = channelInput,
			IdTypeService = ((tipificationByClarificationType.IdType != -1) ? tipificationByClarificationType.IdType : 0),
			SubCategory = tipificationByClarificationType.IdSubCategory,
			Category = tipificationByClarificationType.IdCategory,
			Mail = email,
			Commerce = ClarificationData.Movement.Description,
			Amount = ClarificationData.Movement.Balance,
			Date = DateTime.Parse(ClarificationData.Movement.Date, CultureInfo.CurrentUICulture),
			Reference = TextResourceProvider.GetCopy("MGTNR"),
			Telephone = phone,
			Lada = TextResourceProvider.GetCopy("MGTMX"),
			AnalystName = email,
			Name = text,
			IdCallsProvider = 0,
			Clarification = new Colibri.Models.Models.Movements.Clarification
			{
				AccountNumber = CurrentAccount.AccountNumber,
				Authorization = $"{ClarificationData.Movement.AutorizationNumber}/{ClarificationData.Movement.ProcessorTransaccionID}",
				Amount = ClarificationData.Movement.Balance,
				MovementDate = ClarificationData.Movement.DateTime,
				Comerce = ClarificationData.Movement.Description,
				Comments = descriptionByClarificationType,
				OpsTypeId = (int)ClarificationData.ClarificationType
			}
		};
		SendClarificationResponse sendClarificationResponse = await _clarificationService.SendClarificationAsync(request, ClarificationData.ClarificationType);
		if (sendClarificationResponse.Success)
		{
			int num = sendClarificationResponse.Data.IndexOf("folio ") + 6;
			int num2 = sendClarificationResponse.Data.IndexOf(',');
			ClarificationData.Folio = sendClarificationResponse.Data.Substring(num, num2 - num);
			ClarificationData.ProcessStatus = ProcessStatus.Success;
		}
		else if (!string.IsNullOrEmpty(sendClarificationResponse.Error.TagError) && sendClarificationResponse.Error.TagError.Equals("Timeout"))
		{
			ClarificationData.ProcessStatus = ProcessStatus.Warning;
		}
		else
		{
			ClarificationData.ProcessStatus = ProcessStatus.Error;
		}
		if (ClarificationData.ClarificationType == TypeOfClarification.UnrecognizedCharge || ClarificationData.ClarificationType == TypeOfClarification.AtmWithdrawalUnrecognized || ClarificationData.ClarificationType == TypeOfClarification.AtmWithdrawalUnsuccessful)
		{
			CardStatusOffAsync();
		}
		ClarificationResult page = ServiceLocator.GetService<ClarificationResult>();
		await page.LoadInitialDataAsync(ClarificationData, sendClarificationResponse.Success);
		await Navigation.PushAsync(page);
	}

	private string GetDescriptionByClarificationType()
	{
		string text = $"{TextResourceProvider.GetCopy("MGTNAT")} {ClarificationData.Movement.AutorizationNumber}/{ClarificationData.Movement.ProcessorTransaccionID} {TextResourceProvider.GetCopy("MGTR")} {ClarificationData.Reason}";
		switch (ClarificationData.ClarificationType)
		{
		case TypeOfClarification.WrongCharge:
			text = $"Info App: {TextResourceProvider.GetCopy("TCTCECA")} ${Amount.ToString("C", CultureProvider.GetCultureInfoMX())} {text}";
			break;
		case TypeOfClarification.DuplicateCharge:
			text = "Info App: " + TextResourceProvider.GetCopy("TCTCD") + " " + text;
			break;
		case TypeOfClarification.UnrecognizedCharge:
			text = "Info App: " + TextResourceProvider.GetCopy("TCTUC") + " " + text;
			break;
		case TypeOfClarification.PurchaseRejected:
			text = "Info App: " + TextResourceProvider.GetCopy("TCTDP") + " " + text;
			break;
		case TypeOfClarification.AtmWithdrawalUnsuccessful:
			text = $"Info App: {TextResourceProvider.GetCopy("LBL_ATM_WUNS")} {text} {TextResourceProvider.GetCopy("LBL_CARD")}: {ClarificationData.CardNumber}";
			break;
		case TypeOfClarification.AtmWithdrawalUnrecognized:
			text = $"Info App: {TextResourceProvider.GetCopy("LBL_ATM_WUNR")} {text} {TextResourceProvider.GetCopy("LBL_CARD")}: {ClarificationData.CardNumber}";
			break;
		}
		return text;
	}

	private void BuildDuplicateChargeSelector()
	{
		DuplicateChargeItem = new ActionItem
		{
			Text = TextResourceProvider.GetCopy("AITDC"),
			Detail = TextResourceProvider.GetCopy("AISDC"),
			ImageRight = "ChevronDown",
			CustomDataTemplate = 1,
			Command = AttachDuplicateChargeItemCommandAsync(),
			Data = null
		};
		List<DuplicateMovement> list = new List<DuplicateMovement>();
		foreach (Movement duplicateMovement in ClarificationData.DuplicateMovements)
		{
			list.Add(new DuplicateMovement
			{
				Movement = duplicateMovement,
				DuplicateMovementCommand = AttachCommandDuplicateMovementSelected()
			});
		}
		DuplicateCharges = new ObservableCollection<DuplicateMovement>(list);
	}

	private async Task CardStatusOffAsync()
	{
		ChangeCardStatusRequestCore request = new ChangeCardStatusRequestCore
		{
			CardToken = CurrentAccount.Token
		};
		await _cardLogicService.DisableCardStatusAsync(request);
	}
}
