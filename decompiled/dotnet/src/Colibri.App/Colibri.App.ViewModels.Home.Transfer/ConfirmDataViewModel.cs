using System;
using System.CodeDom.Compiler;
using System.Collections.Generic;
using System.Collections.ObjectModel;
using System.Diagnostics.CodeAnalysis;
using System.Linq;
using System.Threading.Tasks;
using Colibri.App.Features.Home.Transfer;
using Colibri.App.Helpers;
using Colibri.App.Models.Enums;
using Colibri.App.Models.Home;
using Colibri.App.Models.Transfer;
using Colibri.App.Models.UIModels;
using Colibri.App.Services.Contracts;
using CommunityToolkit.Mvvm.ComponentModel;
using CommunityToolkit.Mvvm.ComponentModel.__Internals;
using CommunityToolkit.Mvvm.Input;

namespace Colibri.App.ViewModels.Home.Transfer;

public class ConfirmDataViewModel : TransferBaseViewModel
{
	[ObservableProperty]
	private ObservableCollection<KeyValueItem> confirmDataList = new ObservableCollection<KeyValueItem>();

	public new IAsyncRelayCommand ContinueCommand => new AsyncRelayCommand(async () =>
	{
		try
		{
			ChangeCanExecuteCommand(canExecute: false, ContinueCommand);
			_loadingService.ShowLoading();
			await ContinueAsync();
		}
		catch (Exception exception)
		{
			_logService.LogError("ContinueAsync", exception);
		}
		finally
		{
			_loadingService.HideLoading();
			ChangeCanExecuteCommand(canExecute: true, ContinueCommand);
		}
	}, () => CanExecuteCommand);

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public ObservableCollection<KeyValueItem> ConfirmDataList
	{
		get
		{
			return confirmDataList;
		}
		[MemberNotNull("confirmDataList")]
		set
		{
			if (!EqualityComparer<ObservableCollection<KeyValueItem>>.Default.Equals(confirmDataList, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.ConfirmDataList);
				confirmDataList = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.ConfirmDataList);
			}
		}
	}

	public ConfirmDataViewModel(IOtpLogicService otpLogicService, ITransferC2CLogicService transferC2CLogicService)
	{
		Navigation = NavigationProvider.GetNavigation();
		_otpLogicService = otpLogicService;
		_transferC2cLogicService = transferC2CLogicService;
	}

	public void LoadInitialData(Account account, Transaction transaction)
	{
		CurrentAccount = account;
		TransferData = transaction;
		GetConfirmData();
	}

	protected override async Task ContinueAsync()
	{
		await ValidateC2CSecuritySettings();
	}

	private async Task ValidateC2CSecuritySettings()
	{
		if (TransferData.SecurityTypesIds.Length == 0 || !TransferData.SecurityTypesIds.Any((int o) => o == 1 || o == 2))
		{
			await TransferProcessAsync();
		}
		else
		{
			await ApplySecuritySettingsAsync();
		}
	}

	private async Task ApplySecuritySettingsAsync()
	{
		VerificationType type = VerificationType.SMS;
		if (!TransferData.SecurityTypesIds.Any((int o) => o == 1) && TransferData.SecurityTypesIds.Any((int o) => o == 2))
		{
			type = VerificationType.Email;
		}
		if (await SendOtpAsync(type))
		{
			VerifyTransactionViewModel service = ServiceLocator.GetService<VerifyTransactionViewModel>();
			await Navigation.PushAsync(new VerifyTransaction(service, TransferData, CurrentAccount));
		}
	}

	private void GetConfirmData()
	{
		bool flag = IsValidPocket(TransferData.Origin.Data, out var _);
		bool flag2 = IsValidPocket(TransferData.Destination.Data, out var _);
		List<KeyValueItem> list = new List<KeyValueItem>();
		list.Add(new KeyValueItem
		{
			Key = TextResourceProvider.GetCopy("LBL_DATETIME"),
			Value = TransferData.DateFmt
		});
		list.Add(new KeyValueItem
		{
			Key = TextResourceProvider.GetCopy("LBTDCP"),
			Value = TransferData.Concept
		});
		list.Add(new KeyValueItem
		{
			Key = TextResourceProvider.GetCopy("LBL_ORIGIN"),
			Value = ((!flag) ? TransferData.Origin.Identifier : (TextResourceProvider.GetCopy("LBL_POCKET") + " " + TransferData.Origin.Alias))
		});
		list.Add(new KeyValueItem
		{
			Key = TextResourceProvider.GetCopy("LBL_DESTINATION"),
			Value = ((!flag2) ? TransferData.Destination.Identifier : (TextResourceProvider.GetCopy("LBL_POCKET") + " " + TransferData.Destination.Alias))
		});
		list.Add(new KeyValueItem
		{
			Key = TextResourceProvider.GetCopy("LBTAP"),
			Value = TransferData.AmountFmt + " " + TransferData.Origin.CurrencyCode
		});
		ConfirmDataList?.Clear();
		ConfirmDataList = new ObservableCollection<KeyValueItem>(list);
	}

	public bool IsValidPocket(object data, out Pocket pocket)
	{
		pocket = data as Pocket;
		return pocket != null;
	}
}
