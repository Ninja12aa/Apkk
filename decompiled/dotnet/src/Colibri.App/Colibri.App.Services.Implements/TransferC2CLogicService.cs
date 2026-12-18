using System;
using System.Collections.Generic;
using System.Net;
using System.Net.Http;
using System.Runtime.CompilerServices;
using System.Text;
using System.Threading.Tasks;
using Colibri.App.AppServices.Contracts;
using Colibri.App.AppServices.Managers;
using Colibri.App.Helpers;
using Colibri.App.Models.Enums;
using Colibri.App.Models.Security;
using Colibri.App.Models.Transfer.Pockets;
using Colibri.App.Services.Contracts;
using Colibri.ClientRest;
using Microsoft.Maui.Storage;
using Newtonsoft.Json;
using Polly.Timeout;

namespace Colibri.App.Services.Implements;

internal class TransferC2CLogicService(ColibriClientService colibriClientService, ILogService logService, IAlertService alertService, ILoginService loginService, ICryptSecurityService cryptSecurityService) : ITransferC2CLogicService
{
	private readonly ILogService _logService = logService;

	private readonly IAlertService _alertService = alertService;

	private readonly ColibriClientService _colibriClientService = colibriClientService;

	private string _connectionLostMsg;

	private readonly ILoginService _loginService = loginService;

	private readonly ICryptSecurityService _cryptSecurityService = cryptSecurityService;

	public async Task<GetUserTransferResponseListColibriResponse> GetDestinationAccountsByUserAsync()
	{
		_connectionLostMsg = TextResourceProvider.GetCopy("MGTECS");
		GetUserTransferResponseListColibriResponse response = new GetUserTransferResponseListColibriResponse();
		try
		{
			HttpClient httpColibriClient = await _colibriClientService.GetHttpColibriClientConfigAsync();
			string text = "/Transfer/GetAccountsDestinationByUserId?userId=" + Uri.EscapeDataString((await SecureStorage.Default.GetAsync("Sub")) ?? string.Empty);
			using HttpResponseMessage result = await httpColibriClient.GetAsync(text);
			result.EnsureSuccessStatusCode();
			string text2 = await result.Content.ReadAsStringAsync();
			_logService.LogInformation("GetDestinationAccountsByUserAsync", "Response: " + JsonConvert.SerializeObject(text2));
			if (!string.IsNullOrEmpty(text2) && JsonValidator.IsValidJson<GetUserTransferResponseListColibriResponse>(text2))
			{
				response = JsonConvert.DeserializeObject<GetUserTransferResponseListColibriResponse>(text2);
			}
		}
		catch (HttpRequestException ex) when (ex.StatusCode == HttpStatusCode.InternalServerError)
		{
			_logService.LogError("GetDestinationAccountsByUserAsync", ex);
			await SessionManager.Instance.LogOutSessionAsync(LogoutType.ColibriClientInternalServerError);
		}
		catch (HttpRequestException ex2) when (ex2.StatusCode == HttpStatusCode.Unauthorized)
		{
			_logService.LogError("GetDestinationAccountsByUserAsync", ex2);
			await SessionManager.Instance.LogOutSessionAsync(LogoutType.ColibriClientTokenUnauthorized);
		}
		catch (WebException exception)
		{
			_logService.LogError("GetDestinationAccountsByUserAsync", exception);
			await _alertService.ShowToastAsync(_connectionLostMsg);
		}
		catch (Exception exception2)
		{
			_logService.LogError("GetDestinationAccountsByUserAsync", exception2);
		}
		return response;
	}

	public async Task<TransferResponseColibriResponse> TransferC2CAsync(string originAccount, string destinationAccount, decimal amount, string concept)
	{
		_connectionLostMsg = TextResourceProvider.GetCopy("MGTECS");
		TransferResponseColibriResponse response = new TransferResponseColibriResponse();
		try
		{
			ResponseBaseSso responseBaseSso = await AuthenticateUserAsync();
			if (!responseBaseSso.Success)
			{
				response.Errors = new List<ColibriError>(1)
				{
					new ColibriError
					{
						Code = "AuthenticationFailed",
						Message = "No se pudo autenticar al usuario para realizar la transferencia. Por favor, intenta iniciar sesión nuevamente."
					}
				};
				return response;
			}
			TransferRequest request = new TransferRequest
			{
				OriginAccountNumber = originAccount,
				DestinationAccountNumber = destinationAccount,
				Amount = (double)amount,
				Concept = concept
			};
			HttpClient httpClient = await _colibriClientService.GetHttpColibriClientConfigAsync("ColibriClientExtended", responseBaseSso.BearerToken);
			string text = "/Transfer/C2C";
			using HttpResponseMessage result = await httpClient.PostAsync(text, new StringContent(JsonConvert.SerializeObject(request), Encoding.UTF8, "application/json"));
			_logService.LogInformation("TransferC2CAsync", "Request: " + JsonConvert.SerializeObject(request));
			string text2 = await result.Content.ReadAsStringAsync();
			_logService.LogInformation("TransferC2CAsync", "Respuesta (x_correlation_id: ) \nResponse: " + JsonConvert.SerializeObject(text2));
			if (!string.IsNullOrEmpty(text2) && JsonValidator.IsValidJson<TransferResponseColibriResponse>(text2))
			{
				response = JsonConvert.DeserializeObject<TransferResponseColibriResponse>(text2);
			}
		}
		catch (TaskCanceledException ex) when (ex.InnerException is TimeoutException)
		{
			_logService.LogError("TransferC2CAsync", ex);
			response.Errors = new List<ColibriError>(1)
			{
				new ColibriError
				{
					Code = "Timeout",
					Message = "La transferencia ha tardado más de lo esperado. Por favor, verifica el estado de tu transacción."
				}
			};
		}
		catch (TaskCanceledException exception)
		{
			_logService.LogError("TransferC2CAsync", exception);
			response.Errors = new List<ColibriError>(1)
			{
				new ColibriError
				{
					Code = "Timeout",
					Message = "La transferencia fue cancelada por timeout. Verifica tu conexión e intenta nuevamente."
				}
			};
		}
		catch (TimeoutRejectedException exception2)
		{
			_logService.LogError("TransferC2CAsync", exception2);
			response.Errors = new List<ColibriError>(1)
			{
				new ColibriError
				{
					Code = "Timeout",
					Message = "Tiempo de espera agotado. La transferencia podría estar en proceso. Consulta tu estado de cuenta."
				}
			};
		}
		catch (HttpRequestException ex2) when (ex2.StatusCode == HttpStatusCode.RequestTimeout)
		{
			_logService.LogError("TransferC2CAsync", ex2);
			response.Errors = new List<ColibriError>(1)
			{
				new ColibriError
				{
					Code = "Timeout",
					Message = "El servidor no respondió a tiempo. Por favor, intenta nuevamente."
				}
			};
		}
		catch (HttpRequestException ex3) when (ex3.StatusCode == HttpStatusCode.InternalServerError)
		{
			_logService.LogError("TransferC2CAsync", ex3);
			await SessionManager.Instance.LogOutSessionAsync(LogoutType.ColibriClientInternalServerError);
		}
		catch (HttpRequestException ex4) when (ex4.StatusCode == HttpStatusCode.Unauthorized)
		{
			_logService.LogError("TransferC2CAsync", ex4);
			await SessionManager.Instance.LogOutSessionAsync(LogoutType.ColibriClientTokenUnauthorized);
		}
		catch (WebException exception3)
		{
			_logService.LogError("TransferC2CAsync", exception3);
			await _alertService.ShowToastAsync(_connectionLostMsg);
		}
		catch (Exception exception4)
		{
			_logService.LogError("TransferC2CAsync", exception4);
		}
		return response;
	}

	public async Task<BooleanColibriResponse> SaveDestinationAccountAsync(string destinationAccount, string nickName)
	{
		_connectionLostMsg = TextResourceProvider.GetCopy("MGTECS");
		BooleanColibriResponse response = new BooleanColibriResponse();
		try
		{
			HttpClient httpColibriClient = await _colibriClientService.GetHttpColibriClientConfigAsync();
			string path = "/Transfer/RegisterDestinationAccount";
			string userID = await SecureStorage.Default.GetAsync("SubscriptionId");
			RegisterDestinationAccountRequest value = new RegisterDestinationAccountRequest
			{
				DestinationAccountNumber = destinationAccount,
				Alias = nickName,
				UserID = userID
			};
			_logService.LogInformation("SaveDestinationAccountAsync", "Request - Request: " + JsonConvert.SerializeObject(value));
			using HttpResponseMessage result = await httpColibriClient.PostAsync(path, new StringContent(JsonConvert.SerializeObject(value), Encoding.UTF8, "application/json"));
			result.EnsureSuccessStatusCode();
			string text = await result.Content.ReadAsStringAsync();
			_logService.LogInformation("SaveDestinationAccountAsync", "Response: " + JsonConvert.SerializeObject(text));
			if (!string.IsNullOrEmpty(text) && JsonValidator.IsValidJson<BooleanColibriResponse>(text))
			{
				response = JsonConvert.DeserializeObject<BooleanColibriResponse>(text);
			}
		}
		catch (HttpRequestException ex) when (ex.StatusCode == HttpStatusCode.InternalServerError)
		{
			_logService.LogError("SaveDestinationAccountAsync", ex);
			await SessionManager.Instance.LogOutSessionAsync(LogoutType.ColibriClientInternalServerError);
		}
		catch (HttpRequestException ex2) when (ex2.StatusCode == HttpStatusCode.Unauthorized)
		{
			_logService.LogError("SaveDestinationAccountAsync", ex2);
			await SessionManager.Instance.LogOutSessionAsync(LogoutType.ColibriClientTokenUnauthorized);
		}
		catch (WebException exception)
		{
			_logService.LogError("SaveDestinationAccountAsync", exception);
			await _alertService.ShowToastAsync(_connectionLostMsg);
		}
		catch (Exception exception2)
		{
			_logService.LogError("SaveDestinationAccountAsync", exception2);
		}
		return response;
	}

	public async Task<PocketTransferResponse> TransferPocketAsync(string mainAccount, string fromIdentifier, string toIdentifier, decimal amount, string concept)
	{
		_connectionLostMsg = TextResourceProvider.GetCopy("MGTECS");
		PocketTransferResponse response = new PocketTransferResponse();
		try
		{
			HttpClient httpColibriClient = await _colibriClientService.GetHttpColibriClientConfigAsync("ColibriClientExtended");
			string correlationId = string.Empty;
			if (httpColibriClient.DefaultRequestHeaders.Contains("x-correlation-id"))
			{
				correlationId = string.Join(",", httpColibriClient.DefaultRequestHeaders.GetValues("x-correlation-id"));
			}
			string idempotencyKey = Guid.NewGuid().ToString("N");
			if (httpColibriClient.DefaultRequestHeaders.Contains("x-idempotency-key"))
			{
				httpColibriClient.DefaultRequestHeaders.Remove("x-idempotency-key");
			}
			httpColibriClient.DefaultRequestHeaders.Add("x-idempotency-key", idempotencyKey);
			string userId = await SecureStorage.Default.GetAsync("Sub");
			PocketTransferRequest value = new PocketTransferRequest
			{
				MainAccount = mainAccount,
				Transfer = new PocketTransferBody
				{
					From = new PocketTransferIdentifier
					{
						Identifier = fromIdentifier
					},
					To = new PocketTransferIdentifier
					{
						Identifier = toIdentifier
					}
				},
				Amount = amount,
				Concept = concept,
				UserId = userId
			};
			_logService.LogInformation("TransferPocketAsync", $"Solicitud (x_correlation_id: {correlationId}, x-idempotency-key: {idempotencyKey}) \nRequest: {JsonConvert.SerializeObject(value)}");
			using HttpResponseMessage result = await httpColibriClient.PostAsync("/Pocket/transfer", new StringContent(JsonConvert.SerializeObject(value), Encoding.UTF8, "application/json"));
			string text = await result.Content.ReadAsStringAsync();
			_logService.LogInformation("TransferPocketAsync", $"Respuesta (x_correlation_id: {correlationId}) StatusCode: {(int)result.StatusCode} \nResponse: {JsonConvert.SerializeObject(text)}");
			if (!string.IsNullOrEmpty(text) && JsonValidator.IsValidJson<PocketTransferResponse>(text))
			{
				response = JsonConvert.DeserializeObject<PocketTransferResponse>(text);
			}
		}
		catch (HttpRequestException ex) when (ex.StatusCode == HttpStatusCode.InternalServerError)
		{
			_logService.LogError("TransferPocketAsync", ex);
			await SessionManager.Instance.LogOutSessionAsync(LogoutType.ColibriClientInternalServerError);
		}
		catch (HttpRequestException ex2) when (ex2.StatusCode == HttpStatusCode.Unauthorized)
		{
			_logService.LogError("TransferPocketAsync", ex2);
			await SessionManager.Instance.LogOutSessionAsync(LogoutType.ColibriClientTokenUnauthorized);
		}
		catch (WebException exception)
		{
			_logService.LogError("TransferPocketAsync", exception);
			await _alertService.ShowToastAsync(_connectionLostMsg);
		}
		catch (Exception exception2)
		{
			_logService.LogError("TransferPocketAsync", exception2);
		}
		return response;
	}

	private async Task<ResponseBaseSso> AuthenticateUserAsync(string grantTypeConfigKey = "SSOConfig:TransferCardToCard:GrantType")
	{
		ResponseBaseSso response = new ResponseBaseSso();
		try
		{
			Task<string?> emailTask = SecureStorage.Default.GetAsync("EmailKey");
			Task<string?> encryptedTextTask = SecureStorage.Default.GetAsync("UserSecretKey");
			InlineArray2<Task<string>> buffer = default;
			buffer[0] = emailTask;
			buffer[1] = encryptedTextTask;
			await Task.WhenAll<string>(buffer);
			string result = emailTask.Result;
			string result2 = encryptedTextTask.Result;
			string text = _cryptSecurityService.Decrypt(result2);
			if (!EmailValidator.ValidEmail(result) || string.IsNullOrEmpty(text))
			{
				return response;
			}
			response = await _loginService.LogInAsync(result, text, grantTypeConfigKey);
			if (response.Success)
			{
				await SecureStorage.Default.SetAsync("AccessTokenKey", response.BearerToken);
				await SecureStorage.Default.SetAsync("RefreshTokenKey", response.RefreshToken);
			}
		}
		catch (Exception exception)
		{
			_logService.LogError("AuthenticateUserAsync", exception);
		}
		return response;
	}
}
