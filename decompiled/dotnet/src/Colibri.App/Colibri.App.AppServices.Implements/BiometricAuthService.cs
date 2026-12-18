using System;
using System.Threading;
using System.Threading.Tasks;
using Colibri.App.AppServices.Contracts;
using Colibri.App.Models.Security;
using Microsoft.Maui.Devices;
using Microsoft.Maui.Storage;
using Plugin.Maui.Biometric;

namespace Colibri.App.AppServices.Implements;

public class BiometricAuthService(IBiometric biometric, ILogService logService) : IBiometricAuthService
{
	private readonly IBiometric _biometric = biometric;

	private readonly ILogService _logService = logService;

	public async Task<bool> IsBiometricAvailableAsync()
	{
		try
		{
			return await _biometric.GetAuthenticationStatusAsync() == BiometricHwStatus.Success;
		}
		catch (Exception exception)
		{
			_logService.LogError("IsBiometricAvailableAsync", exception);
			return false;
		}
	}

	public bool IsBiometricEnabledInApp()
	{
		try
		{
			return Preferences.Default.Get("biometric_enabled", false);
		}
		catch (Exception exception)
		{
			_logService.LogError("IsBiometricEnabledInApp", exception);
			return false;
		}
	}

	public async Task<bool> IsBiometricEnrolledAsync()
	{
		try
		{
			return await _biometric.GetAuthenticationStatusAsync() == BiometricHwStatus.Success;
		}
		catch (Exception exception)
		{
			_logService.LogError("IsBiometricEnrolledAsync", exception);
			return false;
		}
	}

	public async Task<bool> EnableBiometricAuthAsync(string email, string token, string refreshToken = null, DateTime? tokenExpiration = null)
	{
		try
		{
			if (string.IsNullOrEmpty(email) || string.IsNullOrEmpty(token))
			{
				_logService.LogInformation("EnableBiometricAuthAsync", "Email o token vacíos");
				return false;
			}
			if (!(await IsBiometricAvailableAsync()))
			{
				_logService.LogInformation("EnableBiometricAuthAsync", "Biometría no disponible");
				return false;
			}
			Preferences.Default.Set("biometric_enabled", true);
			_logService.LogInformation("EnableBiometricAuthAsync", "Biometría habilitada para usuario: " + email);
			return true;
		}
		catch (Exception exception)
		{
			_logService.LogError("EnableBiometricAuthAsync", exception);
			return false;
		}
	}

	public Task<bool> DisableBiometricAuthAsync()
	{
		try
		{
			Preferences.Default.Remove("biometric_enabled");
			_logService.LogInformation("DisableBiometricAuthAsync", "Biometría deshabilitada");
			return Task.FromResult(true);
		}
		catch (Exception exception)
		{
			_logService.LogError("DisableBiometricAuthAsync", exception);
			return Task.FromResult(false);
		}
	}

	public async Task<BiometricAuthResult> AuthenticateAsync(string reason, CancellationToken cancellationToken = default(CancellationToken))
	{
		_ = 1;
		try
		{
			if (!(await IsBiometricAvailableAsync()))
			{
				return new BiometricAuthResult
				{
					IsAuthenticated = false,
					ErrorType = BiometricErrorType.NotAvailable,
					ErrorMessage = "La autenticación biométrica no está disponible en este dispositivo."
				};
			}
			AuthenticationRequest request = new AuthenticationRequest
			{
				Title = "Autenticación Requerida",
				Description = reason,
				Subtitle = reason,
				NegativeText = "Cancelar"
			};
			AuthenticationResponse authenticationResponse = await _biometric.AuthenticateAsync(request, cancellationToken);
			if (authenticationResponse.Status == BiometricResponseStatus.Success)
			{
				return new BiometricAuthResult
				{
					IsAuthenticated = true,
					ErrorType = BiometricErrorType.None,
					ErrorMessage = string.Empty
				};
			}
			string text = authenticationResponse.ErrorMsg ?? "Error en la autenticación biométrica.";
			string text2 = authenticationResponse.Status.ToString();
			string text3 = text2;
			string text4 = text;
			BiometricErrorType biometricErrorType;
			if (text3.Contains("lock", StringComparison.OrdinalIgnoreCase) || text4.Contains("lockout", StringComparison.OrdinalIgnoreCase) || text4.Contains("locked", StringComparison.OrdinalIgnoreCase) || (text3.Contains("failure", StringComparison.OrdinalIgnoreCase) && DeviceInfo.Platform == DevicePlatform.iOS))
			{
				biometricErrorType = BiometricErrorType.Lockout;
			}
			else
			{
				string text5 = text3;
				string text6 = text4;
				biometricErrorType = ((!text5.Contains("cancel", StringComparison.OrdinalIgnoreCase) && !text6.Contains("cancel", StringComparison.OrdinalIgnoreCase)) ? BiometricErrorType.Failed : BiometricErrorType.UserCancelled);
			}
			BiometricErrorType biometricErrorType2 = biometricErrorType;
			_logService.LogInformation("AuthenticateAsync", $"{text2} - {biometricErrorType2}");
			return new BiometricAuthResult
			{
				IsAuthenticated = false,
				ErrorType = biometricErrorType2,
				ErrorMessage = text,
				IsCancelled = (biometricErrorType2 == BiometricErrorType.UserCancelled)
			};
		}
		catch (Exception exception)
		{
			_logService.LogError("AuthenticateAsync", exception);
			return new BiometricAuthResult
			{
				IsAuthenticated = false,
				ErrorType = BiometricErrorType.Unknown,
				ErrorMessage = "Error inesperado durante la autenticación."
			};
		}
	}
}
