using System;
using System.CodeDom.Compiler;
using System.Collections.Generic;
using System.Collections.ObjectModel;
using System.Diagnostics.CodeAnalysis;
using System.Linq;
using System.Threading.Tasks;
using Colibri.App.Helpers;
using Colibri.App.Messages;
using Colibri.App.Models.Home;
using CommunityToolkit.Mvvm.ComponentModel;
using CommunityToolkit.Mvvm.ComponentModel.__Internals;
using CommunityToolkit.Mvvm.Messaging;
using Microsoft.Maui.Controls;

namespace Colibri.App.ViewModels.Pockets;

public class MyPocketsViewModel : BaseViewModel, IQueryAttributable
{
	[ObservableProperty]
	private ObservableCollection<Pocket> pocketList = new ObservableCollection<Pocket>();

	[ObservableProperty]
	private Account currentAccount;

	private bool _isSelecting;

	private readonly IMessenger _messenger;

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public ObservableCollection<Pocket> PocketList
	{
		get
		{
			return pocketList;
		}
		[MemberNotNull("pocketList")]
		set
		{
			if (!EqualityComparer<ObservableCollection<Pocket>>.Default.Equals(pocketList, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.PocketList);
				pocketList = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.PocketList);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public new Account CurrentAccount
	{
		get
		{
			return currentAccount;
		}
		[MemberNotNull("currentAccount")]
		set
		{
			if (!EqualityComparer<Account>.Default.Equals(currentAccount, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.CurrentAccount);
				currentAccount = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.CurrentAccount);
			}
		}
	}

	public MyPocketsViewModel(IMessenger messenger)
	{
		_messenger = messenger;
		Navigation = NavigationProvider.GetNavigation();
	}

	public void ApplyQueryAttributes(IDictionary<string, object> query)
	{
		if (query.TryGetValue("Account", out var obj) && obj != null)
		{
			CurrentAccount = obj as Account;
			LoadInitialData(CurrentAccount);
		}
	}

	public Task LoadInitialData(Account account)
	{
		PocketList.Clear();
		if (CurrentAccount?.Pockets != null && CurrentAccount.Pockets.Count > 0)
		{
			List<Pocket> list = CurrentAccount.Pockets.Where((Pocket p) => !p.IsMainPocket).ToList();
			foreach (Pocket item in list)
			{
				item.SelectedPocketCommand = new Command<Pocket>(async (Pocket selectedPocket) =>
				{
					await SelectPocketAsync(selectedPocket);
				});
				PocketList.Add(item);
			}
		}
		return Task.CompletedTask;
	}

	private async Task SelectPocketAsync(Pocket selectedPocket)
	{
		if (_isSelecting)
		{
			return;
		}
		try
		{
			try
			{
				_isSelecting = true;
				if (selectedPocket == null)
				{
					goto end_IL_004f;
				}
				if (CurrentAccount?.Pockets != null)
				{
					foreach (Pocket pocket2 in CurrentAccount.Pockets)
					{
						pocket2.IsMainPocket = false;
					}
					Pocket pocket = CurrentAccount.Pockets.FirstOrDefault((Pocket p) => p.Id == selectedPocket.Id);
					if (pocket != null)
					{
						pocket.IsMainPocket = true;
						CurrentAccount.Pockets.Remove(pocket);
						CurrentAccount.Pockets.Insert(0, pocket);
						_messenger.Send(new PocketChangedMessage(pocket));
					}
				}
				await Navigation.PopAsync();
				goto end_IL_0046;
				end_IL_004f:;
			}
			catch (Exception exception)
			{
				_logService.LogError("SelectPocketAsync", exception);
				goto end_IL_0046;
			}
			end_IL_0046:;
		}
		finally
		{
			await Task.Delay(300);
			_isSelecting = false;
		}
	}
}
