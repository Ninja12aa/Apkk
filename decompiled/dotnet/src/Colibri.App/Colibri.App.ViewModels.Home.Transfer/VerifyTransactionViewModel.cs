using System;
using System.Threading;
using System.Threading.Tasks;
using System.Windows.Input;
using Colibri.App.AppServices.Managers;
using Colibri.App.Helpers;
using Colibri.App.Models.Enums;
using Colibri.App.Services.Contracts;
using CommunityToolkit.Mvvm.Input;
using Microsoft.Maui.Controls;

namespace Colibri.App.ViewModels.Home.Transfer;

public class VerifyTransactionViewModel : TransferBaseViewModel
{
	private CancellationTokenSource _cts;

	private VerificationType _verificationType;

	private int _attemptOtp;

	private bool _isVisibleWaitForResendSection;

	private bool _isVisibleCounter;

	private string _waitTimerText;

	private bool _isVisibleResendCode;

	private string _codeVerificationSms;

	private bool _isVisibleCodeEmail;

	private string _codeVerificationEmail;

	private bool _isVisibleSecretUser;

	private string _secretUser;

	private string _iconShowSecret = "\uf070";

	private bool _isVisibleShowSecretUser;

	private string _continueBtnText = "Continuar";

	private bool _enableContinueBtn;

	public bool IsVisibleWaitForResendSection
	{
		get
		{
			return _isVisibleWaitForResendSection;
		}
		set
		{
			_isVisibleWaitForResendSection = value;
			OnPropertyChanged("IsVisibleWaitForResendSection");
		}
	}

	public bool IsVisibleCounter
	{
		get
		{
			return _isVisibleCounter;
		}
		set
		{
			_isVisibleCounter = value;
			OnPropertyChanged("IsVisibleCounter");
		}
	}

	public string WaitTimerText
	{
		get
		{
			return _waitTimerText;
		}
		set
		{
			_waitTimerText = value;
			OnPropertyChanged("WaitTimerText");
		}
	}

	public bool IsVisibleResendCode
	{
		get
		{
			return _isVisibleResendCode;
		}
		set
		{
			_isVisibleResendCode = value;
			OnPropertyChanged("IsVisibleResendCode");
		}
	}

	public string CodeVerificationSms
	{
		get
		{
			return _codeVerificationSms;
		}
		set
		{
			_codeVerificationSms = value;
			OnPropertyChanged("CodeVerificationSms");
			SetContinueBtnConfig();
		}
	}

	public bool IsVisibleCodeEmail
	{
		get
		{
			return _isVisibleCodeEmail;
		}
		set
		{
			_isVisibleCodeEmail = value;
			OnPropertyChanged("IsVisibleCodeEmail");
		}
	}

	public string CodeVerificationEmail
	{
		get
		{
			return _codeVerificationEmail;
		}
		set
		{
			_codeVerificationEmail = value;
			OnPropertyChanged("CodeVerificationEmail");
			SetContinueBtnConfig();
		}
	}

	public bool IsVisibleSecretUser
	{
		get
		{
			return _isVisibleSecretUser;
		}
		set
		{
			_isVisibleSecretUser = value;
			OnPropertyChanged("IsVisibleSecretUser");
		}
	}

	public string SecretUser
	{
		get
		{
			return _secretUser;
		}
		set
		{
			_secretUser = value;
			OnPropertyChanged("SecretUser");
			SetContinueBtnConfig();
		}
	}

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

	public string ContinueBtnText
	{
		get
		{
			return _continueBtnText;
		}
		set
		{
			_continueBtnText = value;
			OnPropertyChanged("ContinueBtnText");
		}
	}

	public bool EnableContinueBtn
	{
		get
		{
			return _enableContinueBtn;
		}
		set
		{
			_enableContinueBtn = value;
			OnPropertyChanged("EnableContinueBtn");
		}
	}

	public IAsyncRelayCommand ResendCodeCommand => new AsyncRelayCommand(async () =>
	{
		_ = 1;
		try
		{
			int num = int.Parse(_configuration["OnboardingServices:ManagerBoom:AttemptOTP"]);
			if (_attemptOtp >= num)
			{
				await _alertService.ShowAlertAsync("Error", TextResourceProvider.GetCopy("MGTTOTP"), "Aceptar", null);
			}
			else
			{
				ChangeCanExecuteCommand(canExecute: false, ContinueCommand);
				_loadingService.ShowLoading();
				if (await SendOtpAsync(_verificationType))
				{
					_loadingService.HideLoading();
					StartCountdownToResendCodeAsync(120);
					SetContinueBtnConfig();
				}
			}
		}
		catch (Exception exception)
		{
			_logService.LogError("ContinueCommand", exception);
		}
		finally
		{
			_loadingService.HideLoading();
			ChangeCanExecuteCommand(canExecute: true, ContinueCommand);
		}
	}, () => CanExecuteCommand);

	public ICommand ShowSecretUserCommand => new Command(() =>
	{
		ChangeCanExecuteCommand(canExecute: false, ShowSecretUserCommand);
		IsVisibleShowSecretUser = !IsVisibleShowSecretUser;
		ChangeCanExecuteCommand(canExecute: true, ShowSecretUserCommand);
	}, () => CanExecuteCommand);

	public new IAsyncRelayCommand ContinueCommand => new AsyncRelayCommand(async () =>
	{
		try
		{
			ChangeCanExecuteCommand(canExecute: false, ContinueCommand);
			_loadingService.ShowLoading();
			await ContinueAsync();
		}
		catch (Exception exception)
		{
			_logService.LogError("ContinueCommand", exception);
		}
		finally
		{
			_loadingService.HideLoading();
			ChangeCanExecuteCommand(canExecute: true, ContinueCommand);
		}
	}, () => CanExecuteCommand);

	public VerifyTransactionViewModel(IOtpLogicService otpLogicService, ITransferC2CLogicService transferC2CLogicService)
	{
		Navigation = NavigationProvider.GetNavigation();
		_otpLogicService = otpLogicService;
		_transferC2cLogicService = transferC2CLogicService;
		IsVisibleCodeEmail = false;
		IsVisibleSecretUser = false;
	}

	public async Task LoadInitialDataAsync()
	{
		IsVisibleWaitForResendSection = true;
		await StartCountdownToResendCodeAsync(120);
	}

	private void SetContinueBtnConfig()
	{
		if (_verificationType == VerificationType.SMS)
		{
			ContinueBtnText = TextResourceProvider.GetCopy("MGTVC");
			string codeVerificationSms = CodeVerificationSms;
			EnableContinueBtn = codeVerificationSms != null && codeVerificationSms.Length > 0;
		}
		else if (_verificationType == VerificationType.Email)
		{
			ContinueBtnText = TextResourceProvider.GetCopy("MGTVC");
			string codeVerificationEmail = CodeVerificationEmail;
			EnableContinueBtn = codeVerificationEmail != null && codeVerificationEmail.Length > 0;
		}
		else if (_verificationType == VerificationType.UserSecret)
		{
			ContinueBtnText = TextResourceProvider.GetCopy("BNTC");
			EnableContinueBtn = !string.IsNullOrEmpty(SecretUser);
		}
	}

	public async Task StartCountdownToResendCodeAsync(int countdownTimeInSeconds)
	{
		_attemptOtp++;
		if (_cts != null)
		{
			await _cts.CancelAsync();
		}
		_cts?.Dispose();
		_cts = new CancellationTokenSource();
		IsVisibleCounter = true;
		try
		{
			for (int i = countdownTimeInSeconds; i >= 0; i--)
			{
				_cts.Token.ThrowIfCancellationRequested();
				UpdateCountdownUI(i);
				await Task.Delay(1000, _cts.Token);
			}
			IsVisibleCounter = false;
		}
		catch (OperationCanceledException exception)
		{
			_logService.LogError("StartCountdownToResendCodeAsync", exception);
		}
	}

	private void UpdateCountdownUI(int secondsRemaining)
	{
		WaitTimerText = TimeSpan.FromSeconds(secondsRemaining).ToString("mm\\:ss");
	}

	protected override async Task ContinueAsync()
	{
		if (_verificationType == VerificationType.SMS)
		{
			if (await ValidateSmsCodeAsync())
			{
				_verificationType = VerificationType.Email;
				if (await SendOtpAsync(_verificationType))
				{
					StartCountdownToResendCodeAsync(120);
					SetContinueBtnConfig();
				}
			}
		}
		else if (_verificationType == VerificationType.Email)
		{
			if (await ValidateEmailCodeAsync())
			{
				_verificationType = VerificationType.UserSecret;
				SetContinueBtnConfig();
			}
		}
		else if (_verificationType == VerificationType.UserSecret && await ValidateUserSecretAsync())
		{
			await TransferProcessAsync();
		}
	}

	private async Task<bool> ValidateSmsCodeAsync()
	{
		if (string.IsNullOrEmpty(CodeVerificationSms) || (!string.IsNullOrEmpty(CodeVerificationSms) && CodeVerificationSms.Length < 6))
		{
			await _alertService.ShowAlertAsync("Error", TextResourceProvider.GetCopy("MGTEVD"), "Aceptar", null);
			return false;
		}
		if (!(await ValidateOtpAsync(VerificationType.SMS, CodeVerificationSms)))
		{
			return false;
		}
		IsVisibleCodeEmail = true;
		_attemptOtp = 0;
		return true;
	}

	private async Task<bool> ValidateEmailCodeAsync()
	{
		if (string.IsNullOrEmpty(CodeVerificationEmail) || (!string.IsNullOrEmpty(CodeVerificationEmail) && CodeVerificationEmail.Length != 6))
		{
			await _alertService.ShowAlertAsync("Error", TextResourceProvider.GetCopy("MGTEVD"), "Aceptar", null);
			return false;
		}
		if (!(await ValidateOtpAsync(VerificationType.Email, CodeVerificationEmail)))
		{
			return false;
		}
		IsVisibleWaitForResendSection = false;
		IsVisibleSecretUser = true;
		return true;
	}

	private async Task<bool> ValidateUserSecretAsync()
	{
		if (string.IsNullOrEmpty(SecretUser))
		{
			await _alertService.ShowAlertAsync("Error", TextResourceProvider.GetCopy("LBTEP"), "Aceptar", null);
			return false;
		}
		if (!(await SessionManager.Instance.ValidateSecureUserSecretAsync(SecretUser)))
		{
			await _alertService.ShowAlertAsync("Error", TextResourceProvider.GetCopy("MGTEVP"), "Aceptar", null);
			SecretUser = string.Empty;
			return false;
		}
		return true;
	}
}
