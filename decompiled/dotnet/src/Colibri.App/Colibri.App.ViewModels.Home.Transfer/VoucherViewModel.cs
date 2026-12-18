using System;
using System.CodeDom.Compiler;
using System.Collections.Generic;
using System.Collections.ObjectModel;
using System.Diagnostics.CodeAnalysis;
using System.Linq;
using System.Threading.Tasks;
using Colibri.App.AppServices.Contracts;
using Colibri.App.Data;
using Colibri.App.Helpers;
using Colibri.App.Models.DataBase;
using Colibri.App.Models.Enums;
using Colibri.App.Models.Home;
using Colibri.App.Models.Transfer;
using Colibri.App.Models.UIModels;
using Colibri.App.Services.Contracts;
using Colibri.ClientRest;
using CommunityToolkit.Mvvm.ComponentModel;
using CommunityToolkit.Mvvm.ComponentModel.__Internals;
using CommunityToolkit.Mvvm.Input;
using Microsoft.Maui.Controls;
using Microsoft.Maui.Graphics;

namespace Colibri.App.ViewModels.Home.Transfer;

public class VoucherViewModel : TransferBaseViewModel
{
	private string _statusDescription;

	private string _message;

	private string _statusIcon;

	private Color _statusColorIcon;

	private bool _success;

	private bool _showActions;

	private Color _statusBackgroundSummary;

	[ObservableProperty]
	private ObservableCollection<KeyValueItem> successDataList = new ObservableCollection<KeyValueItem>();

	private readonly IScreenshotService _screenshotService;

	private readonly IShareService _shareService;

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

	public bool ShowActions
	{
		get
		{
			return _showActions;
		}
		set
		{
			_showActions = value;
			OnPropertyChanged("ShowActions");
		}
	}

	public Color StatusBackgroundSummary
	{
		get
		{
			return _statusBackgroundSummary;
		}
		set
		{
			_statusBackgroundSummary = value;
			OnPropertyChanged("StatusBackgroundSummary");
		}
	}

	public IAsyncRelayCommand FinalizeCommand => new AsyncRelayCommand(async () =>
	{
		_ = 1;
		try
		{
			ChangeCanExecuteCommand(canExecute: false, FinalizeCommand);
			await GetBalanceAsync();
			await Navigation.PopToRootAsync();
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

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public ObservableCollection<KeyValueItem> SuccessDataList
	{
		get
		{
			return successDataList;
		}
		[MemberNotNull("successDataList")]
		set
		{
			if (!EqualityComparer<ObservableCollection<KeyValueItem>>.Default.Equals(successDataList, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.SuccessDataList);
				successDataList = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.SuccessDataList);
			}
		}
	}

	public VoucherViewModel(LocalDbService localDb, IAccountLogicService accountLogicServices, IScreenshotService screenshotService, IShareService shareService)
	{
		Navigation = NavigationProvider.GetNavigation();
		_accountLogicServices = accountLogicServices;
		_screenshotService = screenshotService;
		_shareService = shareService;
		_localDB = localDb;
		ShowActions = true;
	}

	public void LoadInitialData(Transaction transaction, bool success, string message)
	{
		TransferData = transaction;
		Message = message;
		Success = success;
		string statusIcon;
		if (Success)
		{
			statusIcon = "CheckCircle";
		}
		else
		{
			statusIcon = ((TransferData.TransactionStatus == ProcessStatus.Warning) ? "ExclamationCircle" : "XMarkCircle");
		}
		StatusIcon = statusIcon;
		Color statusColorIcon;
		if (Success)
		{
			statusColorIcon = (Color)Application.Current.Resources["Success40"];
		}
		else
		{
			statusColorIcon = ((TransferData.TransactionStatus == ProcessStatus.Warning) ? ((Color)Application.Current.Resources["Warning40"]) : ((Color)Application.Current.Resources["Danger40"]));
		}
		StatusColorIcon = statusColorIcon;
		string statusDescription;
		if (Success)
		{
			statusDescription = TextResourceProvider.GetCopy("MGTST");
		}
		else
		{
			statusDescription = ((TransferData.TransactionStatus == ProcessStatus.Warning) ? TextResourceProvider.GetCopy("LBL_TA_PROCESSING") : TextResourceProvider.GetCopy("MGTET"));
		}
		StatusDescription = statusDescription;
		StatusBackgroundSummary = (Success ? ((Color)Application.Current.Resources["Success10"]) : ((Color)Application.Current.Resources["Danger10"]));
		OnPropertyChanged("TransferData");
		if (Success)
		{
			GetSuccessData();
		}
	}

	public async Task ShareVoucherAsync(View content)
	{
		_ = 1;
		try
		{
			ShowActions = false;
			(string, string) tuple = await _screenshotService.TakeScreenshotAsync(content);
			await _shareService.ShareFileAsync(tuple.Item1, tuple.Item2);
		}
		catch (Exception exception)
		{
			_logService.LogError("ShareVoucherAsync", exception);
		}
		finally
		{
			ShowActions = true;
		}
	}

	private async Task GetBalanceAsync()
	{
		TAccount tAccount = _localDB.GetTable<TAccount>().ToList().Find((TAccount o) => o.AccountNumber == TransferData.Origin.Identifier);
		if (tAccount != null)
		{
			await _accountLogicServices.GetBalanceAsync(new GetBalanceRequest
			{
				AccountNumber = tAccount.AccountNumber,
				ProcessorID = tAccount.ProcessorID
			});
		}
	}

	private void GetSuccessData()
	{
		bool flag = IsValidPocket(TransferData.Origin.Data, out var _);
		bool flag2 = IsValidPocket(TransferData.Destination.Data, out var _);
		List<KeyValueItem> list = new List<KeyValueItem>();
		list.Add(new KeyValueItem
		{
			Key = TextResourceProvider.GetCopy("LBL_DATE"),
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
		SuccessDataList?.Clear();
		SuccessDataList = new ObservableCollection<KeyValueItem>(list);
		OnPropertyChanged("SuccessDataList");
	}

	public bool IsValidPocket(object data, out Pocket pocket)
	{
		pocket = data as Pocket;
		return pocket != null;
	}
}
