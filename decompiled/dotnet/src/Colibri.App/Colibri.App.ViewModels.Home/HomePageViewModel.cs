using System;
using System.Collections.Generic;
using System.Collections.ObjectModel;
using System.Globalization;
using System.Linq;
using System.Threading.Tasks;
using System.Timers;
using System.Windows.Input;
using Colibri.App.AppServices.Managers;
using Colibri.App.Data;
using Colibri.App.Features.Home.Home;
using Colibri.App.Helpers;
using Colibri.App.Models.Controls;
using Colibri.App.Models.DataBase;
using Colibri.App.Models.Enums;
using Colibri.App.Models.Home;
using Colibri.App.Models.Mappers;
using Colibri.App.Services.Contracts;
using Colibri.App.Services.Implements;
using Colibri.App.ViewModels.Home.Home;
using Colibri.ClientRest;
using Colibri.Models.Enums;
using CommunityToolkit.Maui.Core;
using CommunityToolkit.Mvvm.Input;
using CommunityToolkit.Mvvm.Messaging;
using Microsoft.Extensions.Configuration;
using Microsoft.Maui.ApplicationModel;
using Microsoft.Maui.ApplicationModel.DataTransfer;
using Microsoft.Maui.Controls;

namespace Colibri.App.ViewModels.Home;

public class HomePageViewModel : BaseViewModel
{
	private readonly Timer _retryBalanceTimer = new Timer();

	private int _maxRefreshRetries;

	private bool _isRefreshing;

	private bool _activeLastUpdateBalance;

	private bool _isVisibleHomeOptions;

	private IEnumerable<ActionItem> _itemSource;

	private string _nameStyle;

	private bool _visibleMovements;

	private bool AddCardOn { get; set; }

	public bool IsRefreshing
	{
		get
		{
			return _isRefreshing;
		}
		set
		{
			_isRefreshing = value;
			OnPropertyChanged("IsRefreshing");
		}
	}

	public bool ActiveLastUpdateBalance
	{
		get
		{
			return _activeLastUpdateBalance;
		}
		set
		{
			_activeLastUpdateBalance = value;
			OnPropertyChanged("ActiveLastUpdateBalance");
		}
	}

	public bool IsVisibleHomeOptions
	{
		get
		{
			return _isVisibleHomeOptions;
		}
		set
		{
			_isVisibleHomeOptions = value;
			OnPropertyChanged("IsVisibleHomeOptions");
		}
	}

	public IEnumerable<ActionItem> ItemSource
	{
		get
		{
			return _itemSource;
		}
		set
		{
			_itemSource = value;
			OnPropertyChanged("ItemSource");
		}
	}

	public string NameStyle
	{
		get
		{
			return _nameStyle;
		}
		set
		{
			_nameStyle = value;
			OnPropertyChanged("NameStyle");
		}
	}

	public bool VisibleMovements
	{
		get
		{
			return _visibleMovements;
		}
		set
		{
			_visibleMovements = value;
			OnPropertyChanged("VisibleMovements");
		}
	}

	public ICommand MovementsCommand => new Command(async () =>
	{
		if (IsBusy)
		{
			return;
		}
		try
		{
			IsBusy = true;
			ChangeCanExecuteCommand(canExecute: false, MovementsCommand);
			_loadingService.ShowLoading();
			await _actionsService.GoToMovementsAsync(CurrentAccount);
		}
		catch (Exception exception)
		{
			_logService.LogError("MovementsCommand", exception);
			_loadingService.HideLoading();
		}
		finally
		{
			_loadingService.HideLoading();
			ChangeCanExecuteCommand(canExecute: true, MovementsCommand);
			IsBusy = false;
		}
	}, () => CanExecuteCommand && !IsBusy);

	public ICommand AccountDetailCommand => new Command(async () =>
	{
		if (IsBusy)
		{
			return;
		}
		try
		{
			IsBusy = true;
			ChangeCanExecuteCommand(canExecute: false, AccountDetailCommand);
			_loadingService.ShowLoading();
			await AccountDetailAsync();
		}
		catch (Exception exception)
		{
			_logService.LogError("AccountDetailCommand", exception);
			_loadingService.HideLoading();
		}
		finally
		{
			_loadingService.HideLoading();
			ChangeCanExecuteCommand(canExecute: true, AccountDetailCommand);
			IsBusy = false;
		}
	}, () => CanExecuteCommand && !IsBusy);

	public ICommand RefreshHomeCommand => new Command(async () =>
	{
		try
		{
			ChangeCanExecuteCommand(canExecute: false, RefreshHomeCommand);
			await RefreshHomeAsync();
		}
		catch (Exception exception)
		{
			_logService.LogError("RefreshHomeCommand", exception);
		}
		finally
		{
			ChangeCanExecuteCommand(canExecute: true, RefreshHomeCommand);
		}
	}, () => CanExecuteCommand);

	public ICommand BalanceInfoCommand => new Command(async () =>
	{
		try
		{
			ChangeCanExecuteCommand(canExecute: false, BalanceInfoCommand);
			await _alertService.ShowAlertAsync(TextResourceProvider.GetCopy("ATB"), TextResourceProvider.GetCopy("BNTA"), null);
		}
		catch (Exception exception)
		{
			_logService.LogError("BalanceInfoCommand", exception);
		}
		finally
		{
			ChangeCanExecuteCommand(canExecute: true, BalanceInfoCommand);
		}
	}, () => CanExecuteCommand);

	public IAsyncRelayCommand CopyAccountNumberCommand => new AsyncRelayCommand(async () =>
	{
		try
		{
			ChangeCanExecuteCommand(canExecute: false, CopyAccountNumberCommand);
			MainThread.BeginInvokeOnMainThread(() =>
			{
				Clipboard.Default.SetTextAsync(CurrentAccount.AccountNumber);
			});
			await _alertService.ShowToastAsync(TextResourceProvider.GetCopy("LBTCTXT"));
		}
		catch (Exception exception)
		{
			_logService.LogError("CopyAccountNumberCommand", exception);
		}
		finally
		{
			ChangeCanExecuteCommand(canExecute: true, CopyAccountNumberCommand);
		}
	}, () => CanExecuteCommand);

	public ICommand PocketsCommand => new Command(async () =>
	{
		if (IsBusy)
		{
			return;
		}
		try
		{
			IsBusy = true;
			ChangeCanExecuteCommand(canExecute: false, PocketsCommand);
			_loadingService.ShowLoading();
			await PocketsAsync();
		}
		catch (Exception exception)
		{
			_logService.LogError("PocketsCommand", exception);
			_loadingService.HideLoading();
		}
		finally
		{
			_loadingService.HideLoading();
			ChangeCanExecuteCommand(canExecute: true, PocketsCommand);
			IsBusy = false;
		}
	}, () => CanExecuteCommand && !IsBusy);

	public static event Action<bool> BlockTabsEvent;

	public HomePageViewModel(LocalDbService localDb, ISignalRService signalRService, IAccountLogicService accountLogicServices, IConfiguration configuration)
	{
		Navigation = NavigationProvider.GetNavigation();
		_localDB = localDb;
		_signalRService = signalRService;
		_accountLogicServices = accountLogicServices;
		_configuration = configuration;
		SetConfigByIdApp();
		LoadInitialData();
		RegisterRecipients();
	}

	public static void BlockTabs(bool block)
	{
		BlockTabsEvent?.Invoke(block);
	}

	private void LoadInitialData()
	{
		CurrentAccount = new Account
		{
			Alias = "...",
			Masked = "...",
			AccountNumber = "...",
			Token = "...",
			CardGroupDescription = "...",
			Balance = new Balance(),
			Product = "",
			ImageProduct = ((IdApp == AppIdentifier.Colibri) ? "K285" : "card_default")
		};
		string settingApp = _localDB.GetSettingApp(GetAppSettings.FFLastDateUpdateBalanceOn.ToString());
		bool.TryParse(settingApp, out var result);
		ActiveLastUpdateBalance = result;
		bool.TryParse(_localDB.GetSettingApp(GetAppSettings.FFAddCardOn.ToString()), out var result2);
		AddCardOn = result2;
		_maxRefreshRetries = (int.TryParse(_localDB.GetSettingApp(GetAppSettings.FFRetriesBalance.ToString()), out var result3) ? result3 : 0);
		ConfigureBalanceTimer();
		BlockTabs(block: true);
		GetServicesAsync();
	}

	private void ConfigureBalanceTimer()
	{
		_retryBalanceTimer.AutoReset = false;
		_retryBalanceTimer.Interval = 10000.0;
		_retryBalanceTimer.Elapsed += RetryGetBalanceOnTimerElapsed;
	}

	public void RefreshImageProduct()
	{
		OnPropertyChanged("CurrentAccount");
	}

	private async Task GetServicesAsync()
	{
		await _signalRService.InitConnectionAsync();
		await _accountLogicServices.GetAccountAsync();
	}

	private void RegisterRecipients()
	{
		WeakReferenceMessenger.Default.Register(this, (object r, Account o) =>
		{
			OnMessageReceivedGetAccountAsync(o);
		});
		WeakReferenceMessenger.Default.Register(this, (object r, Balance o) =>
		{
			OnMessageReceivedGetBalanceByAccount(o);
		});
		WeakReferenceMessenger.Default.Register(this, (object r, SignalRService o) =>
		{
			if (!o.IsOnline)
			{
				MainThread.InvokeOnMainThreadAsync(async () =>
				{
					await _alertService.ShowToastAsync(TextResourceProvider.GetCopy("MGTECS"), ToastDuration.Long);
				});
			}
		});
	}

	private async void OnMessageReceivedGetAccountAsync(Account _account)
	{
		if (_account == null || string.IsNullOrEmpty(_account.AccountNumber))
		{
			await UserWithoutAccountDetailsAsync();
			return;
		}
		CurrentAccount.AccountNumber = _account.AccountNumber;
		CurrentAccount.Token = _account.Token;
		CurrentAccount.Alias = _account.Alias;
		CurrentAccount.Masked = _account.Masked;
		CurrentAccount.ProcessorID = _account.ProcessorID;
		CurrentAccount.CardGroupDescription = _account.CardGroupDescription;
		CurrentAccount.PayingDate = _account.PayingDate;
		CurrentAccount.LastPayingDate = _account.LastPayingDate;
		CurrentAccount.IsLoaded = true;
		CurrentAccount.Balance = _account.Balance;
		CurrentAccount.CardOpStatus = _account.CardOpStatus;
		CurrentAccount.Product = _account.Product;
		CurrentAccount.CurrencyCode = _account.CurrencyCode;
		CurrentAccount.CurrencySymbol = _account.CurrencySymbol;
		CurrentAccount.CanChangeNip = _account.CanChangeNip;
		CurrentAccount.ImageProduct = _account.ImageProduct;
		CurrentAccount.CardDetailVisibility = _account.CardDetailVisibility;
		CurrentAccount.CanC2COut = _account.CanC2COut;
		CurrentAccount.CustomerKey = _account.CustomerKey;
		CurrentAccount.CanRequestFunds = _account.CanRequestFunds;
		CurrentAccount.CanRequestServices = _account.CanRequestServices;
		CurrentAccount.Controls = _account.Controls;
		CurrentAccount.HasGroup = _account.HasGroup;
		CurrentAccount.HasDepositDate = _account.HasDepositDate;
		CurrentAccount.OwnCardsSecurityIds = _account.OwnCardsSecurityIds;
		CurrentAccount.ThirdPartyCardsSecurityIds = _account.ThirdPartyCardsSecurityIds;
		CurrentAccount.CanRefreshBalance = _account.CanRefreshBalance;
		CurrentAccount.BalanceRefreshAttempts = _account.BalanceRefreshAttempts;
		CurrentAccount.CanCardReplacement = _account.CanCardReplacement;
		CurrentAccount.AffiliatedBusinesses = _account.AffiliatedBusinesses;
		CurrentAccount.Faqs = _account.Faqs;
		CurrentAccount.CanShowPinOffline = _account.CanShowPinOffline;
		CurrentAccount.HasPockets = _account.HasPockets;
		CurrentAccount.AccountStatement = _account.AccountStatement;
		CurrentAccount.WildCard = _account.WildCard;
		GetBalance();
		BlockTabs(block: false);
		if (IsVisibleHomeOptions)
		{
			ItemSource = GetAccountOptionsListForHome();
		}
	}

	private void OnMessageReceivedGetBalanceByAccount(Balance balance)
	{
		if (balance.AccountNumber != CurrentAccount.AccountNumber)
		{
			return;
		}
		CurrentAccount.Balance = balance;
		List<TPocket> list = _localDB.GetTable<TPocket>().ToList().FindAll((TPocket o) => o.AccountNumber == balance.AccountNumber);
		Account account = CurrentAccount;
		ObservableCollection<Pocket> observableCollection = new ObservableCollection<Pocket>();
		foreach (Pocket item in list.Select((TPocket p) => p.ToPocketUi()))
		{
			observableCollection.Add(item);
		}
		account.Pockets = observableCollection;
		_retryBalanceTimer.Stop();
		IsRefreshing = false;
	}

	private async Task AccountDetailAsync()
	{
		if (!CurrentAccount.IsLoaded)
		{
			return;
		}
		try
		{
			AccountDetailsPageViewModel vm = ServiceLocator.GetService<AccountDetailsPageViewModel>();
			await vm.LoadInitialData(CurrentAccount);
			await Navigation.PushAsync(new AccountDetailsPage(vm));
		}
		catch (Exception exception)
		{
			_logService.LogError("AccountDetailAsync", exception);
		}
	}

	private void RetryGetBalanceOnTimerElapsed(object sender, ElapsedEventArgs e)
	{
		_logService.LogInformation("RetryGetBalanceOnTimerElapsed", TextResourceProvider.GetCopy("MGTFWR"));
		if (CurrentAccount.Balance == null || !CurrentAccount.Balance.IsLoaded || (CurrentAccount.Balance.IsLoaded && CurrentAccount.Balance.BalanceLabel.Contains(TextResourceProvider.GetCopy("MGTNA"))))
		{
			CurrentAccount.Balance = new Balance(null, null, notAvailable: true)
			{
				AccountNumber = CurrentAccount.AccountNumber
			};
		}
		_retryBalanceTimer.Stop();
		IsRefreshing = false;
	}

	private async Task RefreshHomeAsync()
	{
		if (!CurrentAccount.CanRefreshBalance && (!CurrentAccount.IsLoaded || (CurrentAccount.Balance != null && CurrentAccount.Balance.IsLoaded && !CurrentAccount.Balance.BalanceLabel.Contains("No disponible"))))
		{
			IsRefreshing = false;
			return;
		}
		try
		{
			if (string.IsNullOrEmpty(CurrentAccount.AccountNumber) || CurrentAccount.AccountNumber.Contains("..."))
			{
				_retryBalanceTimer.Stop();
				IsRefreshing = false;
				await _alertService.ShowAlertAsync(TextResourceProvider.GetCopy("MGTW"), TextResourceProvider.GetCopy("MGTPRAD"), TextResourceProvider.GetCopy("BNTA"), null);
			}
			else if (!CanRefreshBalance())
			{
				IsRefreshing = false;
			}
			else
			{
				CurrentAccount.Balance.IsLoaded = false;
				await HandleAttemptsRefreshBalanceAsync();
				GetBalance();
			}
		}
		catch (Exception exception)
		{
			_logService.LogError("RefreshHomeAsync", exception);
		}
		finally
		{
			IsRefreshing = false;
		}
	}

	private bool CanRefreshBalance()
	{
		if (_maxRefreshRetries == -1)
		{
			return true;
		}
		bool result = false;
		if (CurrentAccount.CanRefreshBalance)
		{
			result = true;
		}
		if (CurrentAccount.BalanceRefreshAttempts >= _maxRefreshRetries)
		{
			result = false;
		}
		return result;
	}

	private async Task HandleAttemptsRefreshBalanceAsync()
	{
		if (_maxRefreshRetries == -1)
		{
			return;
		}
		TAccount account = _localDB.GetTable<TAccount>().FirstOrDefault((TAccount a) => a.AccountNumber == CurrentAccount.AccountNumber);
		if (account == null)
		{
			return;
		}
		try
		{
			_ = account.BalanceRefreshAttempts;
			account.BalanceRefreshAttempts++;
			await _localDB.UpdateItemAsync(account);
			CurrentAccount.BalanceRefreshAttempts = account.BalanceRefreshAttempts;
		}
		catch (Exception exception)
		{
			_logService.LogError("HandleAttemptsRefreshBalanceAsync", exception);
		}
	}

	private void GetBalance()
	{
		if (!CurrentAccount.CanRefreshBalance && CurrentAccount.Balance != null && CurrentAccount.Balance.IsLoaded)
		{
			GetPayingDateLabel();
			return;
		}
		Balance balance = new Balance(0m, null)
		{
			AccountNumber = CurrentAccount.AccountNumber
		};
		DateTime now = DateTime.Now;
		if ((!CurrentAccount.LastPayingDate.HasValue || CurrentAccount.LastPayingDate == new DateTime(1, 1, 1, 0, 0, 0, DateTimeKind.Utc)) && !CurrentAccount.CanRequestServices)
		{
			CurrentAccount.Balance = balance;
			GetPayingDateLabel();
			IsRefreshing = false;
			BlockTabs(block: false);
			return;
		}
		GetPayingDateLabel();
		if (!CurrentAccount.LastPayingDate.HasValue)
		{
			goto IL_018f;
		}
		DateTime? lastPayingDate = CurrentAccount.LastPayingDate;
		DateTime dateTime = new DateTime(1, 1, 1, 0, 0, 0, DateTimeKind.Utc);
		if (lastPayingDate.HasValue && !(lastPayingDate.GetValueOrDefault() != dateTime) && !(CurrentAccount.LastPayingDate > now))
		{
			dateTime = now;
			lastPayingDate = CurrentAccount.LastPayingDate;
			if (!(dateTime >= lastPayingDate))
			{
				goto IL_018f;
			}
		}
		goto IL_019c;
		IL_019c:
		_accountLogicServices.GetBalanceAsync(new GetBalanceRequest
		{
			AccountNumber = CurrentAccount.AccountNumber,
			ProcessorID = CurrentAccount.ProcessorID
		});
		BlockTabs(block: false);
		_retryBalanceTimer.Start();
		return;
		IL_018f:
		if (!CurrentAccount.CanRequestServices)
		{
			return;
		}
		goto IL_019c;
	}

	private void GetPayingDateLabel()
	{
		if (!CurrentAccount.PayingDate.HasValue || CurrentAccount.PayingDate == new DateTime(1, 1, 1, 0, 0, 0, DateTimeKind.Utc))
		{
			CurrentAccount.PayingDateLabel = TextResourceProvider.GetCopy("MGTBD");
		}
		else
		{
			CurrentAccount.PayingDateLabel = CurrentAccount.PayingDate?.ToString("dd/MM/yyyy", CultureInfo.CurrentUICulture);
		}
	}

	private async Task UserWithoutAccountDetailsAsync()
	{
		_logService.LogInformation("UserWithoutAccountDetailsAsync", TextResourceProvider.GetCopy("MGTAR"));
		CurrentAccount.IsLoaded = true;
		CurrentAccount.Balance.IsLoaded = true;
		string text = _configuration["ColibriConfig:IdApp"];
		if (string.IsNullOrEmpty(text) || !text.Equals("2") || !AddCardOn)
		{
			await BusinessRulesDefaultAsync();
		}
		else
		{
			await BusinessRulesForTengoAsync();
		}
	}

	private async Task BusinessRulesDefaultAsync()
	{
		try
		{
			await _alertService.ShowAlertAsync(TextResourceProvider.GetCopy("MGTW"), TextResourceProvider.GetCopy("MGTPRAD"), TextResourceProvider.GetCopy("BNTA"), null);
		}
		catch (Exception exception)
		{
			_logService.LogError("BusinessRulesForTengoAsync", exception);
		}
		finally
		{
			await SessionManager.Instance.LogOutSessionAsync();
		}
	}

	private async Task BusinessRulesForTengoAsync()
	{
		_ = 2;
		try
		{
			BlockTabs(block: false);
			if (await _alertService.ShowConfirmAsync(TextResourceProvider.GetCopy("MGTPRADC"), TextResourceProvider.GetCopy("MGTRC"), TextResourceProvider.GetCopy("BNTCL"), null))
			{
				if (MainThread.IsMainThread)
				{
					_logService.LogInformation("BusinessRulesForTengoAsync", "Desde IsMainThread");
					await _actionsService.GoToRegisterCardAsync();
					return;
				}
				_logService.LogInformation("BusinessRulesForTengoAsync", "Forzando hilo Main Thread");
				MainThread.BeginInvokeOnMainThread(async () =>
				{
					await _actionsService.GoToRegisterCardAsync();
				});
			}
			else
			{
				await SessionManager.Instance.LogOutSessionAsync();
			}
		}
		catch (Exception exception)
		{
			_logService.LogError("BusinessRulesForTengoAsync", exception);
		}
	}

	private List<ActionItem> GetAccountOptionsListForHome()
	{
		List<ActionItem> list = new List<ActionItem>();
		GetMovementsOption(list);
		GetTransferC2COption(list, CurrentAccount.CanC2COut, CurrentAccount.CanC2COut);
		GetRequestFunds(list, CurrentAccount.CanRequestFunds, CurrentAccount.CanRequestFunds);
		return list;
	}

	private void SetConfigByIdApp()
	{
		AppIdentifier idApp = IdApp;
		if (idApp == AppIdentifier.Colibri)
		{
			_nameStyle = "Colibri";
			VisibleMovements = true;
			IsVisibleHomeOptions = false;
		}
		else
		{
			_nameStyle = "Tengo";
			VisibleMovements = false;
			IsVisibleHomeOptions = true;
		}
	}

	private async Task PocketsAsync()
	{
		if (!CurrentAccount.IsLoaded || !CurrentAccount.HasActivePockets)
		{
			return;
		}
		try
		{
			await Shell.Current.GoToAsync("PocketPage", new Dictionary<string, object> { { "Account", CurrentAccount } });
		}
		catch (Exception exception)
		{
			_logService.LogError("PocketsAsync", exception);
		}
	}
}
