using System;
using System.CodeDom.Compiler;
using System.Collections.Generic;
using System.Diagnostics.CodeAnalysis;
using System.Runtime.CompilerServices;
using System.Threading.Tasks;
using Colibri.App.AppServices.Contracts;
using Colibri.App.AppServices.Managers;
using Colibri.App.Data;
using Colibri.App.Features.Profile.UserInfo;
using Colibri.App.Helpers;
using Colibri.App.Models.Auth0;
using Colibri.App.Models.Enums;
using Colibri.App.Models.Security;
using Colibri.App.Services.Contracts;
using Colibri.Models.Enums;
using CommunityToolkit.Mvvm.ComponentModel;
using CommunityToolkit.Mvvm.ComponentModel.__Internals;
using CommunityToolkit.Mvvm.Input;
using Microsoft.Maui;
using Microsoft.Maui.Controls;
using Microsoft.Maui.Storage;

namespace Colibri.App.ViewModels.Auth;

public class SecretUserPageViewModel : BaseViewModel
{
	private const string ContinueWithSecretUserMessage = "Ingresa con tu contraseña para continuar.";

	private readonly ILoginService _loginService;

	private ICryptSecurityService _cryptographySecurity;

	private IAsyncRelayCommand _backEmailPageCommand;

	private IAsyncRelayCommand _recoverPasswordCommand;

	private IAsyncRelayCommand _loginWithBiometricCommand;

	private IAsyncRelayCommand _continueWithPasswordCommand;

	private IAsyncRelayCommand _continueCommand;

	private IAsyncRelayCommand _onBackCustomButtonCommand;

	private IRelayCommand _showSecretUserCommand;

	[ObservableProperty]
	private string email;

	[ObservableProperty]
	private string emailMasked;

	[ObservableProperty]
	private string secretUser;

	[ObservableProperty]
	private LoginType logInType = LoginType.Password;

	private readonly bool _saveLogin;

	private string _iconShowSecret = "\uf070";

	private bool _isVisibleLoginBack;

	private Thickness _thicknessScroll;

	private bool _isVisibleShowSecretUser;

	public string IconShowSecret
	{
		get
		{
			return _iconShowSecret;
		}
		set
		{
			_iconShowSecret = value;
			OnPropertyChanged("IconShowSecret");
		}
	}

	public bool IsVisibleLoginBack
	{
		get
		{
			return _isVisibleLoginBack;
		}
		set
		{
			_isVisibleLoginBack = value;
			OnPropertyChanged("IsVisibleLoginBack");
		}
	}

	public Thickness ThicknessScroll
	{
		get
		{
			return _thicknessScroll;
		}
		set
		{
			_thicknessScroll = value;
			OnPropertyChanged("ThicknessScroll");
		}
	}

	public bool IsVisibleShowSecretUser
	{
		get
		{
			return _isVisibleShowSecretUser;
		}
		set
		{
			_isVisibleShowSecretUser = value;
			OnPropertyChanged("IsVisibleShowSecretUser");
			IconShowSecret = (_isVisibleShowSecretUser ? "\uf06e" : "\uf070");
		}
	}

	public IAsyncRelayCommand ContinueCommand => _continueCommand;

	public IAsyncRelayCommand OnBackCustomButtonCommand => _onBackCustomButtonCommand;

	public IRelayCommand ShowSecretUserCommand => _showSecretUserCommand;

	public IAsyncRelayCommand BackEmailPageCommand => _backEmailPageCommand;

	public IAsyncRelayCommand RecoverPasswordCommand => _recoverPasswordCommand;

	public IAsyncRelayCommand LoginWithBiometricCommand => _loginWithBiometricCommand;

	public IAsyncRelayCommand ContinueWithPasswordCommand => _continueWithPasswordCommand;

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

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public string EmailMasked
	{
		get
		{
			return emailMasked;
		}
		[MemberNotNull("emailMasked")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(emailMasked, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.EmailMasked);
				emailMasked = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.EmailMasked);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public string SecretUser
	{
		get
		{
			return secretUser;
		}
		[MemberNotNull("secretUser")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(secretUser, value))
			{
				OnSecretUserChanging(value);
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.SecretUser);
				secretUser = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.SecretUser);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public LoginType LogInType
	{
		get
		{
			return logInType;
		}
		set
		{
			if (!EqualityComparer<LoginType>.Default.Equals(logInType, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.LogInType);
				logInType = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.LogInType);
			}
		}
	}

	public SecretUserPageViewModel(INavigation navigation, string email = "", bool saveLoginIn = false, double heightBack = 0.0)
	{
		_loginService = ServiceLocator.GetService<ILoginService>();
		_connectivityService = ServiceLocator.GetService<IConnectivityService>();
		_localDB = ServiceLocator.GetService<LocalDbService>();
		_cryptographySecurity = ServiceLocator.GetService<ICryptSecurityService>();
		Navigation = navigation;
		Email = email;
		_saveLogin = saveLoginIn;
		InitializeCommands();
		LoadInitialData(saveLoginIn, heightBack);
	}

	private void LoadInitialData(bool userSave, double heightBack)
	{
		LogInType = ((!_loginService.IsBiometricEnabledInApp()) ? LoginType.Password : LoginType.Biometric);
		EmailMasked = EmailValidator.MaskEmail(Email);
		if (!userSave)
		{
			ThicknessScroll = new Thickness(0.0, 0.0, 0.0, 25.0);
			IsVisibleLoginBack = true;
		}
		else
		{
			ThicknessScroll = new Thickness(0.0, heightBack, 0.0, 25.0);
			IsVisibleLoginBack = false;
		}
	}

	private void InitializeCommands()
	{
		_backEmailPageCommand = new AsyncRelayCommand(async () =>
		{
			ChangeCanExecuteCommand(canExecute: false, _backEmailPageCommand);
			try
			{
				await NavigateBackToEmailPageAsync();
			}
			finally
			{
				ChangeCanExecuteCommand(canExecute: true, _backEmailPageCommand);
			}
		}, () => CanExecuteCommand);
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
		_loginWithBiometricCommand = new AsyncRelayCommand(async () =>
		{
			ChangeCanExecuteCommand(canExecute: false, _loginWithBiometricCommand);
			try
			{
				await LoginWithBiometricAsync();
			}
			finally
			{
				ChangeCanExecuteCommand(canExecute: true, _loginWithBiometricCommand);
			}
		}, () => CanExecuteCommand);
		_continueWithPasswordCommand = new AsyncRelayCommand(() =>
		{
			ChangeCanExecuteCommand(canExecute: false, _continueWithPasswordCommand);
			try
			{
				LogInType = LoginType.Password;
				OnPropertyChanged("LogInType");
			}
			finally
			{
				ChangeCanExecuteCommand(canExecute: true, _continueWithPasswordCommand);
			}
			return Task.CompletedTask;
		}, () => CanExecuteCommand);
		_onBackCustomButtonCommand = new AsyncRelayCommand(() =>
		{
			ChangeCanExecuteCommand(canExecute: false, _onBackCustomButtonCommand);
			try
			{
				((App)Application.Current).ShowEmailLoginPage();
			}
			finally
			{
				ChangeCanExecuteCommand(canExecute: true, _onBackCustomButtonCommand);
			}
			return Task.CompletedTask;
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
		_showSecretUserCommand = new RelayCommand(() =>
		{
			ChangeCanExecuteCommand(canExecute: false, _showSecretUserCommand);
			try
			{
				ToggleSecretUserVisibility();
			}
			finally
			{
				ChangeCanExecuteCommand(canExecute: true, _showSecretUserCommand);
			}
		}, () => CanExecuteCommand);
	}

	private async Task ContinueProcessAsync()
	{
		_logService.LogInformation("ContinueProcessAsync", string.Empty);
		try
		{
			_loadingService.ShowLoading();
			string userSecret = SecretUser?.Trim();
			if (!ValidUserSecret(userSecret))
			{
				_loadingService.HideLoading();
				await _alertService.ShowAlertAsync(TextResourceProvider.GetCopy("MGTE"), TextResourceProvider.GetCopy("MGTEP"), TextResourceProvider.GetCopy("BNTA"), null);
			}
			else if (!(await _connectivityService.ValidateConnectivityAsync()))
			{
				_loadingService.HideLoading();
			}
			else
			{
				await LogInProcessAsync(Email, userSecret);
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

	private async Task LogInProcessAsync(string email, string userSecret)
	{
		_logService.LogInformation("LogInProcessAsync", "Iniciando proceso login...");
		try
		{
			if (!EmailValidator.ValidEmail(email) || !ValidUserSecret(userSecret))
			{
				return;
			}
			ResponseBaseSso result = await _loginService.LogInAsync(email, userSecret);
			if (result.Success)
			{
				if (!_loginService.IsValidToken(result.BearerToken))
				{
					_loadingService.HideLoading();
					await DisplayErrorMessageAsync(TextResourceProvider.GetCopy("MGTESNV"));
					return;
				}
				await EnableBiometricLoginAsync(email, result);
				_loadingService.ShowLoading();
				UserInfoResponse resultUserInfo = await _loginService.GetUserInfoAsync(email, result.BearerToken);
				if (resultUserInfo.Success)
				{
					string encryptedSecretKey = _cryptographySecurity.Encrypt(userSecret);
					await SessionManager.Instance.StartUserSessionManagementAsync(resultUserInfo.UserData.Id, resultUserInfo.UserData.Email, resultUserInfo.UserData.FullName, result.BearerToken, result.RefreshToken, resultUserInfo.UserData.InternationalDialingCode, resultUserInfo.UserData.PhoneNumber, encryptedSecretKey);
					_loadingService.HideLoading();
					SessionManager.Instance.UserToken = result.BearerToken;
					SessionManager.Instance.ConfirmedEmail = resultUserInfo.UserData.EmailConfirmed;
					SessionManager.Instance.ConfirmedPhone = resultUserInfo.UserData.PhoneNumberConfirmed;
					bool.TryParse(_localDB.GetSettingApp(GetAppSettings.FFConfirmOrUpdateData.ToString()), out var result2);
					if (result2 && (!SessionManager.Instance.ConfirmedEmail || !SessionManager.Instance.ConfirmedPhone))
					{
						ConfirmUserDataPage service = ServiceLocator.GetService<ConfirmUserDataPage>();
						await Navigation.PushAsync(service);
					}
					else
					{
						((App)Application.Current).ShowHomePage();
					}
					_loadingService.HideLoading();
				}
				else
				{
					_logService.LogInformation("LogInProcessAsync", resultUserInfo.ErrorMessage);
					_loadingService.HideLoading();
					await DisplayErrorMessageAsync(resultUserInfo.ErrorMessage);
				}
			}
			else
			{
				_logService.LogInformation("LogInProcessAsync", result.ErrorMessage);
				_loadingService.HideLoading();
				await DisplayErrorMessageAsync(result.ErrorMessage);
			}
		}
		catch (Exception exception)
		{
			_logService.LogError("LogInProcessAsync", exception);
			_loadingService.HideLoading();
			await DisplayErrorMessageAsync(TextResourceProvider.GetCopy("MGTESTL"));
		}
	}

	private async Task DisplayErrorMessageAsync(string message, string title = "Lo sentimos", string cancelText = "Aceptar")
	{
		title = TextResourceProvider.GetCopy("MGTS");
		cancelText = TextResourceProvider.GetCopy("BNTA");
		if (string.IsNullOrEmpty(message))
		{
			message = TextResourceProvider.GetCopy("MGTEUTL");
		}
		await _alertService.ShowAlertAsync(title, message, cancelText, null);
	}

	private static bool ValidUserSecret(string userSecret)
	{
		return !string.IsNullOrEmpty(userSecret);
	}

	private async Task NavigateBackToEmailPageAsync()
	{
		_ = 2;
		try
		{
			if (_saveLogin)
			{
				if (await _alertService.ShowConfirmAsync(TextResourceProvider.GetCopy("MGTCU"), TextResourceProvider.GetCopy("MGTEU"), TextResourceProvider.GetCopy("BNTA"), TextResourceProvider.GetCopy("BNTCL"), null))
				{
					await SessionManager.Instance.CleanUserDataSesionAsync();
					await _loginService.DisableBiometricAsync();
					((App)Application.Current).ShowEmailLoginPage();
				}
			}
			else
			{
				((App)Application.Current).ShowEmailLoginPage();
			}
		}
		catch (Exception exception)
		{
			_logService.LogError("NavigateBackToEmailPageAsync", exception);
		}
	}

	private void ToggleSecretUserVisibility()
	{
		IsVisibleShowSecretUser = !IsVisibleShowSecretUser;
	}

	private async Task EnableBiometricLoginAsync(string email, ResponseBaseSso bearerToken)
	{
		if (!(await _loginService.IsBiometricAvailableAsync()))
		{
			return;
		}
		if (await _alertService.ShowConfirmAsync(TextResourceProvider.GetCopy("LBL_ASK_BIOMETRICS"), TextResourceProvider.GetCopy("LBL_OK_BIOMETRICS"), TextResourceProvider.GetCopy("LBL_NOK_BIOMETRICS"), null))
		{
			if (await _loginService.EnableBiometricAsync(email, bearerToken.BearerToken, bearerToken.RefreshToken))
			{
				LogInType = LoginType.Biometric;
				await _alertService.ShowToastAsync(TextResourceProvider.GetCopy("LBL_ON_BIOMETRICS"));
			}
		}
		else
		{
			await _alertService.ShowAlertAsync(TextResourceProvider.GetCopy("LBL_TL_BIOMETRICS"), TextResourceProvider.GetCopy("LBL_INFO_BIOMETRICS_1"), TextResourceProvider.GetCopy("MGTU"), null);
		}
	}

	private async Task LoginWithBiometricAsync()
	{
		_logService.LogInformation("LoginWithBiometricAsync", string.Empty);
		try
		{
			ResponseBaseSso responseBaseSso = await _loginService.LogInWithBiometricAsync();
			if (responseBaseSso.Success)
			{
				_loadingService.ShowLoading();
				Task<string?> emailTask = SecureStorage.Default.GetAsync("EmailKey");
				Task<string?> encryptedTextTask = SecureStorage.Default.GetAsync("UserSecretKey");
				InlineArray2<Task<string>> buffer = default;
				buffer[0] = emailTask;
				buffer[1] = encryptedTextTask;
				await Task.WhenAll<string>(buffer);
				string email = emailTask.Result;
				string result = encryptedTextTask.Result;
				string decryptedText = _cryptographySecurity.Decrypt(result);
				if (!EmailValidator.ValidEmail(email) || !ValidUserSecret(decryptedText))
				{
					await _loginService.DisableBiometricAsync();
					LogInType = LoginType.Password;
					OnPropertyChanged("LogInType");
					await DisplayErrorMessageAsync("Ingresa con tu contraseña para continuar.");
					return;
				}
				ResponseBaseSso result2 = await _loginService.LogInAsync(email, decryptedText);
				if (result2.Success)
				{
					if (!_loginService.IsValidToken(result2.BearerToken))
					{
						_loadingService.HideLoading();
						await DisplayErrorMessageAsync(TextResourceProvider.GetCopy("MGTESNV"));
						return;
					}
					UserInfoResponse userInfoResponse = await _loginService.GetUserInfoAsync(email, result2.BearerToken);
					if (userInfoResponse.Success)
					{
						string encryptedSecretKey = _cryptographySecurity.Encrypt(decryptedText);
						await SessionManager.Instance.StartUserSessionManagementAsync(userInfoResponse.UserData.Id, userInfoResponse.UserData.Email, userInfoResponse.UserData.FullName, result2.BearerToken, result2.RefreshToken, userInfoResponse.UserData.InternationalDialingCode, userInfoResponse.UserData.PhoneNumber, encryptedSecretKey);
						_loadingService.HideLoading();
						((App)Application.Current).ShowHomePage();
					}
					else
					{
						_logService.LogInformation("LoginWithBiometricAsync", userInfoResponse.ErrorMessage);
						_loadingService.HideLoading();
						await DisplayErrorMessageAsync(userInfoResponse.ErrorMessage);
					}
				}
				else
				{
					_logService.LogInformation("LoginWithBiometricAsync", result2.ErrorMessage);
					await _loginService.DisableBiometricAsync();
					LogInType = LoginType.Password;
					_loadingService.HideLoading();
					await DisplayErrorMessageAsync(result2.ErrorMessage);
				}
			}
			else if (responseBaseSso.ErrorMessage != BiometricErrorType.UserCancelled.ToString())
			{
				await _loginService.DisableBiometricAsync();
				LogInType = LoginType.Password;
				OnPropertyChanged("LogInType");
				_loadingService.HideLoading();
				await DisplayErrorMessageAsync("Ingresa con tu contraseña para continuar.");
			}
		}
		catch (Exception exception)
		{
			ChangeCanExecuteCommand(canExecute: true, _loginWithBiometricCommand);
			_logService.LogError("LoginWithBiometricAsync", exception);
			await _loginService.DisableBiometricAsync();
			LogInType = LoginType.Password;
			OnPropertyChanged("LogInType");
			await DisplayErrorMessageAsync("Ingresa con tu contraseña para continuar.");
		}
		finally
		{
			_loadingService.HideLoading();
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	private void OnSecretUserChanging(string value)
	{
		if (!string.IsNullOrEmpty(value))
		{
			secretUser = value.Trim();
			OnPropertyChanged("SecretUser");
		}
	}
}
