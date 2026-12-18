using System;
using System.Linq;
using System.Threading.Tasks;
using System.Windows.Input;
using Colibri.App.Data;
using Colibri.App.Features.Home.Transfer;
using Colibri.App.Helpers;
using Colibri.App.Models.DataBase;
using Colibri.App.Models.Enums;
using Colibri.App.Models.Home;
using Colibri.App.Models.Transfer;
using Colibri.App.Services.Contracts;
using Colibri.ClientRest;
using CommunityToolkit.Mvvm.Messaging;
using Microsoft.Maui.Controls;

namespace Colibri.App.ViewModels.Home.Transfer;

public class TransferC2cViewModel : TransferBaseViewModel
{
	private Colibri.App.Models.Transfer.DestinationAccount? SelectedDestinationAccountData { get; set; }

	public TransferC2cViewModel(LocalDbService localDB, ICardLogicService cardLogicService)
	{
		Navigation = NavigationProvider.GetNavigation();
		_localDB = localDB;
		_cardLogicService = cardLogicService;
	}

	public ICommand AttachCommandOriginAccountAsync()
	{
		return new Command(async (object e) =>
		{
			try
			{
				ChangeCanExecuteCommand(canExecute: false, AttachCommandOriginAccountAsync());
				_loadingService.ShowLoading();
				OriginAccount service = ServiceLocator.GetService<OriginAccount>();
				await Navigation.PushAsync(service);
			}
			catch (Exception exception)
			{
				_logService.LogError("AttachCommandOriginAccountAsync", exception);
			}
			finally
			{
				_loadingService.HideLoading();
				ChangeCanExecuteCommand(canExecute: true, AttachCommandOriginAccountAsync());
			}
		}, (object e) => CanExecuteCommand);
	}

	public ICommand AttachCommandDestinationAccountAsync()
	{
		return new Command(async (object e) =>
		{
			_ = 1;
			try
			{
				ChangeCanExecuteCommand(canExecute: false, AttachCommandDestinationAccountAsync());
				_loadingService.ShowLoading();
				DestinationAccountViewModel vm = ServiceLocator.GetService<DestinationAccountViewModel>();
				await vm.LoadInitialDataAsync(CurrentAccount);
				await Navigation.PushAsync(new Colibri.App.Features.Home.Transfer.DestinationAccount(vm));
			}
			catch (Exception exception)
			{
				_logService.LogError("AttachCommandDestinationAccountAsync", exception);
			}
			finally
			{
				_loadingService.HideLoading();
				ChangeCanExecuteCommand(canExecute: true, AttachCommandDestinationAccountAsync());
			}
		}, (object e) => CanExecuteCommand);
	}

	public async Task LoadInitialData(Account account)
	{
		CurrentAccount = account;
		Origin = new TransferItem();
		Destination = new TransferItem();
		SetOriginAccountItem(account);
		SetDestinationItem(null);
		RegisterRecipients();
		await ValidCardStatusAsync(account);
	}

	protected override async Task ContinueAsync()
	{
		_logService.LogInformation("ContinueAsync", string.Empty);
		try
		{
			_loadingService.ShowLoading();
			if (await ValidateTransferDataAsync())
			{
				Transaction transaction = new Transaction
				{
					Origin = Origin,
					Destination = Destination,
					Amount = Amount,
					AmountFmt = Amount.ToString("C", CultureProvider.GetCultureInfoMX()),
					Concept = Concept,
					VerificationType = VerificationType,
					DestinationAccountData = SelectedDestinationAccountData,
					SecurityTypesIds = GetSecuritySettingsForTransfer(),
					DateFmt = DateTime.Now.ToString("dd/MM/yyyy hh:mm tt")
				};
				ConfirmDataViewModel service = ServiceLocator.GetService<ConfirmDataViewModel>();
				service.LoadInitialData(CurrentAccount, transaction);
				await Navigation.PushAsync(new ConfirmData(service));
			}
		}
		catch (Exception exception)
		{
			_logService.LogError("ContinueAsync", exception);
			ChangeCanExecuteCommand(canExecute: true, ContinueCommand);
		}
		finally
		{
			_loadingService.HideLoading();
		}
	}

	private void RegisterRecipients()
	{
		WeakReferenceMessenger.Default.Register(this, (object r, OriginAccountViewModel o) =>
		{
			OnMsgReceivedOriginAccountSelected(o);
		});
		WeakReferenceMessenger.Default.Register(this, (object r, DestinationAccountViewModel o) =>
		{
			OnMsgReceivedDestinationAccountSelected(o);
		});
	}

	private void OnMsgReceivedOriginAccountSelected(OriginAccountViewModel o)
	{
		Account originAccountItem = (Account)o.OriginAccountSelected.Data;
		SetOriginAccountItem(originAccountItem);
	}

	private void OnMsgReceivedDestinationAccountSelected(DestinationAccountViewModel o)
	{
		TransferItem destinationAccountSelected = o.DestinationAccountSelected;
		if (DestinationAccountViewModel.IsValidPocket(destinationAccountSelected.Data, out var _))
		{
			SetDestinationItemAsPocket(destinationAccountSelected);
		}
		else
		{
			SetDestinationItem(destinationAccountSelected);
		}
	}

	private async Task<bool> ValidateTransferDataAsync()
	{
		string titleText = "Error";
		string aceptText = "Aceptar";
		if (string.IsNullOrEmpty(Origin.Identifier))
		{
			await _alertService.ShowAlertAsync(titleText, TextResourceProvider.GetCopy("MGTSAO"), aceptText, null);
			return false;
		}
		if (Origin.Data is Account account)
		{
			bool? flag = await _cardLogicService.GetAndNotifyCardStatusLoadedAsync(account.Token);
			if (!flag.HasValue)
			{
				await _alertService.ShowAlertAsync(TextResourceProvider.GetCopy("MGTDC"), TextResourceProvider.GetCopy("MGSDC"), TextResourceProvider.GetCopy("BNTA"), null);
				return false;
			}
			if (flag.HasValue && !flag.Value)
			{
				return false;
			}
		}
		if (Destination == null || string.IsNullOrEmpty(Destination.Identifier))
		{
			await _alertService.ShowAlertAsync(titleText, TextResourceProvider.GetCopy("MGTSAD"), aceptText, null);
			return false;
		}
		if (Origin.Identifier == Destination.Identifier)
		{
			await _alertService.ShowAlertAsync(titleText, TextResourceProvider.GetCopy("MGTADEO"), aceptText, null);
			return false;
		}
		if (string.IsNullOrEmpty(VerificationType.ToString()))
		{
			await _alertService.ShowAlertAsync(titleText, TextResourceProvider.GetCopy("MGTSVM"), aceptText, null);
			return false;
		}
		if (Amount <= 0m)
		{
			await _alertService.ShowAlertAsync(titleText, TextResourceProvider.GetCopy("MGTVA"), aceptText, null);
			return false;
		}
		if (Amount > GetAvailableBalance(Origin.Identifier))
		{
			await _alertService.ShowAlertAsync(titleText, TextResourceProvider.GetCopy("MGTAI"), aceptText, null);
			return false;
		}
		return true;
	}

	private decimal GetAvailableBalance(string originAccount)
	{
		if (string.IsNullOrEmpty(originAccount))
		{
			return 0m;
		}
		TAccount tAccount = _localDB.GetTable<TAccount>().ToList().Find((TAccount o) => o.AccountNumber == originAccount);
		if (tAccount != null && tAccount.Balance.HasValue)
		{
			return tAccount.Balance.Value;
		}
		return _localDB.GetTable<TPocket>().ToList().Find((TPocket o) => o.Id == originAccount)?.Balance ?? 0m;
	}

	private bool IsOwnC2cTransfer()
	{
		if (_localDB.GetTable<TAccount>().ToList().Any((TAccount a) => a.AccountNumber == Destination.Identifier))
		{
			return true;
		}
		return IsDestinationPocketFromCurrentAccount();
	}

	private bool IsDestinationPocketFromCurrentAccount()
	{
		if (CurrentAccount?.Pockets == null || string.IsNullOrEmpty(Destination?.Identifier))
		{
			return false;
		}
		return CurrentAccount.Pockets.Any((Pocket p) => p.Id == Destination.Identifier);
	}

	private int[] GetSecuritySettingsForTransfer()
	{
		if (!(Origin?.Data is Account account))
		{
			return Array.Empty<int>();
		}
		string text = (IsOwnC2cTransfer() ? account.OwnCardsSecurityIds : account.ThirdPartyCardsSecurityIds);
		return (from s in text.Split('|')
			where !string.IsNullOrEmpty(s)
			select int.Parse(s.Trim())).ToArray();
	}

	private void SetOriginAccountItem(Account account)
	{
		CurrencyCode = account.CurrencyCode;
		OnPropertyChanged("CurrencyCode");
		Origin = new TransferItem
		{
			Text = account.Alias,
			Detail = "Cuenta origen " + account.AccountNumber,
			ImageRight = "ChevronRight",
			CustomDataTemplate = 1,
			Command = AttachCommandOriginAccountAsync(),
			Data = account,
			Identifier = account.AccountNumber,
			Alias = account.Alias,
			CurrencyCode = account.CurrencyCode,
			ItemType = TransferItemType.Account
		};
		if (CurrentAccount?.CurrentPocket != null)
		{
			SetOriginAccountItemAsPocket();
		}
	}

	private void SetOriginAccountItemAsPocket()
	{
		Origin.Text = CurrentAccount?.CurrentPocket?.Description;
		Origin.Detail = TextResourceProvider.GetCopy("LBL_ORIGIN") + " " + TextResourceProvider.GetCopy("LBL_POCKET");
		Origin.Data = CurrentAccount?.CurrentPocket;
		Origin.Identifier = CurrentAccount?.CurrentPocket?.Id.ToString();
		Origin.Alias = CurrentAccount?.CurrentPocket?.Description;
		Origin.CurrencyCode = CurrentAccount?.CurrentPocket?.CurrencyCode;
		Origin.ItemType = TransferItemType.Pocket;
	}

	private void SetDestinationItem(TransferItem selectedItem)
	{
		if (selectedItem == null)
		{
			Destination.Text = TextResourceProvider.GetCopy("LBL_DESTINATION");
			Destination.Detail = TextResourceProvider.GetCopy("MGTSA");
			Destination.ImageRight = "ChevronRight";
			Destination.CustomDataTemplate = 1;
			Destination.Command = AttachCommandDestinationAccountAsync();
		}
		else
		{
			Destination.Text = selectedItem.Text;
			Destination.Detail = "Cuenta destino " + selectedItem.Identifier;
			Destination.ImageRight = "ChevronRight";
			Destination.CustomDataTemplate = 1;
			Destination.Command = AttachCommandDestinationAccountAsync();
			Destination.Data = selectedItem.Data;
			Destination.Identifier = selectedItem.Identifier;
			Destination.Alias = selectedItem.Alias;
			SelectedDestinationAccountData = selectedItem.Data as Colibri.App.Models.Transfer.DestinationAccount;
		}
		Destination.ItemType = TransferItemType.Account;
	}

	private void SetDestinationItemAsPocket(TransferItem selectedItem)
	{
		SetDestinationItem(selectedItem);
		Destination.Text = selectedItem.Alias;
		Destination.Detail = TextResourceProvider.GetCopy("LBL_DESTINATION") + " " + TextResourceProvider.GetCopy("LBL_POCKET");
		Destination.ItemType = TransferItemType.Pocket;
	}

	private static async Task ValidCardStatusAsync(Account account)
	{
		if (!account.CardOpStatus.CardStatus.HasValue)
		{
			ICardLogicService service = ServiceLocator.GetService<ICardLogicService>();
			await service.GetCardOpStatusAsync(new GetCardRequest
			{
				TokenCard = account.Token
			});
		}
	}
}
