using System;
using System.CodeDom.Compiler;
using System.Collections.Generic;
using System.Diagnostics.CodeAnalysis;
using System.Threading.Tasks;
using Colibri.App.AppServices.Contracts;
using Colibri.App.AppServices.Managers;
using Colibri.App.Features.Profile.UserInfo;
using Colibri.App.Helpers;
using Colibri.App.Services.Contracts;
using CommunityToolkit.Mvvm.ComponentModel;
using CommunityToolkit.Mvvm.ComponentModel.__Internals;
using CommunityToolkit.Mvvm.Input;
using Microsoft.Maui.Controls;
using Microsoft.Maui.Storage;

namespace Colibri.App.ViewModels.Profile.UserInfo;

public class ConfirmUserDataViewModel : BaseViewModel
{
	private readonly ILoginService _loginService;

	[ObservableProperty]
	private string emailMasked;

	[ObservableProperty]
	private string phoneMasked;

	[ObservableProperty]
	private bool confirmDataChecked;

	[ObservableProperty]
	private bool confirmIsEnabled;

	public IAsyncRelayCommand ConfirmCommand => new AsyncRelayCommand(async () =>
	{
		if (IsBusy)
		{
			return;
		}
		try
		{
			IsBusy = true;
			ChangeCanExecuteCommand(canExecute: false, ConfirmCommand);
			_loadingService.ShowLoading();
			await ConfirmDataProcessAsync();
		}
		catch (Exception exception)
		{
			_logService.LogError("ConfirmCommand", exception);
			_loadingService.HideLoading();
		}
		finally
		{
			_loadingService.HideLoading();
			ChangeCanExecuteCommand(canExecute: true, ConfirmCommand);
			IsBusy = false;
		}
	}, () => CanExecuteCommand && !IsBusy);

	public IAsyncRelayCommand UpdateCommand => new AsyncRelayCommand(async () =>
	{
		if (IsBusy)
		{
			return;
		}
		try
		{
			IsBusy = true;
			ChangeCanExecuteCommand(canExecute: false, UpdateCommand);
			_loadingService.ShowLoading();
			await UpdateDataProcessAsync();
		}
		catch (Exception exception)
		{
			_logService.LogError("UpdateCommand", exception);
			_loadingService.HideLoading();
		}
		finally
		{
			_loadingService.HideLoading();
			ChangeCanExecuteCommand(canExecute: true, UpdateCommand);
			IsBusy = false;
		}
	}, () => CanExecuteCommand && !IsBusy);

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
	public string PhoneMasked
	{
		get
		{
			return phoneMasked;
		}
		[MemberNotNull("phoneMasked")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(phoneMasked, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.PhoneMasked);
				phoneMasked = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.PhoneMasked);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public bool ConfirmDataChecked
	{
		get
		{
			return confirmDataChecked;
		}
		set
		{
			if (!EqualityComparer<bool>.Default.Equals(confirmDataChecked, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.ConfirmDataChecked);
				confirmDataChecked = value;
				OnConfirmDataCheckedChanged(value);
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.ConfirmDataChecked);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public bool ConfirmIsEnabled
	{
		get
		{
			return confirmIsEnabled;
		}
		set
		{
			if (!EqualityComparer<bool>.Default.Equals(confirmIsEnabled, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.ConfirmIsEnabled);
				confirmIsEnabled = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.ConfirmIsEnabled);
			}
		}
	}

	public ConfirmUserDataViewModel(ILoginService loginService, IAlertService alertService, IBrowserService browserService)
	{
		_loginService = loginService;
		_alertService = alertService;
		_browserService = browserService;
		Navigation = NavigationProvider.GetNavigation();
		Task.Run(async () =>
		{
			await LoadInitialDataAsync();
		});
	}

	private async Task LoadInitialDataAsync()
	{
		EmailMasked = await SecureStorage.Default.GetAsync("EmailKey");
		PhoneMasked = await SecureStorage.Default.GetAsync("PhoneNumberKey");
		OnPropertyChanged("EmailMasked");
		OnPropertyChanged("PhoneMasked");
	}

	private async Task ConfirmDataProcessAsync()
	{
		string sub = await SecureStorage.Default.GetAsync("Sub");
		string bearerToken = await SecureStorage.Default.GetAsync("AccessTokenKey");
		if (!(await _loginService.ConfirmEmailAndPhoneAsync(sub, bearerToken)).Success)
		{
			await _alertService.ShowAlertAsync(string.Empty, TextResourceProvider.GetCopy("SVTNA"), TextResourceProvider.GetCopy("BNTA"), null);
			await SessionManager.Instance.LogOutSessionAsync();
		}
		else
		{
			await _alertService.ShowAlertAsync(string.Empty, TextResourceProvider.GetCopy("LBL_CD_SUCESS"), TextResourceProvider.GetCopy("BNTA"), null);
			((App)Application.Current).ShowHomePage();
		}
	}

	private async Task UpdateDataProcessAsync()
	{
		await GoToBoomAsync();
	}

	private async Task GoToExternalWebPortalAsync()
	{
		string url = _configuration["ColibriConfig:WebPortalUrl"];
		if (string.IsNullOrEmpty(url))
		{
			await _alertService.ShowAlertAsync(string.Empty, "No se pudo obtener la URL para actualizar los datos. Intenta nuevamente más tarde.", TextResourceProvider.GetCopy("BNTA"), null);
			await SessionManager.Instance.LogOutSessionAsync();
		}
		await _alertService.ShowAlertAsync(string.Empty, TextResourceProvider.GetCopy("LBL_CD_EXTERNAL_SITE"), TextResourceProvider.GetCopy("BNTA"), null);
		await _browserService.OpenUrlInExternalBrowserAsync(url);
		await SessionManager.Instance.LogOutSessionAsync();
	}

	private async Task GoToBoomAsync()
	{
		string onboardingUpdateDataUrl = _configuration["OnboardingUpdateData"];
		string sub = await SecureStorage.Default.GetAsync("Sub");
		string text = await SecureStorage.Default.GetAsync("AccessTokenKey");
		if (string.IsNullOrEmpty(onboardingUpdateDataUrl) || string.IsNullOrEmpty(sub) || string.IsNullOrEmpty(text))
		{
			await _alertService.ShowAlertAsync(TextResourceProvider.GetCopy("MGTE"), TextResourceProvider.GetCopy("MGTETA"), TextResourceProvider.GetCopy("BNTA"), null);
			return;
		}
		string url = onboardingUpdateDataUrl + text;
		UpdateUserDataPage service = ServiceLocator.GetService<UpdateUserDataPage>();
		service.LoadInitialDataAsync(url);
		await Navigation.PushAsync(service);
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	private void OnConfirmDataCheckedChanged(bool value)
	{
		ConfirmIsEnabled = value;
		OnPropertyChanged("ConfirmIsEnabled");
	}
}
