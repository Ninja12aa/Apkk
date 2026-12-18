using System.Threading.Tasks;
using Colibri.App.Models.Auth0;
using Colibri.App.Models.Security;

namespace Colibri.App.Services.Contracts;

public interface ILoginService
{
	Task<ResponseBaseSso> LogInAsync(string email, string token, string grantTypeConfigKey = "SSOConfig:LoginV2:GrantType");

	bool IsValidToken(string token);

	Task<UserInfoResponse> GetUserInfoAsync(string email, string bearerToken);

	Task<bool> IsBiometricAvailableAsync();

	bool IsBiometricEnabledInApp();

	Task<bool> EnableBiometricAsync(string email, string token, string refreshToken = null);

	Task<bool> DisableBiometricAsync();

	Task<ResponseBaseSso> LogInWithBiometricAsync(string reason = "Ingresa con tu huella o rostro");

	Task<ValidateUserInfoResponse> ConfirmEmailAndPhoneAsync(string sub, string bearerToken);
}
