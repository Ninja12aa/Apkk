using System;
using System.CodeDom.Compiler;
using System.Collections.Generic;
using System.Diagnostics.CodeAnalysis;
using System.Linq;
using System.Threading.Tasks;
using System.Windows.Input;
using Colibri.App.AppServices.Contracts;
using Colibri.App.Helpers;
using Colibri.App.Messages;
using Colibri.App.Models.Controls;
using Colibri.App.Models.Home;
using CommunityToolkit.Mvvm.ComponentModel;
using CommunityToolkit.Mvvm.ComponentModel.__Internals;
using CommunityToolkit.Mvvm.Messaging;
using Microsoft.Maui.ApplicationModel;
using Microsoft.Maui.Controls;

namespace Colibri.App.ViewModels.Pockets;

public class PocketViewModel : BaseViewModel, IQueryAttributable
{
	[ObservableProperty]
	private IEnumerable<ActionItem> itemSource = Array.Empty<ActionItem>();

	[ObservableProperty]
	private Pocket currentPocket;

	private bool _isNavigating;

	private readonly IMessenger _messenger;

	public ICommand SelectPocketCommand { get; set; }

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public IEnumerable<ActionItem> ItemSource
	{
		get
		{
			return itemSource;
		}
		[MemberNotNull("itemSource")]
		set
		{
			if (!EqualityComparer<IEnumerable<ActionItem>>.Default.Equals(itemSource, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.ItemSource);
				itemSource = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.ItemSource);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public Pocket CurrentPocket
	{
		get
		{
			return currentPocket;
		}
		[MemberNotNull("currentPocket")]
		set
		{
			if (!EqualityComparer<Pocket>.Default.Equals(currentPocket, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.CurrentPocket);
				currentPocket = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.CurrentPocket);
			}
		}
	}

	public PocketViewModel(IAlertService alertService, IMessenger messenger)
	{
		_alertService = alertService;
		_messenger = messenger;
		SelectPocketCommand = new Command(async () =>
		{
			await NavigateToSelectPocketAsync();
		});
		_messenger.Register(this, (object r, PocketChangedMessage m) =>
		{
			MainThread.BeginInvokeOnMainThread(async () =>
			{
				CurrentPocket = null;
				await Task.Delay(50);
				CurrentPocket = m.Value;
				CurrentAccount.CurrentPocket = CurrentPocket;
				OnPropertyChanged("CurrentPocket");
			});
		});
	}

	public void ApplyQueryAttributes(IDictionary<string, object> query)
	{
		if (query.TryGetValue("Account", out var obj) && obj != null)
		{
			CurrentAccount = obj as Account;
			LoadInitialData();
		}
	}

	public void LoadInitialData()
	{
		if (CurrentAccount?.Pockets != null && CurrentAccount.Pockets.Count > 0)
		{
			CurrentPocket = CurrentAccount.Pockets.FirstOrDefault();
			CurrentAccount.CurrentPocket = CurrentPocket;
			ItemSource = GetPocketsActionsList();
			OnPropertyChanged("CurrentPocket");
			OnPropertyChanged("ItemSource");
		}
	}

	private List<ActionItem> GetPocketsActionsList()
	{
		List<ActionItem> list = new List<ActionItem>();
		GetTransferC2COption(list, CurrentAccount.CanC2COut, CurrentAccount.CanC2COut);
		GetMovementsOption(list);
		return list;
	}

	private async Task NavigateToSelectPocketAsync()
	{
		if (_isNavigating)
		{
			return;
		}
		try
		{
			_ = 1;
			try
			{
				_isNavigating = true;
				if (CurrentAccount?.Pockets == null || CurrentAccount.Pockets.Count <= 1)
				{
					await _alertService.ShowAlertAsync(TextResourceProvider.GetCopy("MGTINF"), TextResourceProvider.GetCopy("MGTNMPDS"), TextResourceProvider.GetCopy("BNTA"), null);
					return;
				}
				await Shell.Current.GoToAsync("MyPocketsPage", new Dictionary<string, object> { { "Account", CurrentAccount } });
			}
			catch (Exception exception)
			{
				_logService.LogError("NavigateToSelectPocketAsync", exception);
			}
		}
		finally
		{
			await Task.Delay(500);
			_isNavigating = false;
		}
	}
}
