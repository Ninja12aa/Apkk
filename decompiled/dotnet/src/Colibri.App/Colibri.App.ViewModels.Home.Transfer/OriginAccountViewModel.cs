using System;
using System.Collections.Generic;
using System.Linq;
using System.Threading.Tasks;
using System.Windows.Input;
using Colibri.App.Data;
using Colibri.App.Helpers;
using Colibri.App.Models.Controls;
using Colibri.App.Models.DataBase;
using Colibri.App.Models.Home;
using Colibri.App.Models.Mappers;
using Colibri.App.Services.Contracts;
using Colibri.ClientRest;
using CommunityToolkit.Mvvm.Input;
using CommunityToolkit.Mvvm.Messaging;
using Microsoft.Maui.Controls;

namespace Colibri.App.ViewModels.Home.Transfer;

public class OriginAccountViewModel : BaseViewModel
{
	private IEnumerable<ActionItem> _originAccounts;

	public IEnumerable<ActionItem> OriginAccounts
	{
		get
		{
			return _originAccounts;
		}
		set
		{
			_originAccounts = value;
			OnPropertyChanged("OriginAccounts");
		}
	}

	public ActionItem OriginAccountSelected { get; set; }

	public IAsyncRelayCommand CancelCommand => new AsyncRelayCommand(async () =>
	{
		ChangeCanExecuteCommand(canExecute: false, CancelCommand);
		await BaseViewModel.OnBackPagePressedCommandAsync();
		ChangeCanExecuteCommand(canExecute: true, CancelCommand);
	}, () => CanExecuteCommand);

	public IAsyncRelayCommand AddCardCommand => new AsyncRelayCommand(async () =>
	{
		try
		{
			ChangeCanExecuteCommand(canExecute: false, AddCardCommand);
			_loadingService.ShowLoading();
			await _actionsService.GoToRegisterCardAsync();
		}
		catch (Exception exception)
		{
			_logService.LogError("AddCardCommand", exception);
		}
		finally
		{
			_loadingService.HideLoading();
			ChangeCanExecuteCommand(canExecute: true, AddCardCommand);
		}
	}, () => CanExecuteCommand);

	public OriginAccountViewModel(LocalDbService localDB, IAccountLogicService accountLogicServices)
	{
		Navigation = NavigationProvider.GetNavigation();
		_localDB = localDB;
		_accountLogicServices = accountLogicServices;
		LoadInitialData();
	}

	public ICommand AttachCommandOriginAccountSelectedAsync()
	{
		return new Command(async (object e) =>
		{
			_ = 1;
			try
			{
				ChangeCanExecuteCommand(canExecute: false, AttachCommandOriginAccountSelectedAsync());
				_loadingService.ShowLoading();
				ActionItem actionItem = (ActionItem)e;
				Account account = (Account)actionItem.Data;
				if (account != null)
				{
					OriginAccountSelected = actionItem;
					await GetBalanceAsync(account);
					await BaseViewModel.OnBackPagePressedCommandAsync();
					WeakReferenceMessenger.Default.Send(this);
				}
			}
			catch (Exception exception)
			{
				_logService.LogError("AttachCommandOriginAccountSelectedAsync", exception);
			}
			finally
			{
				_loadingService.HideLoading();
				ChangeCanExecuteCommand(canExecute: true, AttachCommandOriginAccountSelectedAsync());
			}
		}, (object e) => CanExecuteCommand);
	}

	private void LoadInitialData()
	{
		List<TAccount> list = _localDB.GetTable<TAccount>().ToList();
		List<ActionItem> list2 = new List<ActionItem>();
		foreach (TAccount item2 in list)
		{
			if (item2.CanC2COut != 0)
			{
				Account account = item2.ToAccountUi();
				account.CardOpStatus.CardOpStatusUpdated(account.CardOpStatus.CardStatus);
				ActionItem item = new ActionItem
				{
					Text = account.Alias,
					Detail = "Cuenta " + account.AccountNumber,
					ImageLeft = item2.ImageCardSmall,
					ImageRight = "ChevronRight",
					Command = AttachCommandOriginAccountSelectedAsync(),
					Data = account
				};
				list2.Add(item);
			}
		}
		OriginAccounts = list2;
	}

	private async Task GetBalanceAsync(Account account)
	{
		if (account.Balance == null || !account.Balance.IsLoaded)
		{
			await _accountLogicServices.GetBalanceAsync(new GetBalanceRequest
			{
				AccountNumber = account.AccountNumber,
				ProcessorID = account.ProcessorID
			});
		}
	}
}
