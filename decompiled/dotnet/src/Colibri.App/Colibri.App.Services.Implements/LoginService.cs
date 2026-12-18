using System;
using System.IdentityModel.Tokens.Jwt;
using System.Linq;
using System.Net.Http;
using System.Security.Claims;
using System.Text;
using System.Threading;
using System.Threading.Tasks;
using Colibri.App.AppServices.Contracts;
using Colibri.App.Data;
using Colibri.App.Helpers;
using Colibri.App.Models;
using Colibri.App.Models.Auth0;
using Colibri.App.Models.Security;
using Colibri.App.Services.Contracts;
using Colibri.Models.Enums;
using IdentityModel.Client;
using Java.Net;
using Microsoft.Extensions.Configuration;
using Microsoft.IdentityModel.Protocols;
using Microsoft.IdentityModel.Protocols.OpenIdConnect;
using Microsoft.IdentityModel.Tokens;
using Newtonsoft.Json;

namespace Colibri.App.Services.Implements;

public class LoginService(LocalDbService localDB, ILogService logService, IConfiguration configuration, IHttpClientFactory httpClientFactory, IAlertService alertService, IBiometricAuthService biometricAuthService) : ILoginService
{
	private readonly LocalDbService _localDB = localDB;

	private readonly ILogService _logService = logService;

	private readonly IConfiguration _configuration = configuration;

	private readonly IHttpClientFactory _httpClientFactory = httpClientFactory;

	private readonly IAlertService _alertService = alertService;

	private readonly IBiometricAuthService _biometricAuthService = biometricAuthService;

	private string _unhandledErrorMsg;

	private const string ConnectionErrorMsg = "Se perdió la conexión con el servidor. Inténtalo de nuevo.";

	public async Task<ResponseBaseSso> LogInAsync(string email, string token, string grantTypeConfigKey = "SSOConfig:LoginV2:GrantType")
	{
		ResponseBaseSso response = new ResponseBaseSso();
		_unhandledErrorMsg = TextResourceProvider.GetCopy("MGTETA");
		try
		{
			if (string.IsNullOrEmpty(email) || string.IsNullOrEmpty(token))
			{
				return response;
			}
			using HttpClient client = _httpClientFactory.CreateClient("CutomAppHttpClient");
			PasswordTokenRequest passwordTokenRequest = BuildPasswordTokenRequest(email, token, grantTypeConfigKey);
			TokenResponse tokenResponse = await client.RequestPasswordTokenAsync(passwordTokenRequest);
			if (!tokenResponse.IsError && !string.IsNullOrEmpty(tokenResponse.AccessToken) && !string.IsNullOrEmpty(tokenResponse.RefreshToken))
			{
				response.Success = true;
				response.BearerToken = tokenResponse.AccessToken;
				response.RefreshToken = tokenResponse.RefreshToken;
				response.ErrorMessage = string.Empty;
			}
			else
			{
				string text = ((!string.IsNullOrEmpty(tokenResponse.ErrorDescription)) ? tokenResponse.ErrorDescription : tokenResponse.Error);
				response.ErrorMessage = HandleMessageErrorLogIn(text);
				_logService.LogInformation("LogInAsync", "Error al iniciar sesión: " + text);
			}
		}
		catch (HttpRequestException ex) when (ex.InnerException is SocketTimeoutException)
		{
			_logService.LogError("LogInAsync", ex);
			response.Success = false;
			response.ErrorMessage = "Se perdió la conexión con el servidor. Inténtalo de nuevo.";
			await _alertService.ShowToastAsync(response.ErrorMessage);
		}
		catch (Exception exception)
		{
			_logService.LogError("LogInAsync", exception);
			response.Success = false;
			response.ErrorMessage = _unhandledErrorMsg;
		}
		return response;
	}

	private PasswordTokenRequest BuildPasswordTokenRequest(string email, string token, string grantTypeConfigKey)
	{
		return new PasswordTokenRequest
		{
			Address = _configuration["SSOConfig:LoginV2:Address"],
			ClientId = _configuration["SSOConfig:LoginV2:ClientId"],
			ClientSecret = _configuration["SSOConfig:LoginV2:ClientSecret"],
			Scope = _configuration["SSOConfig:LoginV2:Scope"],
			GrantType = _configuration[grantTypeConfigKey],
			UserName = email,
			Password = token
		};
	}

	public bool IsValidToken(string token)
	{
		try
		{
			JwtSecurityTokenHandler jwtSecurityTokenHandler = new JwtSecurityTokenHandler();
			if (!(jwtSecurityTokenHandler.ReadToken(token) is JwtSecurityToken jwtSecurityToken))
			{
				return false;
			}
			string settingApp = _localDB.GetSettingApp(GetAppSettings.SSO.ToString());
			ConfigurationManager<OpenIdConnectConfiguration> configurationManager = new ConfigurationManager<OpenIdConnectConfiguration>(settingApp + "/.well-known/openid-configuration", new OpenIdConnectConfigurationRetriever());
			OpenIdConnectConfiguration result = configurationManager.GetConfigurationAsync().Result;
			TokenValidationParameters validationParameters = new TokenValidationParameters
			{
				ValidateIssuer = true,
				ValidateAudience = true,
				ValidateIssuerSigningKey = true,
				IssuerSigningKeys = result.SigningKeys,
				ValidIssuer = jwtSecurityToken.Issuer,
				ValidAudiences = jwtSecurityToken.Audiences,
				ValidateLifetime = false
			};
			Thread.CurrentPrincipal = jwtSecurityTokenHandler.ValidateToken(token, validationParameters, out var validatedToken);
			if (validatedToken != null)
			{
				return true;
			}
		}
		catch (SecurityTokenException exception)
		{
			_logService.LogError("IsValidToken", exception);
			return false;
		}
		return false;
	}

	public async Task<UserInfoResponse> GetUserInfoAsync(string email, string bearerToken)
	{
		_unhandledErrorMsg = TextResourceProvider.GetCopy("MGTETA");
		UserInfoResponse response = new UserInfoResponse
		{
			Success = false,
			ErrorMessage = "No se encontraron datos.",
			UserData = null
		};
		try
		{
			if (string.IsNullOrEmpty(email) || string.IsNullOrEmpty(bearerToken))
			{
				return response;
			}
			string subClaimFromBearerToken = GetSubClaimFromBearerToken(bearerToken);
			ValidateUserInfoResponse validateUserInfoResponse = await ValidateUserInfoAsync(subClaimFromBearerToken, bearerToken);
			if (validateUserInfoResponse != null && !string.IsNullOrEmpty(validateUserInfoResponse?.Data?.Id))
			{
				response.Success = true;
				response.UserData = validateUserInfoResponse.Data;
			}
			else
			{
				response.Success = false;
				response.ErrorMessage = validateUserInfoResponse.Message;
			}
		}
		catch (Exception exception)
		{
			_logService.LogError("GetUserInfoAsync", exception);
			response.Success = false;
			response.ErrorMessage = _unhandledErrorMsg;
		}
		return response;
	}

	public async Task<bool> IsBiometricAvailableAsync()
	{
		return await _biometricAuthService.IsBiometricAvailableAsync();
	}

	public bool IsBiometricEnabledInApp()
	{
		return _biometricAuthService.IsBiometricEnabledInApp();
	}

	public async Task<bool> EnableBiometricAsync(string email, string token, string refreshToken = null)
	{
		try
		{
			DateTime value = DateTime.UtcNow.AddDays(30.0);
			bool flag = await _biometricAuthService.EnableBiometricAuthAsync(email, token, refreshToken, value);
			if (flag)
			{
				_logService.LogInformation("EnableBiometricAsync", "Biometría habilitada");
			}
			return flag;
		}
		catch (Exception exception)
		{
			_logService.LogError("EnableBiometricAsync", exception);
			return false;
		}
	}

	public async Task<bool> DisableBiometricAsync()
	{
		try
		{
			bool flag = await _biometricAuthService.DisableBiometricAuthAsync();
			if (flag)
			{
				_logService.LogInformation("DisableBiometricAsync", "Biometría deshabilitada");
			}
			return flag;
		}
		catch (Exception exception)
		{
			_logService.LogError("DisableBiometricAsync", exception);
			return false;
		}
	}

	public async Task<ResponseBaseSso> LogInWithBiometricAsync(string reason = "Ingresa con tu huella o rostro")
	{
		ResponseBaseSso response = new ResponseBaseSso();
		_unhandledErrorMsg = TextResourceProvider.GetCopy("MGTETA");
		try
		{
			BiometricAuthResult biometricAuthResult = await _biometricAuthService.AuthenticateAsync(reason);
			if (!biometricAuthResult.IsAuthenticated)
			{
				response.Success = false;
				response.ErrorMessage = (biometricAuthResult.IsCancelled ? biometricAuthResult.ErrorType.ToString() : biometricAuthResult.ErrorMessage);
				_logService.LogInformation("LogInWithBiometricAsync", $"Autenticación biométrica fallida: {biometricAuthResult.ErrorType}");
				return response;
			}
			response.Success = true;
			response.ErrorMessage = string.Empty;
		}
		catch (Exception exception)
		{
			_logService.LogError("LogInWithBiometricAsync", exception);
			response.Success = false;
			response.ErrorMessage = _unhandledErrorMsg;
		}
		return response;
	}

	public async Task<ValidateUserInfoResponse> ConfirmEmailAndPhoneAsync(string sub, string bearerToken)
	{
		_unhandledErrorMsg = TextResourceProvider.GetCopy("MGTETA");
		ValidateUserInfoResponse response = new ValidateUserInfoResponse
		{
			Success = false,
			Message = "Error al confirmar datos.",
			Data = null
		};
		try
		{
			using HttpClient client = _httpClientFactory.CreateClient("CutomAppHttpClient");
			string uri = _configuration["SSOConfig:InternalBienestarApiSSO"] + "Onboarding/ConfirmedPhoneAndEmail/" + sub;
			client.BaseAddress = new Uri(uri);
			HeaderValue headerValue = HeaderValue.BearerAuthorization(bearerToken);
			client.DefaultRequestHeaders.Add(headerValue.Name, headerValue.Value);
			using StringContent content = new StringContent(string.Empty, Encoding.UTF8, "application/json");
			using HttpResponseMessage result = await client.PostAsync(uri, content);
			_logService.LogInformation("ConfirmEmailAndPhoneAsync", $"Se envió petición: {"ConfirmEmailAndPhoneAsync"}\nUrl: {uri}\nStatusCode: {(int)result.StatusCode} ({result.StatusCode})");
			string text = await result.Content.ReadAsStringAsync();
			_logService.LogInformation("ConfirmEmailAndPhoneAsync", "Respuesta para: ConfirmEmailAndPhoneAsync \nResponse: " + text);
			if (!result.IsSuccessStatusCode)
			{
				response.Message = $"Error al confirmar datos. StatusCode: {result.StatusCode}, Response: {text}";
			}
			else
			{
				response = JsonConvert.DeserializeObject<ValidateUserInfoResponse>(text);
			}
		}
		catch (Exception exception)
		{
			_logService.LogError("ConfirmEmailAndPhoneAsync", exception);
		}
		return response;
	}

	private string HandleMessageErrorLogIn(string errorDescription)
	{
		return EnumDescriptionConverter.GetEnumByDescription<ErrorLogin>(errorDescription) switch
		{
			ErrorLogin.Invalid => TextResourceProvider.GetCopy("MGTIDV"), 
			ErrorLogin.Locked => TextResourceProvider.GetCopy("MGTSAB"), 
			ErrorLogin.NotAllow => TextResourceProvider.GetCopy("MGTRAA"), 
			ErrorLogin.ServerError => TextResourceProvider.GetCopy("SVTNA"), 
			ErrorLogin.Network => TextResourceProvider.GetCopy("MGTCIC"), 
			ErrorLogin.UnhandledError => TextResourceProvider.GetCopy("MGTEUTL"), 
			_ => _unhandledErrorMsg, 
		};
	}

	private string GetSubClaimFromBearerToken(string bearerToken)
	{
		if (string.IsNullOrWhiteSpace(bearerToken))
		{
			return string.Empty;
		}
		try
		{
			string token = (bearerToken.StartsWith("Bearer ", StringComparison.OrdinalIgnoreCase) ? bearerToken.Substring("Bearer ".Length).Trim() : bearerToken.Trim());
			JwtSecurityTokenHandler jwtSecurityTokenHandler = new JwtSecurityTokenHandler();
			return ((!(jwtSecurityTokenHandler.ReadToken(token) is JwtSecurityToken { Claims: var claims })) ? null : claims?.FirstOrDefault((Claim c) => c.Type == "sub" || c.Type == "sub")?.Value) ?? string.Empty;
		}
		catch (Exception exception)
		{
			_logService.LogError("GetSubClaimFromBearerToken", exception);
			return string.Empty;
		}
	}

	private async Task<ValidateUserInfoResponse> ValidateUserInfoAsync(string sub, string bearerToken)
	{
		_unhandledErrorMsg = TextResourceProvider.GetCopy("MGTETA");
		ValidateUserInfoResponse response = new ValidateUserInfoResponse
		{
			Success = false,
			Message = "No se encontraron datos.",
			Data = null
		};
		try
		{
			if (string.IsNullOrEmpty(sub))
			{
				return response;
			}
			string uriString = _configuration["SSOConfig:InternalBienestarApiSSO"] + "Onboarding/ValidateUserInfo/" + sub;
			using HttpClient client = _httpClientFactory.CreateClient("CutomAppHttpClient");
			client.BaseAddress = new Uri(uriString);
			HeaderValue headerValue = HeaderValue.BearerAuthorization(bearerToken);
			client.DefaultRequestHeaders.Add(headerValue.Name, headerValue.Value);
			using HttpResponseMessage getTaskresult = await client.GetAsync(client.BaseAddress);
			response = JsonConvert.DeserializeObject<ValidateUserInfoResponse>(await getTaskresult.Content.ReadAsStringAsync());
			if (response != null && response.Success)
			{
				response.Success = true;
				response.Data = new UserData
				{
					Id = sub,
					Email = response.Data.Email,
					PhoneNumber = response.Data.PhoneNumber,
					InternationalDialingCode = response.Data.InternationalDialingCode,
					FullName = response.Data.FullName,
					EmailConfirmed = response.Data.EmailConfirmed,
					PhoneNumberConfirmed = response.Data.PhoneNumberConfirmed
				};
			}
		}
		catch (Exception exception)
		{
			_logService.LogError("ValidateUserInfoAsync", exception);
			response.Success = false;
			response.Message = _unhandledErrorMsg;
		}
		return response;
	}
}
