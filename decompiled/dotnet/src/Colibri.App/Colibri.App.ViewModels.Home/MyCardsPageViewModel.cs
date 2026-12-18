using System;
using System.CodeDom.Compiler;
using System.Collections.Generic;
using System.Collections.ObjectModel;
using System.Diagnostics.CodeAnalysis;
using System.Linq;
using System.Windows.Input;
using Colibri.App.Data;
using Colibri.App.Models.DataBase;
using Colibri.App.Models.Home;
using Colibri.App.Models.Mappers;
using Colibri.App.Services.Contracts;
using Colibri.Models.Enums;
using CommunityToolkit.Mvvm.ComponentModel;
using CommunityToolkit.Mvvm.ComponentModel.__Internals;
using CommunityToolkit.Mvvm.Input;
using CommunityToolkit.Mvvm.Messaging;
using Microsoft.Maui.ApplicationModel;
using Microsoft.Maui.Controls;

namespace Colibri.App.ViewModels.Home;

public class MyCardsPageViewModel : BaseViewModel
{
	[ObservableProperty]
	private ObservableCollection<Account> accounts;

	[ObservableProperty]
	private bool isVisibleAddCard;

	public IAsyncRelayCommand RegisterCardCommand => new AsyncRelayCommand(async () =>
	{
		try
		{
			ChangeCanExecuteCommand(canExecute: false, RegisterCardCommand);
			await _actionsService.GoToRegisterCardAsync();
		}
		catch (Exception exception)
		{
			_logService.LogError("RegisterCardCommand", exception);
		}
		finally
		{
			ChangeCanExecuteCommand(canExecute: true, RegisterCardCommand);
		}
	}, () => CanExecuteCommand);

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public ObservableCollection<Account> Accounts
	{
		get
		{
			return accounts;
		}
		[MemberNotNull("accounts")]
		set
		{
			if (!EqualityComparer<ObservableCollection<Account>>.Default.Equals(accounts, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.Accounts);
				accounts = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.Accounts);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public bool IsVisibleAddCard
	{
		get
		{
			return isVisibleAddCard;
		}
		set
		{
			if (!EqualityComparer<bool>.Default.Equals(isVisibleAddCard, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.IsVisibleAddCard);
				isVisibleAddCard = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.IsVisibleAddCard);
			}
		}
	}

	public MyCardsPageViewModel(LocalDbService localDB, IAccountLogicService accountLogicServices, INavigation navigation)
	{
		_localDB = localDB;
		_accountLogicServices = accountLogicServices;
		Navigation = navigation;
		LoadInitialData();
	}

	private void LoadInitialData()
	{
		List<TAccount> list = _localDB.GetTable<TAccount>().ToList();
		List<Account> list2 = new List<Account>();
		_logService.LogInformation("LoadInitialData", $"[BALANCE_COUNTER] Cargando {list.Count} cuentas desde BD local:");
		foreach (TAccount item in list)
		{
			Account account = item.ToAccountUi();
			account.IsLoaded = true;
			account.SelectedAccountCommand = AttachCommandOnSelectedAccount();
			list2.Add(account);
		}
		Accounts = new ObservableCollection<Account>(list2);
		bool.TryParse(_localDB.GetSettingApp(GetAppSettings.FFAddCardOn.ToString()), out var result);
		IsVisibleAddCard = result;
	}

	public ICommand AttachCommandOnSelectedAccount()
	{
		return new Command((object e) =>
		{
			try
			{
				SelectedAccountChanged((Account)e);
			}
			catch (Exception exception)
			{
				_logService.LogError("AttachCommandOnSelectedTarget", exception);
			}
		}, (object e) => true);
	}

	private static void SelectedAccountChanged(Account selectedAccount)
	{
		if (selectedAccount == null)
		{
			return;
		}
		WeakReferenceMessenger.Default.Send(selectedAccount);
		if (Shell.Current != null)
		{
			MainThread.BeginInvokeOnMainThread(async () =>
			{
				await Shell.Current.GoToAsync("///Home");
			});
		}
	}

	private Balance GetBalanceInLocalDbServiceByAccountNumber(string accountNumber)
	{
		TAccount tAccount = _localDB.GetTable<TAccount>().ToList().Find((TAccount o) => o.AccountNumber == accountNumber);
		if (tAccount == null || !tAccount.Balance.HasValue)
		{
			return new Balance();
		}
		return new Balance(tAccount.Balance, tAccount.LastBalanceUpdateDate, notAvailable: false, tAccount.CurrencySymbol);
	}
}
