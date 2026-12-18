using System;
using System.CodeDom.Compiler;
using System.Collections.Generic;
using System.Diagnostics.CodeAnalysis;
using System.Linq;
using System.Threading.Tasks;
using System.Windows.Input;
using Colibri.App.Data;
using Colibri.App.Helpers;
using Colibri.App.Models.Controls;
using Colibri.App.Models.DataBase;
using Colibri.App.Models.Home;
using Colibri.App.Models.Transfer;
using Colibri.App.Services.Contracts;
using Colibri.ClientRest;
using Colibri.Models.Enums;
using CommunityToolkit.Mvvm.ComponentModel;
using CommunityToolkit.Mvvm.ComponentModel.__Internals;
using CommunityToolkit.Mvvm.Input;
using CommunityToolkit.Mvvm.Messaging;
using Microsoft.Maui.Controls;

namespace Colibri.App.ViewModels.Home.Transfer;

public class DestinationAccountViewModel : BaseViewModel
{
	private ITransferC2CLogicService _transferC2cLogicService;

	[ObservableProperty]
	private string account;

	[ObservableProperty]
	private string nickName;

	[ObservableProperty]
	private bool saveAccount;

	[ObservableProperty]
	private bool allowAddAccount;

	[ObservableProperty]
	private IEnumerable<TransferItem> recipents = Array.Empty<TransferItem>();

	public TransferItem DestinationAccountSelected { get; set; }

	public DestinationAccount DestinationAccountAdded { get; set; }

	public IAsyncRelayCommand ContinueCommand => new AsyncRelayCommand(async () =>
	{
		ChangeCanExecuteCommand(canExecute: false, ContinueCommand);
		await ContinueAsync();
		ChangeCanExecuteCommand(canExecute: true, ContinueCommand);
	}, () => CanExecuteCommand);

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public string Account
	{
		get
		{
			return account;
		}
		[MemberNotNull("account")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(account, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.Account);
				account = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.Account);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public string NickName
	{
		get
		{
			return nickName;
		}
		[MemberNotNull("nickName")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(nickName, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.NickName);
				nickName = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.NickName);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public bool SaveAccount
	{
		get
		{
			return saveAccount;
		}
		set
		{
			if (!EqualityComparer<bool>.Default.Equals(saveAccount, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.SaveAccount);
				saveAccount = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.SaveAccount);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public bool AllowAddAccount
	{
		get
		{
			return allowAddAccount;
		}
		set
		{
			if (!EqualityComparer<bool>.Default.Equals(allowAddAccount, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.AllowAddAccount);
				allowAddAccount = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.AllowAddAccount);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public IEnumerable<TransferItem> Recipents
	{
		get
		{
			return recipents;
		}
		[MemberNotNull("recipents")]
		set
		{
			if (!EqualityComparer<IEnumerable<TransferItem>>.Default.Equals(recipents, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.Recipents);
				recipents = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.Recipents);
			}
		}
	}

	public DestinationAccountViewModel(LocalDbService localDB, ITransferC2CLogicService transferC2CLogicService)
	{
		_localDB = localDB;
		_transferC2cLogicService = transferC2CLogicService;
	}

	public ICommand AttachCommandDestinationAccountSelectedAsync()
	{
		return new Command(async (object e) =>
		{
			try
			{
				ChangeCanExecuteCommand(canExecute: false, AttachCommandDestinationAccountSelectedAsync());
				_loadingService.ShowLoading();
				TransferItem transferItem = (TransferItem)e;
				if (transferItem != null)
				{
					DestinationAccountSelected = transferItem;
					WeakReferenceMessenger.Default.Send(this);
					await BaseViewModel.OnBackPagePressedCommandAsync();
				}
			}
			catch (Exception exception)
			{
				_logService.LogError("AttachCommandDestinationAccountSelectedAsync", exception);
			}
			finally
			{
				_loadingService.HideLoading();
				ChangeCanExecuteCommand(canExecute: true, AttachCommandDestinationAccountSelectedAsync());
			}
		}, (object e) => CanExecuteCommand);
	}

	public async Task LoadInitialDataAsync(Account account = null)
	{
		CurrentAccount = account;
		AllowAddAccount = !IsPocketSelected();
		LoadUserAccountsAsDestinationData();
		GetDestinationAccountsByUserAsync();
	}

	public static bool IsValidAccount(object data, out DestinationAccount account)
	{
		account = data as DestinationAccount;
		return account != null;
	}

	public static bool IsValidPocket(object data, out Pocket pocket)
	{
		pocket = data as Pocket;
		return pocket != null;
	}

	private bool ValidateDestinationAccount()
	{
		if (string.IsNullOrEmpty(Account))
		{
			return false;
		}
		if (Account.Length < 9)
		{
			return false;
		}
		if (string.IsNullOrEmpty(NickName))
		{
			return false;
		}
		return true;
	}

	private bool ValidateExistingAccount()
	{
		if (Recipents == null)
		{
			return false;
		}
		bool result = false;
		foreach (TransferItem recipent in Recipents)
		{
			if (recipent?.Data is DestinationAccount)
			{
				DestinationAccount destinationAccount = (DestinationAccount)(recipent?.Data);
				if (!string.IsNullOrEmpty(destinationAccount?.Account) && destinationAccount.Account.Equals(Account))
				{
					result = true;
					break;
				}
			}
		}
		return result;
	}

	private async Task ContinueAsync()
	{
		if (!ValidateDestinationAccount() || (SaveAccount && !ValidateDestinationAccount()))
		{
			await _alertService.ShowAlertAsync(TextResourceProvider.GetCopy("MGTE"), TextResourceProvider.GetCopy("MGTAAN"), TextResourceProvider.GetCopy("BNTA"), null);
			return;
		}
		if (!ValidateExistingAccount())
		{
			try
			{
				_loadingService.ShowLoading();
				DestinationAccountSelected = new TransferItem
				{
					Text = NickName,
					Detail = "Cuenta " + Account,
					Data = new DestinationAccount
					{
						Account = Account,
						NickName = NickName,
						SaveAccount = SaveAccount
					},
					Identifier = Account,
					Alias = NickName
				};
				WeakReferenceMessenger.Default.Send(this);
				await BaseViewModel.OnBackPagePressedCommandAsync();
				return;
			}
			catch (Exception exception)
			{
				_logService.LogError("ContinueAsync", exception);
				ChangeCanExecuteCommand(canExecute: true, ContinueCommand);
				return;
			}
			finally
			{
				_loadingService.HideLoading();
			}
		}
		await _alertService.ShowAlertAsync(TextResourceProvider.GetCopy("MGTW"), TextResourceProvider.GetCopy("MGTAED"), TextResourceProvider.GetCopy("BNTA"), null);
	}

	private async Task GetDestinationAccountsByUserAsync()
	{
		if (CurrentAccount != null && IsPocketSelected())
		{
			return;
		}
		List<TransferItem> itemSource = new List<TransferItem>();
		GetUserTransferResponseListColibriResponse getUserTransferResponseListColibriResponse = await _transferC2cLogicService.GetDestinationAccountsByUserAsync();
		if (getUserTransferResponseListColibriResponse.Success)
		{
			_localDB.GetSettingApp(GetAppSettings.UrlRepository.ToString());
			string imageLeft = CardImageUrlBuilder.GenerateUrl(null, null, null, "png", isSmall: true);
			List<TAccount> list = _localDB.GetTable<TAccount>().ToList();
			foreach (GetUserTransferResponse d in getUserTransferResponseListColibriResponse.Data)
			{
				if (!list.Exists((TAccount o) => o.AccountNumber == d.DestinationAccountNumber))
				{
					TransferItem item = new TransferItem
					{
						Text = d.Alias,
						Detail = "Cuenta " + d.DestinationAccountNumber,
						Command = AttachCommandDestinationAccountSelectedAsync(),
						ImageLeft = imageLeft,
						Data = new DestinationAccount
						{
							Account = d.DestinationAccountNumber,
							NickName = d.Alias
						},
						Identifier = d.DestinationAccountNumber,
						Alias = d.Alias
					};
					itemSource.Add(item);
				}
			}
			Recipents = Recipents.Concat(itemSource);
			OnPropertyChanged("Recipents");
		}
		else
		{
			await _alertService.ShowAlertAsync(TextResourceProvider.GetCopy("MGTS"), TextResourceProvider.GetCopy("MGTERAD"), TextResourceProvider.GetCopy("BNTA"), null);
		}
	}

	private void LoadUserAccountsAsDestinationData()
	{
		List<TAccount> list = _localDB.GetTable<TAccount>().ToList();
		if (list.Count == 0)
		{
			return;
		}
		List<TransferItem> list2 = new List<TransferItem>();
		Account account = CurrentAccount;
		if (account != null && account.Pockets?.Count > 0)
		{
			list2.AddRange(AddAccountPocketsAsDestinationData());
		}
		foreach (TAccount item2 in list)
		{
			if (item2.CanC2COut != 0 && CurrentAccount != null && (IsPocketSelected() || !(item2.AccountNumber == CurrentAccount.AccountNumber)) && (!IsPocketSelected() || !(item2.AccountNumber != CurrentAccount.AccountNumber)))
			{
				TransferItem item = new TransferItem
				{
					Text = item2.Alias,
					Detail = "Cuenta " + item2.AccountNumber,
					ImageLeft = item2.ImageCardSmall,
					Command = AttachCommandDestinationAccountSelectedAsync(),
					Badge = new BadgeItem
					{
						Text = TextResourceProvider.GetCopy("MGTMC"),
						IsVisible = true
					},
					Data = new DestinationAccount
					{
						Account = item2.AccountNumber,
						NickName = item2.Alias
					},
					Identifier = item2.AccountNumber,
					Alias = item2.Alias
				};
				if (IsPocketSelected())
				{
					list2.Add(item);
					break;
				}
				list2.Add(item);
			}
		}
		Recipents = list2;
		OnPropertyChanged("Recipents");
	}

	private List<TransferItem> AddAccountPocketsAsDestinationData()
	{
		List<TransferItem> list = new List<TransferItem>();
		if (CurrentAccount?.Pockets == null || CurrentAccount.Pockets.Count == 0)
		{
			return list;
		}
		foreach (Pocket pocket in CurrentAccount.Pockets)
		{
			if (!IsPocketSelected() || !(pocket.Id == CurrentAccount.CurrentPocket.Id))
			{
				TransferItem item = new TransferItem
				{
					Text = pocket.Description,
					Detail = (TextResourceProvider.GetCopy("LBL_POCKET") ?? ""),
					ImageLeft = pocket.ImagePocketSmall,
					Command = AttachCommandDestinationAccountSelectedAsync(),
					Badge = new BadgeItem
					{
						Text = TextResourceProvider.GetCopy("LBL_POCKET"),
						IsVisible = true
					},
					Data = pocket,
					Identifier = pocket.Id.ToString(),
					Alias = pocket.Description
				};
				list.Add(item);
			}
		}
		return list;
	}

	private bool IsPocketSelected()
	{
		return CurrentAccount?.CurrentPocket != null;
	}
}
