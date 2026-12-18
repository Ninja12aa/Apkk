using System;
using System.CodeDom.Compiler;
using System.Collections.Generic;
using System.Diagnostics.CodeAnalysis;
using System.Threading.Tasks;
using System.Windows.Input;
using Colibri.App.AppServices.Contracts;
using Colibri.App.AppServices.Managers;
using Colibri.App.Data;
using Colibri.App.Models.Enums.Analytics;
using Colibri.App.Services.Contracts;
using Colibri.Models.Enums;
using CommunityToolkit.Mvvm.ComponentModel;
using CommunityToolkit.Mvvm.ComponentModel.__Internals;
using Microsoft.Maui.Controls;

namespace Colibri.App.ViewModels.Home;

public class MenuPageViewModel : BaseViewModel
{
	private readonly ILoginService _loginService;

	[ObservableProperty]
	private bool isVisibleChatIntercom;

	[ObservableProperty]
	private bool isVisibleSecurity;

	public ICommand OptionCommand => new Command(async (object e) =>
	{
		try
		{
			ChangeCanExecuteCommand(canExecute: false, OptionCommand);
			string option = (string)e;
			await GoToSelectedOptionAsync(option);
		}
		catch (Exception exception)
		{
			_logService.LogError("OptionCommand", exception);
		}
		finally
		{
			ChangeCanExecuteCommand(canExecute: true, OptionCommand);
		}
	}, (object e) => CanExecuteCommand);

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public bool IsVisibleChatIntercom
	{
		get
		{
			return isVisibleChatIntercom;
		}
		set
		{
			if (!EqualityComparer<bool>.Default.Equals(isVisibleChatIntercom, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.IsVisibleChatIntercom);
				isVisibleChatIntercom = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.IsVisibleChatIntercom);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public bool IsVisibleSecurity
	{
		get
		{
			return isVisibleSecurity;
		}
		set
		{
			if (!EqualityComparer<bool>.Default.Equals(isVisibleSecurity, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.IsVisibleSecurity);
				isVisibleSecurity = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.IsVisibleSecurity);
			}
		}
	}

	public MenuPageViewModel(LocalDbService localDB, ISecureStorageService secureStorage, IActionsService actionsService, ILoginService loginService)
	{
		_localDB = localDB;
		_secureStorage = secureStorage;
		_actionsService = actionsService;
		_loginService = loginService;
		LoadInitialData();
	}

	private async Task LoadInitialData()
	{
		bool.TryParse(_localDB.GetSettingApp(GetAppSettings.FFChatIntercom.ToString()), out var result);
		IsVisibleChatIntercom = result;
		IsVisibleSecurity = await _loginService.IsBiometricAvailableAsync();
	}

	private async Task GoToSelectedOptionAsync(string option)
	{
		_analyticsService?.LogMenuOption(option switch
		{
			"0" => AnalyticsAction.PersonalData, 
			"1" => AnalyticsAction.TermsConditions, 
			"2" => AnalyticsAction.Help, 
			"3" => AnalyticsAction.Logout, 
			"4" => AnalyticsAction.Chat, 
			_ => AnalyticsAction.Unknown, 
		}, option);
		switch (option)
		{
		case "0":
			await _actionsService.GoToPersonalDataAsync();
			break;
		case "1":
			await _actionsService.GoToTyCAsync();
			break;
		case "2":
			await _actionsService.GoToHelpAsync();
			break;
		case "3":
			await SessionManager.Instance.LogOutSessionAsync();
			break;
		case "4":
			await _actionsService.GoToChatAsync();
			break;
		case "5":
			await _actionsService.GoToSecurityPageAsync();
			break;
		}
	}
}
