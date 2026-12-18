using System;
using System.CodeDom.Compiler;
using System.Collections.Generic;
using System.Diagnostics.CodeAnalysis;
using System.Threading.Tasks;
using System.Windows.Input;
using Colibri.App.AppServices.Contracts;
using Colibri.App.Features.Auth;
using Colibri.App.Helpers;
using CommunityToolkit.Mvvm.ComponentModel;
using CommunityToolkit.Mvvm.ComponentModel.__Internals;
using CommunityToolkit.Mvvm.Input;

namespace Colibri.App.ViewModels.Auth;

public class EmailLoginPageViewModel : BaseViewModel
{
	private IAsyncRelayCommand _recoverPasswordCommand;

	private IAsyncRelayCommand _continueCommand;

	private IAsyncRelayCommand _onBackCustomButtonCommand;

	[ObservableProperty]
	private string email;

	public ICommand ContinueCommand => _continueCommand;

	public ICommand OnBackCustomButtonCommand => _onBackCustomButtonCommand;

	public IAsyncRelayCommand RecoverPasswordCommand => _recoverPasswordCommand;

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public string Email
	{
		get
		{
			return email;
		}
		[MemberNotNull("email")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(email, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.Email);
				email = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.Email);
			}
		}
	}

	public EmailLoginPageViewModel(IConnectivityService connectivityService)
	{
		_connectivityService = connectivityService;
		InitializeCommands();
	}

	private void InitializeCommands()
	{
		_recoverPasswordCommand = new AsyncRelayCommand(async () =>
		{
			ChangeCanExecuteCommand(canExecute: false, _recoverPasswordCommand);
			try
			{
				await RecoverPasswordAsync();
			}
			finally
			{
				ChangeCanExecuteCommand(canExecute: true, _recoverPasswordCommand);
			}
		}, () => CanExecuteCommand);
		_onBackCustomButtonCommand = new AsyncRelayCommand(async () =>
		{
			ChangeCanExecuteCommand(canExecute: false, _onBackCustomButtonCommand);
			try
			{
				await BaseViewModel.GoBackLoginPageAsync();
			}
			finally
			{
				ChangeCanExecuteCommand(canExecute: true, _onBackCustomButtonCommand);
			}
		}, () => CanExecuteCommand);
		_continueCommand = new AsyncRelayCommand(async () =>
		{
			ChangeCanExecuteCommand(canExecute: false, _continueCommand);
			try
			{
				await ContinueProcessAsync();
			}
			finally
			{
				ChangeCanExecuteCommand(canExecute: true, _continueCommand);
			}
		}, () => CanExecuteCommand);
	}

	private async Task ContinueProcessAsync()
	{
		_logService.LogInformation("ContinueProcessAsync", string.Empty);
		try
		{
			_loadingService.ShowLoading();
			string normalizedEmail = Email?.Trim();
			if (!EmailValidator.ValidEmail(normalizedEmail))
			{
				_loadingService.HideLoading();
				await _alertService.ShowAlertAsync(TextResourceProvider.GetCopy("MGTEEV"), TextResourceProvider.GetCopy("BNTA"), null);
			}
			else if (!(await _connectivityService.ValidateConnectivityAsync()))
			{
				_loadingService.HideLoading();
			}
			else
			{
				await Navigation.PushAsync(new SecretUserPageLoginPage(normalizedEmail, saveLogin: false));
			}
		}
		catch (Exception exception)
		{
			ChangeCanExecuteCommand(canExecute: true, _continueCommand);
			_logService.LogError("ContinueProcessAsync", exception);
		}
		finally
		{
			_loadingService.HideLoading();
		}
	}
}
