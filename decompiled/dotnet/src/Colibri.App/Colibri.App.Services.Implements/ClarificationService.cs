using System;
using System.Collections.Generic;
using System.Linq;
using System.Net;
using System.Net.Http;
using System.Text;
using System.Threading.Tasks;
using Broxel.Core.Responses;
using Colibri.App.AppServices.Contracts;
using Colibri.App.AppServices.Managers;
using Colibri.App.Data;
using Colibri.App.Helpers;
using Colibri.App.Models.ColibriClient;
using Colibri.App.Models.DataBase;
using Colibri.App.Models.Enums;
using Colibri.App.Models.Home;
using Colibri.App.Services.Contracts;
using Colibri.Models.Enums;
using Colibri.Models.Models.Clarification;
using Colibri.Models.Models.Movements;
using Colibri.Models.Requests;
using Colibri.Models.Responses;
using Microsoft.Extensions.Configuration;
using Newtonsoft.Json;
using Polly.Timeout;

namespace Colibri.App.Services.Implements;

public class ClarificationService(LocalDbService localDB, ILogService logService, IConfiguration configuration, IAlertService alertService) : IClarificationService
{
	private readonly LocalDbService _localDB = localDB;

	private readonly ILogService _logService = logService;

	private readonly IConfiguration _configuration = configuration;

	private readonly ColibriClientService _colibriClientService = ServiceLocator.GetService<ColibriClientService>();

	private readonly IAlertService _alertService = alertService;

	private string _connectionLostMsg;

	public async Task<SendClarificationResponse> SendClarificationAsync(SendClarificationRequest request, TypeOfClarification type)
	{
		_connectionLostMsg = TextResourceProvider.GetCopy("MGTECS");
		SendClarificationResponse response = new SendClarificationResponse();
		try
		{
			HttpClient httpClient = await _colibriClientService.GetHttpColibriClientConfigAsync("ColibriClientExtended");
			string text = "/Movements/SendClarification";
			using HttpResponseMessage result = await httpClient.PostAsync(text, new StringContent(JsonConvert.SerializeObject(request), Encoding.UTF8, "application/json"));
			_logService.LogInformation("SendClarificationAsync", "Request: " + JsonConvert.SerializeObject(request));
			string text2 = await result.Content.ReadAsStringAsync();
			_logService.LogInformation("SendClarificationAsync", "Respuesta (x_correlation_id: ) \nResponse: " + JsonConvert.SerializeObject(text2));
			if (!string.IsNullOrEmpty(text2) && JsonValidator.IsValidJson<SendClarificationResponse>(text2))
			{
				response = JsonConvert.DeserializeObject<SendClarificationResponse>(text2);
			}
		}
		catch (TaskCanceledException ex) when (ex.InnerException is TimeoutException)
		{
			_logService.LogError("SendClarificationAsync", ex);
			response.Error = new SendClarificationError
			{
				TagError = "Timeout",
				NumError = "408",
				Message = "El tiempo de espera de la aclaración ha tardado más de lo esperado. Por favor, verifica el detalle de tu movimiento."
			};
		}
		catch (TaskCanceledException exception)
		{
			_logService.LogError("SendClarificationAsync", exception);
			SendClarificationResponse sendClarificationResponse = response;
			SendClarificationResponse sendClarificationResponse2 = response;
			SendClarificationError sendClarificationError = new SendClarificationError
			{
				TagError = "Timeout",
				NumError = "408",
				Message = "La aclaración fue cancelada por timeout. Verifica tu conexión e intenta nuevamente."
			};
			SendClarificationError error = sendClarificationError;
			sendClarificationResponse2.Error = sendClarificationError;
			sendClarificationResponse.Error = error;
		}
		catch (TimeoutRejectedException exception2)
		{
			_logService.LogError("SendClarificationAsync", exception2);
			response.Error = new SendClarificationError
			{
				TagError = "Timeout",
				NumError = "408",
				Message = "El tiempo de espera de la aclaración ha tardado más de lo esperado. Por favor, verifica el detalle de tu movimiento."
			};
		}
		catch (HttpRequestException ex2) when (ex2.StatusCode == HttpStatusCode.RequestTimeout)
		{
			_logService.LogError("SendClarificationAsync", ex2);
			response.Error = new SendClarificationError
			{
				TagError = "Timeout",
				NumError = "408",
				Message = "El servidor no respondió a tiempo. Por favor, intenta nuevamente."
			};
		}
		catch (HttpRequestException ex3) when (ex3.StatusCode == HttpStatusCode.InternalServerError)
		{
			_logService.LogError("SendClarificationAsync", ex3);
			await SessionManager.Instance.LogOutSessionAsync(LogoutType.ColibriClientInternalServerError);
		}
		catch (HttpRequestException ex4) when (ex4.StatusCode == HttpStatusCode.Unauthorized)
		{
			_logService.LogError("SendClarificationAsync", ex4);
			await SessionManager.Instance.LogOutSessionAsync(LogoutType.ColibriClientTokenUnauthorized);
		}
		catch (WebException exception3)
		{
			_logService.LogError("SendClarificationAsync", exception3);
			await _alertService.ShowToastAsync(_connectionLostMsg);
		}
		catch (Exception exception4)
		{
			_logService.LogError("SendClarificationAsync", exception4);
		}
		return response;
	}

	public TClarificationType GetTipificationByClarificationType(TypeOfClarification type)
	{
		TClarificationType result = new TClarificationType();
		switch (type)
		{
		case TypeOfClarification.DuplicateCharge:
			result = _localDB.GetTable<TClarificationType>().ToList().Find((TClarificationType o) => o.IdType == 223);
			break;
		case TypeOfClarification.WrongCharge:
			result = _localDB.GetTable<TClarificationType>().ToList().Find((TClarificationType o) => o.IdType == 237);
			break;
		case TypeOfClarification.UnrecognizedCharge:
			result = _localDB.GetTable<TClarificationType>().ToList().Find((TClarificationType o) => o.IdType == 230);
			break;
		case TypeOfClarification.PurchaseRejected:
			result = _localDB.GetTable<TClarificationType>().ToList().Find((TClarificationType o) => o.IdType == 234);
			break;
		case TypeOfClarification.ReplacementDueToTheftOrLoss:
			result = _localDB.GetTable<TClarificationType>().ToList().Find((TClarificationType o) => o.IdType == 1431);
			break;
		case TypeOfClarification.AtmWithdrawalUnsuccessful:
			result = _localDB.GetTable<TClarificationType>().ToList().Find((TClarificationType o) => o.IdSubCategory == 221);
			break;
		case TypeOfClarification.AtmWithdrawalUnrecognized:
			result = _localDB.GetTable<TClarificationType>().ToList().Find((TClarificationType o) => o.IdSubCategory == 906);
			break;
		}
		return result;
	}

	public async Task<DataColibri<GetTypesOfClarificationsResponse>> GetTypeOfClarificationsAsync()
	{
		_connectionLostMsg = TextResourceProvider.GetCopy("MGTECS");
		DataColibri<GetTypesOfClarificationsResponse> response = new DataColibri<GetTypesOfClarificationsResponse>();
		try
		{
			HttpClient httpClient = await _colibriClientService.GetHttpColibriClientConfigAsync();
			string text = "/Movements/GetTypeOfClarifications";
			using HttpResponseMessage result = await httpClient.GetAsync(text);
			string text2 = await result.Content.ReadAsStringAsync();
			_logService.LogInformation("GetTypeOfClarificationsAsync", "Respuesta (x_correlation_id: ) \nResponse: " + JsonConvert.SerializeObject(text2));
			if (!string.IsNullOrEmpty(text2) && JsonValidator.IsValidJson<DataColibri<GetTypesOfClarificationsResponse>>(text2))
			{
				response = JsonConvert.DeserializeObject<DataColibri<GetTypesOfClarificationsResponse>>(text2);
			}
		}
		catch (HttpRequestException ex) when (ex.StatusCode == HttpStatusCode.InternalServerError)
		{
			_logService.LogError("GetTypeOfClarificationsAsync", ex);
			await SessionManager.Instance.LogOutSessionAsync(LogoutType.ColibriClientInternalServerError);
		}
		catch (HttpRequestException ex2) when (ex2.StatusCode == HttpStatusCode.Unauthorized)
		{
			_logService.LogError("GetTypeOfClarificationsAsync", ex2);
			await SessionManager.Instance.LogOutSessionAsync(LogoutType.ColibriClientTokenUnauthorized);
		}
		catch (WebException exception)
		{
			_logService.LogError("GetTypeOfClarificationsAsync", exception);
			await _alertService.ShowToastAsync(_connectionLostMsg);
		}
		catch (Exception exception2)
		{
			_logService.LogError("GetTypeOfClarificationsAsync", exception2);
		}
		return response;
	}

	public async Task<DataColibri<GetClarificationResponse>> GetClarificationAsync(GetClarificationRequest request)
	{
		_connectionLostMsg = TextResourceProvider.GetCopy("MGTECS");
		DataColibri<GetClarificationResponse> response = new DataColibri<GetClarificationResponse>();
		try
		{
			HttpClient httpClient = await _colibriClientService.GetHttpColibriClientConfigAsync();
			string text = "/Movements/GetClarification";
			using HttpResponseMessage result = await httpClient.PostAsync(text, new StringContent(JsonConvert.SerializeObject(request), Encoding.UTF8, "application/json"));
			_logService.LogInformation("GetClarificationAsync", "Solicitud (x_correlation_id: ) - Request: " + JsonConvert.SerializeObject(request));
			string text2 = await result.Content.ReadAsStringAsync();
			_logService.LogInformation("GetClarificationAsync", "Respuesta (x_correlation_id: ) \nResponse: " + JsonConvert.SerializeObject(text2));
			if (!string.IsNullOrEmpty(text2) && JsonValidator.IsValidJson<DataColibri<GetClarificationResponse>>(text2))
			{
				response = JsonConvert.DeserializeObject<DataColibri<GetClarificationResponse>>(text2);
			}
		}
		catch (HttpRequestException ex) when (ex.StatusCode == HttpStatusCode.InternalServerError)
		{
			_logService.LogError("GetClarificationAsync", ex);
			await SessionManager.Instance.LogOutSessionAsync(LogoutType.ColibriClientInternalServerError);
		}
		catch (HttpRequestException ex2) when (ex2.StatusCode == HttpStatusCode.Unauthorized)
		{
			_logService.LogError("GetClarificationAsync", ex2);
			await SessionManager.Instance.LogOutSessionAsync(LogoutType.ColibriClientTokenUnauthorized);
		}
		catch (WebException exception)
		{
			_logService.LogError("GetClarificationAsync", exception);
			await _alertService.ShowToastAsync(_connectionLostMsg);
		}
		catch (Exception exception2)
		{
			_logService.LogError("GetClarificationAsync", exception2);
		}
		return response;
	}

	public async Task<(bool, Clarification, bool)> ValidateExistingClarificationAsync(string accountNumber, string authorizationNumber, decimal? amount, DateTime? date, TypeOfClarification? typeOfClarification)
	{
		bool available = await GetTypeOfClarificationsAvailableAsync(typeOfClarification);
		DataColibri<GetClarificationResponse> dataColibri = await GetClarificationAsync(new GetClarificationRequest
		{
			AccountNumber = accountNumber,
			Authorization = authorizationNumber,
			Amount = amount,
			MovementDate = date
		});
		if (dataColibri.Success)
		{
			GetClarificationResponse data = dataColibri.Data;
			if (data != null && data.Clarifications?.Count > 0)
			{
				if (typeOfClarification == TypeOfClarification.ReplacementDueToTheftOrLoss)
				{
					return (true, dataColibri.Data.Clarifications.Find((Clarification o) => o.OpsTypeId == 1431), available);
				}
				return (true, dataColibri.Data.Clarifications.Find((Clarification o) =>
				{
					if (o.Authorization == authorizationNumber && o.Amount == amount)
					{
						DateTime? movementDate = o.MovementDate;
						DateTime? dateTime = date;
						if (movementDate.HasValue != dateTime.HasValue)
						{
							return false;
						}
						if (!movementDate.HasValue)
						{
							return true;
						}
						return movementDate.GetValueOrDefault() == dateTime.GetValueOrDefault();
					}
					return false;
				}), available);
			}
		}
		return (false, null, available);
	}

	public (Colibri.Models.Enums.MovementActionType?, string) ValidateExistingFolioAsync(Movement movement)
	{
		if (!string.IsNullOrEmpty(movement.FolioClarification))
		{
			return (Colibri.Models.Enums.MovementActionType.Clarification, movement.FolioClarification);
		}
		if (!string.IsNullOrEmpty(movement.FolioExpense))
		{
			return (Colibri.Models.Enums.MovementActionType.Expense, movement.FolioExpense);
		}
		return (null, string.Empty);
	}

	public async Task GetAndSaveActionsToMovementAsync()
	{
		await SaveClarificationTypeLocallyAsync();
	}

	private async Task<bool> GetTypeOfClarificationsAvailableAsync(TypeOfClarification? typeOfClarification)
	{
		List<TClarificationType> list = await SaveClarificationTypeLocallyAsync();
		if (list == null || list.Count == 0)
		{
			return false;
		}
		if (typeOfClarification == TypeOfClarification.ReplacementDueToTheftOrLoss)
		{
			return list.Exists((TClarificationType o) => o.IdType == 1431);
		}
		return list.Exists((TClarificationType o) => o.IdType != 1431);
	}

	private async Task<List<TClarificationType>> SaveClarificationTypeLocallyAsync()
	{
		double.TryParse(_configuration["ClarificationConfig:MinToUpdCatClarificationType"], out var result);
		string lastUpdateDate = _localDB.GetTable<TSettings>().ToList().Find((TSettings tSettings2) => tSettings2.Key == "LastUpdateTypeOfClarifications")?.Value;
		if (DateTime.TryParse(lastUpdateDate, CultureProvider.GetDefaultCultureInfoApp(), out var dateTime))
		{
			dateTime = dateTime.AddMinutes(result);
		}
		_logService.LogInformation("SaveClarificationTypeLocallyAsync", "Ultima fecha de actualización: " + lastUpdateDate + " - Siguiente fecha: " + dateTime);
		if (string.IsNullOrEmpty(lastUpdateDate) || DateTime.Now > dateTime)
		{
			lastUpdateDate = DateTime.Now.ToString();
			DataColibri<GetTypesOfClarificationsResponse> response = await GetTypeOfClarificationsAsync();
			if (response.Success)
			{
				GetTypesOfClarificationsResponse data = response.Data;
				if (data != null && data.TypesOfClarifications?.Count > 0)
				{
					await _localDB.DeleteAllItemsAsync<TClarificationType>();
					foreach (ClarificationType item in response.Data?.TypesOfClarifications)
					{
						await _localDB.InsertItemAsync(new TClarificationType
						{
							ClarificationTypeId = item.ClarificationTypeId,
							Description = item.Description,
							Detail = item.Detail,
							IdCategory = item.IdCategory,
							IdSubCategory = item.IdSubCategory,
							IdType = item.IdType,
							ActionTypeId = item.ActionTypeId.Value,
							ActionTypeDescription = item.DescriptionAction
						});
					}
					TSettings o = new TSettings
					{
						Key = "LastUpdateTypeOfClarifications",
						Value = lastUpdateDate
					};
					TSettings tSettings = _localDB.GetTable<TSettings>().First((TSettings ts) => ts.Key == "LastUpdateTypeOfClarifications");
					if (!string.IsNullOrEmpty(tSettings.Key))
					{
						await _localDB.UpdateItemAsync(o);
					}
					else
					{
						await _localDB.InsertItemAsync(o);
					}
					_logService.LogInformation("SaveClarificationTypeLocallyAsync", "Se actualizó el catálogo correctamente.");
				}
			}
		}
		return _localDB.GetTable<TClarificationType>().ToList();
	}
}
