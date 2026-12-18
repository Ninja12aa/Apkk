using System;
using System.CodeDom.Compiler;
using System.Collections.Generic;
using System.Collections.ObjectModel;
using System.Diagnostics.CodeAnalysis;
using System.Linq;
using System.Runtime.InteropServices;
using System.Threading.Tasks;
using System.Windows.Input;
using Colibri.App.Data;
using Colibri.App.Features.Movements.Clarifications;
using Colibri.App.Helpers;
using Colibri.App.Models.Clarifications;
using Colibri.App.Models.Controls;
using Colibri.App.Models.DataBase;
using Colibri.App.Models.Home;
using Colibri.Models.Enums;
using CommunityToolkit.Mvvm.ComponentModel;
using CommunityToolkit.Mvvm.ComponentModel.__Internals;
using Microsoft.Maui.Controls;

namespace Colibri.App.ViewModels.Movements.Clarifications;

public class TypeClarificationViewModel : BaseViewModel
{
	private Movement _selectedMovement;

	private List<Movement> _allMovements;

	[ObservableProperty]
	private ObservableCollection<MovementActionsGroup> actions = new ObservableCollection<MovementActionsGroup>();

	public ICommand ContinueCommand => new Command(async () =>
	{
		if (IsBusy)
		{
			return;
		}
		try
		{
			IsBusy = true;
			ChangeCanExecuteCommand(canExecute: false, ContinueCommand);
			await OnContinueConditionsAsync();
		}
		catch (Exception exception)
		{
			_logService.LogError("ContinueCommand", exception);
		}
		finally
		{
			ChangeCanExecuteCommand(canExecute: true, ContinueCommand);
			IsBusy = false;
		}
	}, () => CanExecuteCommand && !IsBusy);

	public int SelectedClarificationType { get; set; }

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public ObservableCollection<MovementActionsGroup> Actions
	{
		get
		{
			return actions;
		}
		[MemberNotNull("actions")]
		set
		{
			if (!EqualityComparer<ObservableCollection<MovementActionsGroup>>.Default.Equals(actions, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.Actions);
				actions = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.Actions);
			}
		}
	}

	public TypeClarificationViewModel(LocalDbService localDB)
	{
		_localDB = localDB;
		SelectedClarificationType = 0;
		Navigation = NavigationProvider.GetNavigation();
	}

	public void LoadInitialData(Movement movement, Account account, List<Movement> movements = null)
	{
		_selectedMovement = movement;
		_allMovements = movements ?? new List<Movement>();
		CurrentAccount = account;
		List<TClarificationType> list = _localDB.GetTable<TClarificationType>().ToList();
		if (!string.IsNullOrEmpty(movement.ClarificationTypeAllowed))
		{
			string[] allowedTypes = movement.ClarificationTypeAllowed.Split('|');
			list = list.Where((TClarificationType o) => allowedTypes.Contains(o.ClarificationTypeId.ToString())).ToList();
		}
		var list2 = (from item in list
			where item.IdType != 1431
			select new
			{
				ActionTypeDescription = (item.ActionTypeDescription ?? "Otros"),
				ActionItem = new ActionItem
				{
					Text = item.Description,
					Detail = item.Detail,
					RadioBtnItem = new RadioButtonItem
					{
						Value = ((item.IdType == -1) ? item.IdSubCategory.ToString() : item.IdType.ToString()),
						GroupName = "ClarificationType"
					}
				}
			}).ToList();
		List<MovementActionsGroup> list3 = (from ai in list2
			group ai by ai.ActionTypeDescription into g
			select new MovementActionsGroup(g.Key, g.Select(ai => ai.ActionItem).ToList())).ToList();
		Actions.Clear();
		foreach (MovementActionsGroup item in list3)
		{
			Actions.Add(item);
		}
	}

	private async Task OnContinueConditionsAsync()
	{
		if (!Actions.SelectMany((MovementActionsGroup group) => group).Any((ActionItem o) => o.RadioBtnItem.Value == SelectedClarificationType.ToString()))
		{
			await _alertService.ShowAlertAsync(TextResourceProvider.GetCopy("LBTSCLA"));
		}
		else
		{
			await GoToGeneralConditionsPageAsync();
		}
	}

	private List<Movement> ValidateDuplicateMovements(Movement selectedMovement)
	{
		int num = 1;
		List<Movement> list = new List<Movement>(num);
		CollectionsMarshal.SetCount(list, num);
		CollectionsMarshal.AsSpan(list)[0] = selectedMovement;
		List<Movement> list2 = list;
		foreach (Movement allMovement in _allMovements)
		{
			if (selectedMovement != allMovement && IsDuplicate(selectedMovement, allMovement))
			{
				list2.Add(allMovement);
			}
		}
		return list2;
	}

	private bool IsDuplicate(Movement movement1, Movement movement2)
	{
		bool.TryParse(_configuration["ClarificationConfig:ValidateDuplicateCharge:Balance"], out var result);
		bool.TryParse(_configuration["ClarificationConfig:ValidateDuplicateCharge:Description"], out var result2);
		bool.TryParse(_configuration["ClarificationConfig:ValidateDuplicateCharge:Title"], out var result3);
		bool.TryParse(_configuration["ClarificationConfig:ValidateDuplicateCharge:Date"], out var result4);
		int.TryParse(_configuration["ClarificationConfig:ValidateDuplicateCharge:Hours"], out var result5);
		bool flag = true;
		if (result)
		{
			flag &= Math.Abs(movement1.Balance - movement2.Balance) < 0.01m;
		}
		if (result2)
		{
			flag &= string.Equals(movement1.Description, movement2.Description, StringComparison.OrdinalIgnoreCase);
		}
		if (result3)
		{
			flag &= string.Equals(movement1.Title, movement2.Title, StringComparison.OrdinalIgnoreCase);
		}
		if (result4)
		{
			double num = Math.Abs((movement1.DateTime - movement2.DateTime).TotalHours);
			flag &= num <= (double)result5;
		}
		return flag;
	}

	private async Task GoToGeneralConditionsPageAsync()
	{
		List<Movement> list = ValidateDuplicateMovements(_selectedMovement);
		if (SelectedClarificationType == 223 && list.Count <= 1)
		{
			await BaseViewModel.ShowAlertAsync(TextResourceProvider.GetCopy("LBTMODUP"), "ExclamationCircle");
			return;
		}
		GeneralConditionsPage service = ServiceLocator.GetService<GeneralConditionsPage>();
		service.LoadInitialData(new Clarification
		{
			ClarificationType = (TypeOfClarification)SelectedClarificationType,
			Movement = _selectedMovement,
			DuplicateMovements = list
		}, CurrentAccount);
		await Navigation.PushAsync(service);
	}
}
