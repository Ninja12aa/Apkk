using System;
using System.Threading;
using System.Threading.Tasks;
using Colibri.App.Models.Security;

namespace Colibri.App.AppServices.Contracts;

public interface IBiometricAuthService
{
	Task<bool> IsBiometricAvailableAsync();

	Task<bool> IsBiometricEnrolledAsync();

	Task<BiometricAuthResult> AuthenticateAsync(string reason, CancellationToken cancellationToken = default(CancellationToken));

	bool IsBiometricEnabledInApp();

	Task<bool> EnableBiometricAuthAsync(string email, string token, string refreshToken = null, DateTime? tokenExpiration = null);

	Task<bool> DisableBiometricAuthAsync();
}
