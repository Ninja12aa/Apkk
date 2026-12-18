using System.CodeDom.Compiler;
using System.Collections.Generic;
using System.Diagnostics.CodeAnalysis;
using System.Threading.Tasks;
using Colibri.App.AppServices.Contracts;
using Colibri.App.Helpers;
using Colibri.App.Services.Contracts;
using CommunityToolkit.Mvvm.ComponentModel;
using CommunityToolkit.Mvvm.ComponentModel.__Internals;

namespace Colibri.App.ViewModels.Profile;

public class SecurityViewModel : BaseViewModel
{
	private readonly ILoginService _loginService;

	private readonly ISecureStorageService _secureStorageService;

	[ObservableProperty]
	private bool biometricsIsToggled;

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public bool BiometricsIsToggled
	{
		get
		{
			return biometricsIsToggled;
		}
		set
		{
			if (!EqualityComparer<bool>.Default.Equals(biometricsIsToggled, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.BiometricsIsToggled);
				biometricsIsToggled = value;
				OnBiometricsIsToggledChanged(value);
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.BiometricsIsToggled);
			}
		}
	}

	public SecurityViewModel(ILoginService loginService, ISecureStorageService secureStorageService)
	{
		_loginService = loginService;
		_secureStorageService = secureStorageService;
		biometricsIsToggled = _loginService.IsBiometricEnabledInApp();
	}

	private async Task HandleBiometricsToggleAsync(bool value)
	{
		if (value)
		{
			if (!(await _loginService.IsBiometricAvailableAsync()))
			{
				return;
			}
			if (await _alertService.ShowConfirmAsync(TextResourceProvider.GetCopy("LBL_ASK_BIOMETRICS"), TextResourceProvider.GetCopy("LBL_OK_BIOMETRICS"), TextResourceProvider.GetCopy("LBL_NOK_BIOMETRICS"), null))
			{
				string email = await _secureStorageService.GetAsync("EmailKey");
				string bearerToken = await _secureStorageService.GetAsync("AccessTokenKey");
				string refreshToken = await _secureStorageService.GetAsync("RefreshTokenKey");
				if (await _loginService.EnableBiometricAsync(email, bearerToken, refreshToken))
				{
					await _alertService.ShowToastAsync(TextResourceProvider.GetCopy("LBL_ON_BIOMETRICS"));
				}
			}
			else
			{
				BiometricsIsToggled = false;
				OnPropertyChanged("BiometricsIsToggled");
			}
		}
		else
		{
			await _loginService.DisableBiometricAsync();
			await _alertService.ShowToastAsync(TextResourceProvider.GetCopy("LBL_OFF_BIOMETRICS"));
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	private void OnBiometricsIsToggledChanged(bool value)
	{
		HandleBiometricsToggleAsync(value);
	}
}
