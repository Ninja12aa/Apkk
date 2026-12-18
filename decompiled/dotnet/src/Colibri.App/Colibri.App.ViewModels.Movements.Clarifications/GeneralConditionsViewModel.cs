using System;
using System.CodeDom.Compiler;
using System.Collections.Generic;
using System.Diagnostics.CodeAnalysis;
using System.Threading.Tasks;
using System.Windows.Input;
using Colibri.App.Data;
using Colibri.App.Features.Movements.Clarifications;
using Colibri.App.Helpers;
using Colibri.App.Models.Clarifications;
using Colibri.App.Models.Home;
using Colibri.Models.Enums;
using CommunityToolkit.Mvvm.ComponentModel;
using CommunityToolkit.Mvvm.ComponentModel.__Internals;
using CommunityToolkit.Mvvm.Input;
using Microsoft.Maui.Controls;

namespace Colibri.App.ViewModels.Movements.Clarifications;

public class GeneralConditionsViewModel(LocalDbService localDB) : BaseViewModel
{
	private readonly LocalDbService _localDb = localDB;

	[ObservableProperty]
	private Clarification clarificationData;

	[ObservableProperty]
	private bool isClarification;

	[ObservableProperty]
	private string titleDescription;

	public IAsyncRelayCommand CancelCommand => new AsyncRelayCommand(async () =>
	{
		ChangeCanExecuteCommand(canExecute: false, CancelCommand);
		await BaseViewModel.OnBackPagePressedCommandAsync();
		ChangeCanExecuteCommand(canExecute: true, CancelCommand);
	}, () => CanExecuteCommand);

	public IAsyncRelayCommand NavigateToTermsCommand => new AsyncRelayCommand(async () =>
	{
		ChangeCanExecuteCommand(canExecute: false, NavigateToTermsCommand);
		string settingApp = _localDb.GetSettingApp(GetAppSettings.TyC.ToString());
		if (!string.IsNullOrEmpty(settingApp))
		{
			await _browserService.OpenUrlInExternalBrowserAsync(settingApp);
		}
		ChangeCanExecuteCommand(canExecute: true, NavigateToTermsCommand);
	}, () => CanExecuteCommand);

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

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public Clarification ClarificationData
	{
		get
		{
			return clarificationData;
		}
		[MemberNotNull("clarificationData")]
		set
		{
			if (!EqualityComparer<Clarification>.Default.Equals(clarificationData, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.ClarificationData);
				clarificationData = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.ClarificationData);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public bool IsClarification
	{
		get
		{
			return isClarification;
		}
		set
		{
			if (!EqualityComparer<bool>.Default.Equals(isClarification, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.IsClarification);
				isClarification = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.IsClarification);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public string TitleDescription
	{
		get
		{
			return titleDescription;
		}
		[MemberNotNull("titleDescription")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(titleDescription, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.TitleDescription);
				titleDescription = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.TitleDescription);
			}
		}
	}

	public void LoadInitialData(Clarification clarification, Account account)
	{
		Navigation = NavigationProvider.GetNavigation();
		ClarificationData = clarification;
		CurrentAccount = account;
		IsClarification = ClarificationData.ClarificationType != TypeOfClarification.ExpenseVerification;
		TitleDescription = ((!IsClarification) ? TextResourceProvider.GetCopy("LBL_TL_EVCG") : TextResourceProvider.GetCopy("LBTOC"));
		OnPropertyChanged("ClarificationData");
		OnPropertyChanged("IsClarification");
		OnPropertyChanged("TitleDescription");
	}

	private async Task OnContinueConditionsAsync()
	{
		if (ClarificationData.ClarificationType == TypeOfClarification.ExpenseVerification)
		{
			await GoToExpenseVerificationPageAsync();
		}
		else
		{
			await GoToClarificationPageAsync();
		}
	}

	private async Task GoToClarificationPageAsync()
	{
		ClarificationDetail service = ServiceLocator.GetService<ClarificationDetail>();
		service.LoadInitialData(ClarificationData, CurrentAccount);
		await Navigation.PushAsync(service);
	}

	private async Task GoToExpenseVerificationPageAsync()
	{
		await Shell.Current.GoToAsync("ExpenseVerificationPage", new Dictionary<string, object>
		{
			{ "Account", CurrentAccount },
			{ "Movement", ClarificationData.Movement }
		});
	}
}
