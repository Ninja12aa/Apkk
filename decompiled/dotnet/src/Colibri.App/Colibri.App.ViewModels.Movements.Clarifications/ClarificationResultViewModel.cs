using System;
using System.Threading.Tasks;
using Colibri.App.Helpers;
using Colibri.App.Models.Clarifications;
using Colibri.App.Models.ColibriClient;
using Colibri.App.Models.Enums;
using Colibri.App.Services.Contracts;
using Colibri.Models.Enums;
using Colibri.Models.Requests;
using Colibri.Models.Responses;
using CommunityToolkit.Mvvm.Input;
using Microsoft.Maui.ApplicationModel;
using Microsoft.Maui.ApplicationModel.DataTransfer;
using Microsoft.Maui.Controls;
using Microsoft.Maui.Graphics;

namespace Colibri.App.ViewModels.Movements.Clarifications;

public class ClarificationResultViewModel : BaseViewModel
{
	private string _statusDescription;

	private string _statusIcon;

	private Color _statusColorIcon;

	private bool _success;

	private Clarification _clarificationData;

	private bool _isClarification;

	private string _resolutionDays;

	private string _message;

	public bool OnBackIsAllowed { get; set; }

	public string StatusDescription
	{
		get
		{
			return _statusDescription;
		}
		set
		{
			_statusDescription = value;
			OnPropertyChanged("StatusDescription");
		}
	}

	public string StatusIcon
	{
		get
		{
			return _statusIcon;
		}
		set
		{
			_statusIcon = value;
			OnPropertyChanged("StatusIcon");
		}
	}

	public Color StatusColorIcon
	{
		get
		{
			return _statusColorIcon;
		}
		set
		{
			_statusColorIcon = value;
			OnPropertyChanged("StatusColorIcon");
		}
	}

	public bool Success
	{
		get
		{
			return _success;
		}
		set
		{
			_success = value;
			OnPropertyChanged("Success");
		}
	}

	public Clarification ClarificationData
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

	public bool IsClarification
	{
		get
		{
			return _isClarification;
		}
		set
		{
			_isClarification = value;
			OnPropertyChanged("IsClarification");
		}
	}

	public string ResolutionDays
	{
		get
		{
			return _resolutionDays;
		}
		set
		{
			_resolutionDays = value;
			OnPropertyChanged("ResolutionDays");
		}
	}

	public string Message
	{
		get
		{
			return _message;
		}
		set
		{
			_message = value;
			OnPropertyChanged("Message");
		}
	}

	public IAsyncRelayCommand CopyCommand => new AsyncRelayCommand(async () =>
	{
		try
		{
			ChangeCanExecuteCommand(canExecute: false, CopyCommand);
			MainThread.BeginInvokeOnMainThread(() =>
			{
				Clipboard.Default.SetTextAsync(ClarificationData.Folio);
			});
			await _alertService.ShowToastAsync(TextResourceProvider.GetCopy("LBTCTXT"));
		}
		catch (Exception exception)
		{
			_logService.LogError("CopyCommand", exception);
		}
		finally
		{
			ChangeCanExecuteCommand(canExecute: true, CopyCommand);
		}
	}, () => CanExecuteCommand);

	public IAsyncRelayCommand FinalizeCommand => new AsyncRelayCommand(async () =>
	{
		_ = 1;
		try
		{
			ChangeCanExecuteCommand(canExecute: false, FinalizeCommand);
			if (!OnBackIsAllowed)
			{
				await Navigation.PopToRootAsync();
			}
			else
			{
				await BaseViewModel.OnBackPagePressedCommandAsync();
			}
		}
		catch (Exception exception)
		{
			_logService.LogError("FinalizeCommand", exception);
		}
		finally
		{
			ChangeCanExecuteCommand(canExecute: true, FinalizeCommand);
		}
	}, () => CanExecuteCommand);

	public ClarificationResultViewModel(IClarificationService clarificationService, ISettingsService settings)
	{
		Navigation = NavigationProvider.GetNavigation();
		_clarificationService = clarificationService;
		_settings = settings;
	}

	public async Task LoadInitialData(Clarification clarification, bool success)
	{
		ClarificationData = clarification;
		Success = success;
		ClarificationResultViewModel clarificationResultViewModel = this;
		string statusIcon;
		if (Success)
		{
			statusIcon = "CheckCircle";
		}
		else
		{
			statusIcon = ((clarification.ProcessStatus == ProcessStatus.Warning) ? "ExclamationCircle" : "XMarkCircle");
		}
		clarificationResultViewModel.StatusIcon = statusIcon;
		ClarificationResultViewModel clarificationResultViewModel2 = this;
		Color statusColorIcon;
		if (Success)
		{
			statusColorIcon = (Color)Application.Current.Resources["Success40"];
		}
		else
		{
			statusColorIcon = ((clarification.ProcessStatus == ProcessStatus.Warning) ? ((Color)Application.Current.Resources["Warning40"]) : ((Color)Application.Current.Resources["Danger40"]));
		}
		clarificationResultViewModel2.StatusColorIcon = statusColorIcon;
		if (!Success)
		{
			Message = TextResourceProvider.GetCopy("MGTERU");
			if (clarification.ProcessStatus == ProcessStatus.Warning)
			{
				Message = TextResourceProvider.GetCopy("LBL_CR_TIMEOUT");
			}
		}
		switch (ClarificationData.ClarificationType)
		{
		case TypeOfClarification.ExpenseVerification:
			StatusDescription = (Success ? TextResourceProvider.GetCopy("LBL_TL_EV_OK") : TextResourceProvider.GetCopy("LBL_TL_EV_NOK"));
			return;
		case TypeOfClarification.ReplacementDueToTheftOrLoss:
		{
			ClarificationResultViewModel clarificationResultViewModel3 = this;
			string statusDescription;
			if (Success)
			{
				statusDescription = TextResourceProvider.GetCopy("LBTYRR");
			}
			else
			{
				statusDescription = ((clarification.ProcessStatus == ProcessStatus.Warning) ? TextResourceProvider.GetCopy("LBL_CR_INPROCESS") : TextResourceProvider.GetCopy("MGTERR"));
			}
			clarificationResultViewModel3.StatusDescription = statusDescription;
			return;
		}
		}
		IsClarification = ClarificationData.ClarificationType != TypeOfClarification.ExpenseVerification && ClarificationData.ClarificationType != TypeOfClarification.ReplacementDueToTheftOrLoss;
		ClarificationResultViewModel clarificationResultViewModel4 = this;
		string statusDescription2;
		if (Success)
		{
			statusDescription2 = TextResourceProvider.GetCopy("LBTYCS");
		}
		else
		{
			statusDescription2 = ((clarification.ProcessStatus == ProcessStatus.Warning) ? TextResourceProvider.GetCopy("LBL_CR_INPROCESS") : TextResourceProvider.GetCopy("MGTESC"));
		}
		clarificationResultViewModel4.StatusDescription = statusDescription2;
		if (clarification.ProcessStatus == ProcessStatus.Success)
		{
			await GetResolutionDaysSettingAsync();
		}
	}

	private async Task GetResolutionDaysSettingAsync()
	{
		DataColibri<GetSettingProductCustomerByKeyResponse> dataColibri = await _settings.GetSettingProductCustomerByKeyAsync(new GetSettingProductCustomerByKeyRequest
		{
			ProductCode = ClarificationData.Account.Product,
			CustomerKey = ClarificationData.Account.CustomerKey,
			AffinityCode = ClarificationData.Account.AffinityCode,
			SettingKey = GetAppSettings.ResolutionDaysForClarification.ToString()
		});
		if (dataColibri.Success && !string.IsNullOrEmpty(dataColibri.Data.SettingValue))
		{
			ResolutionDays = dataColibri.Data.SettingValue;
		}
		if (string.IsNullOrEmpty(ResolutionDays))
		{
			ResolutionDays = _configuration["ClarificationConfig:ResolutionDaysForClarification"];
		}
	}
}
