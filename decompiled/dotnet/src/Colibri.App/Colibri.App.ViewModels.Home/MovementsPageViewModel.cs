using System;
using System.CodeDom.Compiler;
using System.Collections.Generic;
using System.Collections.ObjectModel;
using System.Diagnostics.CodeAnalysis;
using System.Linq;
using System.Runtime.CompilerServices;
using System.Threading.Tasks;
using System.Timers;
using System.Windows.Input;
using Colibri.App.Features.Movements.Clarifications;
using Colibri.App.Helpers;
using Colibri.App.Models.Clarifications;
using Colibri.App.Models.Controls;
using Colibri.App.Models.DataBase;
using Colibri.App.Models.Home;
using Colibri.App.Services.Contracts;
using Colibri.Models.Enums;
using CommunityToolkit.Maui.Core;
using CommunityToolkit.Mvvm.ComponentModel;
using CommunityToolkit.Mvvm.ComponentModel.__Internals;
using CommunityToolkit.Mvvm.Input;
using CommunityToolkit.Mvvm.Messaging;
using Microsoft.Maui.ApplicationModel;
using Microsoft.Maui.Controls;

namespace Colibri.App.ViewModels.Home;

public class MovementsPageViewModel : BaseViewModel
{
	private Timer _currentMovementsTimer;

	private Timer _lastMovementsTimer;

	private DateTime _finalDate;

	private DateTime _initialDate;

	private int _monthCounter;

	private readonly string _notAvailableMsg = TextResourceProvider.GetCopy("MGTNA");

	private const string ShowAllMovementsFilterKey = "all";

	private List<MovementsGroup> _allMovements = new List<MovementsGroup>();

	private List<MovementsGroup> _collectionCurrentMovements;

	private List<MovementsGroup> _collectionLastMovements;

	[ObservableProperty]
	private bool moreMovementsEnabled;

	[ObservableProperty]
	private ObservableCollection<CategoryItem> categories = new ObservableCollection<CategoryItem>();

	[ObservableProperty]
	private ObservableCollection<MovementsGroup> filteredMovements = new ObservableCollection<MovementsGroup>();

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.RelayCommandGenerator", "8.4.0.0")]
	private RelayCommand<CategoryItem>? selectCategoryCommand;

	private List<MovementsGroup> AllMovements
	{
		get
		{
			return _allMovements;
		}
		set
		{
			_allMovements = value;
			FilterMovements();
		}
	}

	private List<MovementsGroup> CollectionCurrentMovements
	{
		get
		{
			return _collectionCurrentMovements;
		}
		set
		{
			_collectionCurrentMovements = value;
			AllMovements = value.Concat(AllMovements).ToList();
		}
	}

	private List<MovementsGroup> CollectionLastMovements
	{
		get
		{
			return _collectionLastMovements;
		}
		set
		{
			_collectionLastMovements = value;
			AllMovements = AllMovements.Concat(value).ToList();
		}
	}

	public IAsyncRelayCommand MoreMovementsCommand => new AsyncRelayCommand(async () =>
	{
		if (_monthCounter > 2)
		{
			MoreMovementsEnabled = false;
			await ShowMovementMessageInToastAsync(TextResourceProvider.GetCopy("MGTSMM"));
			return;
		}
		try
		{
			ChangeCanExecuteCommand(canExecute: false, MoreMovementsCommand);
			await GetMoreMovementsAsync();
		}
		catch (Exception exception)
		{
			_logService.LogError("MoreMovementsCommand", exception);
		}
		finally
		{
			ChangeCanExecuteCommand(canExecute: true, MoreMovementsCommand);
		}
	}, () => CanExecuteCommand);

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public bool MoreMovementsEnabled
	{
		get
		{
			return moreMovementsEnabled;
		}
		set
		{
			if (!EqualityComparer<bool>.Default.Equals(moreMovementsEnabled, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.MoreMovementsEnabled);
				moreMovementsEnabled = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.MoreMovementsEnabled);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public ObservableCollection<CategoryItem> Categories
	{
		get
		{
			return categories;
		}
		[MemberNotNull("categories")]
		set
		{
			if (!EqualityComparer<ObservableCollection<CategoryItem>>.Default.Equals(categories, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.Categories);
				categories = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.Categories);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public ObservableCollection<MovementsGroup> FilteredMovements
	{
		get
		{
			return filteredMovements;
		}
		[MemberNotNull("filteredMovements")]
		set
		{
			if (!EqualityComparer<ObservableCollection<MovementsGroup>>.Default.Equals(filteredMovements, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.FilteredMovements);
				filteredMovements = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.FilteredMovements);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.RelayCommandGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public IRelayCommand<CategoryItem> SelectCategoryCommand => selectCategoryCommand ?? (selectCategoryCommand = new RelayCommand<CategoryItem>(SelectCategory));

	public MovementsPageViewModel(IMovementLogicService movementLogicServices, IClarificationService clarificationService)
	{
		Navigation = NavigationProvider.GetNavigation();
		_movementsLogicServices = movementLogicServices;
		_clarificationService = clarificationService;
		_monthCounter = 1;
		ConfigureTimers();
	}

	public ICommand MovementTappedCommand()
	{
		return new Command<Movement>(async (Movement e) =>
		{
			if (!e.AllowsClarification)
			{
				return;
			}
			try
			{
				ChangeCanExecuteCommand(canExecute: false, MoreMovementsCommand);
				_loadingService.ShowLoading();
				if (!e.AllowsClarification || !e.IsMovementOfTheDay)
				{
					await OnMovementTappedAsync(e);
				}
				else
				{
					_loadingService.HideLoading();
					await _alertService.ShowAlertAsync(TextResourceProvider.GetCopy("MGTW"), TextResourceProvider.GetCopy("LBL_ALRT_CNTMOV"), TextResourceProvider.GetCopy("BNTA"), null);
				}
			}
			catch (Exception exception)
			{
				_logService.LogError("MoreMovementsCommand", exception);
			}
			finally
			{
				_logService.LogInformation("MoreMovementsCommand", "Proceso finalizado - Finally");
				_loadingService.HideLoading();
				ChangeCanExecuteCommand(canExecute: true, MoreMovementsCommand);
			}
		}, (Movement e) => CanExecuteCommand);
	}

	public async Task LoadInitialDataAsync(Account account)
	{
		try
		{
			CurrentAccount = account;
			Task task = LoadCurrentDataAsync();
			Task task2 = LoadLastMonthDataAsync();
			InlineArray2<Task> buffer = default;
			buffer[0] = task;
			buffer[1] = task2;
			await Task.WhenAll(buffer);
			GetMovementsFilters();
		}
		catch (Exception exception)
		{
			_logService.LogError("LoadInitialDataAsync", exception);
		}
		finally
		{
			_logService.LogInformation("LoadInitialDataAsync", "Proceso finalizado");
		}
	}

	private void ConfigureTimers()
	{
		_currentMovementsTimer = new Timer
		{
			AutoReset = false,
			Interval = 10000.0
		};
		_currentMovementsTimer.Elapsed += TimeWaitingProcessAsync;
		_lastMovementsTimer = new Timer
		{
			AutoReset = false,
			Interval = 10000.0
		};
		_lastMovementsTimer.Elapsed += TimeWaitingProcessLastMonthAsync;
	}

	private void StopCurrentMovementsTimer()
	{
		_currentMovementsTimer.Stop();
		_currentMovementsTimer.Dispose();
	}

	private void StopLastMovementsTimer()
	{
		_lastMovementsTimer.Stop();
		_lastMovementsTimer.Dispose();
	}

	private void UnregisterRecipients(bool isCurrent)
	{
		if (isCurrent)
		{
			if (WeakReferenceMessenger.Default.IsRegistered<CurrentMovements>(this))
			{
				WeakReferenceMessenger.Default.Unregister<CurrentMovements>(this);
			}
		}
		else if (WeakReferenceMessenger.Default.IsRegistered<MoreMovements>(this))
		{
			WeakReferenceMessenger.Default.Unregister<MoreMovements>(this);
		}
	}

	private async void HandleCurrentMovementsChangedAsync(object recipient, CurrentMovements message)
	{
		_ = 1;
		try
		{
			if (!string.IsNullOrEmpty(message.Error))
			{
				StopCurrentMovementsTimer();
				UnregisterRecipients(isCurrent: true);
				await ShowMovementMessageInToastAsync(message.Error);
			}
			else
			{
				StopCurrentMovementsTimer();
				UnregisterRecipients(isCurrent: true);
				CollectionCurrentMovements = GroupedMovementsByDate(message.CurrentMovementsList);
			}
		}
		catch (Exception exception)
		{
			_logService.LogError("HandleCurrentMovementsChangedAsync", exception);
			_loadingService.HideLoading();
			await ShowMovementMessageInToastAsync(_notAvailableMsg);
		}
		finally
		{
			_loadingService.HideLoading();
		}
	}

	private async void HandleMovementsThirtyDaysLastChangedAsync(object recipient, MoreMovements message)
	{
		_ = 1;
		try
		{
			if (!string.IsNullOrEmpty(message.Error))
			{
				StopLastMovementsTimer();
				string message2 = ((_monthCounter <= 2) ? message.Error : TextResourceProvider.GetCopy("MGTSMM"));
				UnregisterRecipients(isCurrent: false);
				await ShowMovementMessageInToastAsync(message2);
			}
			else
			{
				StopLastMovementsTimer();
				UnregisterRecipients(isCurrent: false);
				CollectionLastMovements = GroupedMovementsByDate(message.MoreMovementsList);
			}
		}
		catch (Exception exception)
		{
			_logService.LogError("HandleMovementsThirtyDaysLastChangedAsync", exception);
			_loadingService.HideLoading();
			await ShowMovementMessageInToastAsync(_notAvailableMsg);
		}
		finally
		{
			_loadingService.HideLoading();
			MoreMovementsEnabled = _monthCounter <= 2;
			OnPropertyChanged("MoreMovementsEnabled");
		}
	}

	private List<MovementsGroup> GroupedMovementsByDate(List<Movement> movements)
	{
		movements.ForEach((Movement o) =>
		{
			o.SelectedMovementCommand = MovementTappedCommand();
		});
		return (from m in movements
			group m by m.Date into mg
			select new MovementsGroup(mg.Key, mg.ToList())).ToList();
	}

	private async void TimeWaitingProcessAsync(object sender, ElapsedEventArgs e)
	{
		if (CollectionCurrentMovements != null && CollectionCurrentMovements.Count > 0)
		{
			StopCurrentMovementsTimer();
			return;
		}
		StopCurrentMovementsTimer();
		await ShowMovementMessageInToastAsync(_notAvailableMsg);
	}

	private async void TimeWaitingProcessLastMonthAsync(object sender, ElapsedEventArgs e)
	{
		if (CollectionLastMovements != null && CollectionLastMovements.Count > 0)
		{
			StopLastMovementsTimer();
			return;
		}
		StopLastMovementsTimer();
		await ShowMovementMessageInToastAsync(_notAvailableMsg);
	}

	private async Task ShowMovementMessageInToastAsync(string message)
	{
		if (MainThread.IsMainThread)
		{
			await _alertService.ShowToastAsync(message, ToastDuration.Long);
			return;
		}
		MainThread.BeginInvokeOnMainThread(async () =>
		{
			await _alertService.ShowToastAsync(message, ToastDuration.Long);
		});
	}

	private async Task LoadCurrentDataAsync()
	{
		try
		{
			_currentMovementsTimer.Start();
			UnregisterRecipients(isCurrent: true);
			WeakReferenceMessenger.Default.Register<CurrentMovements>(this, HandleCurrentMovementsChangedAsync);
			if (!(await _movementsLogicServices.GetMovementsCurrentDayAsync(CurrentAccount)))
			{
				StopCurrentMovementsTimer();
				await ShowMovementMessageInToastAsync(_notAvailableMsg);
			}
		}
		catch (Exception exception)
		{
			_logService.LogError("LoadCurrentDataAsync", exception);
			StopCurrentMovementsTimer();
			await ShowMovementMessageInToastAsync(_notAvailableMsg);
		}
	}

	private async Task LoadLastMonthDataAsync()
	{
		try
		{
			_lastMovementsTimer.Start();
			UnregisterRecipients(isCurrent: false);
			WeakReferenceMessenger.Default.Register<MoreMovements>(this, HandleMovementsThirtyDaysLastChangedAsync);
			_finalDate = DateTime.Now.AddDays(-1.0);
			_initialDate = _finalDate.AddDays(-30.0);
			if (!(await _movementsLogicServices.GetMovementsAsync(CurrentAccount, _initialDate, _finalDate)))
			{
				StopLastMovementsTimer();
				await ShowMovementMessageInToastAsync(_notAvailableMsg);
			}
			_monthCounter++;
		}
		catch (Exception exception)
		{
			_logService.LogError("LoadLastMonthDataAsync", exception);
			StopLastMovementsTimer();
			await ShowMovementMessageInToastAsync(_notAvailableMsg);
		}
	}

	private async Task GetMoreMovementsAsync()
	{
		_ = 2;
		try
		{
			_loadingService.ShowLoading();
			ConfigureTimers();
			_lastMovementsTimer.Start();
			UnregisterRecipients(isCurrent: false);
			WeakReferenceMessenger.Default.Register<MoreMovements>(this, HandleMovementsThirtyDaysLastChangedAsync);
			if (_monthCounter == 2)
			{
				_finalDate = _initialDate.AddDays(-1.0);
				_initialDate = _finalDate.AddDays(-60.0);
			}
			if (!(await _movementsLogicServices.GetMovementsAsync(CurrentAccount, _initialDate, _finalDate)))
			{
				StopLastMovementsTimer();
				await ShowMovementMessageInToastAsync(_notAvailableMsg);
			}
			_monthCounter++;
			MoreMovementsEnabled = _monthCounter <= 2;
			_loadingService.HideLoading();
		}
		catch (Exception exception)
		{
			_logService.LogError("GetMoreMovementsAsync", exception);
			StopLastMovementsTimer();
			_loadingService.HideLoading();
			await ShowMovementMessageInToastAsync(_notAvailableMsg);
		}
		finally
		{
			_loadingService.HideLoading();
		}
	}

	private async Task OnMovementTappedAsync(Movement movement)
	{
		await _clarificationService.GetAndSaveActionsToMovementAsync();
		var (movementActionType, text) = _clarificationService.ValidateExistingFolioAsync(movement);
		if (!movementActionType.HasValue || string.IsNullOrEmpty(text) || (movementActionType != MovementActionType.Clarification && movementActionType != MovementActionType.Expense))
		{
			await GoToMovementActionsAsync(available: true, movement);
			return;
		}
		Clarification clarification = new Clarification
		{
			Folio = text,
			Movement = movement
		};
		if (movementActionType == MovementActionType.Clarification)
		{
			TClarificationType tClarificationType = _localDB.GetTable<TClarificationType>().ToList().Find((TClarificationType o) => o.ClarificationTypeId == movement.ClarificationTypeId);
			clarification.ClarificationType = (TypeOfClarification)tClarificationType.IdType;
		}
		else if (movementActionType == MovementActionType.Expense)
		{
			clarification.ClarificationType = TypeOfClarification.ExpenseVerification;
		}
		await ShowClarificationDataAsync(clarification);
	}

	private async Task ShowClarificationDataAsync(Clarification clarification)
	{
		ClarificationResult page = ServiceLocator.GetService<ClarificationResult>();
		await page.LoadInitialDataAsync(new Clarification
		{
			ClarificationType = clarification.ClarificationType,
			Folio = clarification.Folio,
			Movement = clarification.Movement,
			Account = CurrentAccount
		}, success: true, backBntIsAllowed: true);
		await Navigation.PushAsync(page);
	}

	private async Task ShowClarificationsTypeOptionsAsync(Movement movement)
	{
		List<Movement> movements = AllMovements.SelectMany((MovementsGroup group) => group).ToList();
		TypeClarification service = ServiceLocator.GetService<TypeClarification>();
		service.LoadInitialData(movement, CurrentAccount, movements);
		await Navigation.PushAsync(service);
	}

	private async Task GoToMovementActionsAsync(bool available, Movement movement)
	{
		if (available)
		{
			await ShowClarificationsTypeOptionsAsync(movement);
		}
		else
		{
			await _alertService.ShowAlertAsync(_notAvailableMsg, TextResourceProvider.GetCopy("BNTA"), null);
		}
	}

	private void GetMovementsFilters()
	{
		try
		{
			Categories.Clear();
			Categories.Add(new CategoryItem
			{
				Description = (TextResourceProvider.GetCopy("LBL_NPKT") ?? "Cuenta principal"),
				Key = "all",
				IsSelected = true
			});
			ObservableCollection<Pocket> observableCollection = CurrentAccount?.Pockets;
			if (observableCollection != null && observableCollection.Any())
			{
				foreach (Pocket item in observableCollection.OrderBy((Pocket x) => x.Description))
				{
					Categories.Add(new CategoryItem
					{
						Description = item.Description,
						Key = item.Id.ToString(),
						IsSelected = false
					});
				}
				if (CurrentAccount?.CurrentPocket != null)
				{
					Categories.FirstOrDefault((CategoryItem c) => c.Key == "all").IsSelected = false;
					Categories.FirstOrDefault((CategoryItem c) => c.Key == CurrentAccount.CurrentPocket.Id.ToString()).IsSelected = true;
				}
			}
			FilterMovements();
			OnPropertyChanged("Categories");
		}
		catch (Exception exception)
		{
			_logService.LogError("GetMovementsFilters", exception);
		}
	}

	[RelayCommand]
	private void SelectCategory(CategoryItem item)
	{
		if (item == null)
		{
			return;
		}
		foreach (CategoryItem category in Categories)
		{
			category.IsSelected = item.Key == category.Key;
		}
		FilterMovements(item.Key);
	}

	private void FilterMovements(string filterKey = null)
	{
		if (AllMovements == null || AllMovements.Count == 0)
		{
			return;
		}
		string text = Categories.FirstOrDefault((CategoryItem c) => c.IsSelected)?.Key;
		string effectiveFilterKey = (string.IsNullOrWhiteSpace(filterKey) ? (text ?? "all") : filterKey);
		if (effectiveFilterKey == "all")
		{
			FilteredMovements = ApplyFilterByCategory(AllMovements, (Movement m) => true);
		}
		else
		{
			FilteredMovements = ApplyFilterByCategory(AllMovements, (Movement m) => m.PocketCode == effectiveFilterKey);
		}
		OnPropertyChanged("FilteredMovements");
	}

	private static ObservableCollection<MovementsGroup> ApplyFilterByCategory(IEnumerable<MovementsGroup> source, Func<Movement, bool> predicate)
	{
		IEnumerable<MovementsGroup> enumerable = from g in source
			select new MovementsGroup(g.Date, g.Items.Where(predicate).ToList()) into g
			where g.Items.Any()
			select g;
		return new ObservableCollection<MovementsGroup>(enumerable);
	}
}
