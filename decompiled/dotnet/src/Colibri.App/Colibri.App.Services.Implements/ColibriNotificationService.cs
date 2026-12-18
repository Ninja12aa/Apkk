using System;
using Broxel.Firebase.Models.DTOs;
using Colibri.App.AppServices.Contracts;
using Colibri.App.Models.ColibriClient;
using Colibri.App.Services.Contracts;
using Colibri.Models.Enums;
using Colibri.Models.Responses;
using Newtonsoft.Json;

namespace Colibri.App.Services.Implements;

public class ColibriNotificationService(IAccountLogicService accountService, ICardLogicService cardLogicService, IMovementLogicService movementsService, ILogService logService) : IColibriNotificationService
{
	private readonly ILogService _logService = logService;

	private readonly IAccountLogicService _accountLogicServices = accountService;

	private readonly ICardLogicService _cardLogicService = cardLogicService;

	private readonly IMovementLogicService _movementLogicServices = movementsService;

	public void OnSignalRMessageReceived(object sender, string e)
	{
		try
		{
			ResponseBaseColibri responseBaseColibri = JsonConvert.DeserializeObject<ResponseBaseColibri>(e);
			if (responseBaseColibri == null)
			{
				return;
			}
			OperationType operationType = Enum.Parse<OperationType>(responseBaseColibri.Operation.ToString());
			if (operationType == OperationType.GetBalance)
			{
				BalanceResponse balanceResponse = JsonConvert.DeserializeObject<BalanceResponse>(e);
				if (balanceResponse != null)
				{
					responseBaseColibri.Json = JsonConvert.SerializeObject(balanceResponse.Data);
				}
			}
			ServiceResponseMappingByOperation(operationType, responseBaseColibri);
		}
		catch (Exception exception)
		{
			_logService.LogError("OnSignalRMessageReceived", exception);
		}
	}

	public void OnFcmMessageReceived(object sender, NotificationPayload payload)
	{
		try
		{
			if (payload == null)
			{
				return;
			}
			_logService.LogInformation("OnFcmMessageReceived", $"FCM received. Title='{payload.Title}', Body='{payload.Body}'");
			if (payload.Data != null)
			{
				string value2;
				string value3;
				if (payload.Data.TryGetValue("message", out string value) && !string.IsNullOrWhiteSpace(value))
				{
					OnSignalRMessageReceived(sender, value);
				}
				else if (payload.Data.TryGetValue("payload", out value2) && !string.IsNullOrWhiteSpace(value2))
				{
					OnSignalRMessageReceived(sender, value2);
				}
				else if (payload.Data.TryGetValue("data", out value3) && !string.IsNullOrWhiteSpace(value3))
				{
					OnSignalRMessageReceived(sender, value3);
				}
			}
		}
		catch (Exception exception)
		{
			_logService.LogError("OnFcmMessageReceived", exception);
		}
	}

	private void ServiceResponseMappingByOperation(OperationType operation, ResponseBaseColibri response)
	{
		if (response == null)
		{
			return;
		}
		try
		{
			string name = Enum.GetName(operation);
			string text = JsonConvert.SerializeObject(response);
			_logService.LogInformation("ServiceResponseMappingByOperation", "Se recibió respuesta de operación: " + name + ", datos: " + text);
			switch (operation)
			{
			case OperationType.GetAccount:
			case OperationType.GetAccounts:
			{
				DataColibri<GetAccountsResponse> dataColibri = JsonConvert.DeserializeObject<DataColibri<GetAccountsResponse>>(response.Json);
				_accountLogicServices.GetAccountsResponseAsync(dataColibri.Data);
				break;
			}
			case OperationType.GetBalance:
			{
				GetBalanceResponse response3 = JsonConvert.DeserializeObject<GetBalanceResponse>(response.Json);
				_accountLogicServices.GetBalanceResponseAsync(response3);
				break;
			}
			case OperationType.GetCardStatus:
			{
				DataColibri<GetCardStatusResponse> response2 = JsonConvert.DeserializeObject<DataColibri<GetCardStatusResponse>>(response.Json);
				_cardLogicService.GetCardOpStatusResponseAsync(response2);
				break;
			}
			case OperationType.GetMovements:
			{
				DataColibri<GetMovementsResponse> responseMovements = JsonConvert.DeserializeObject<DataColibri<GetMovementsResponse>>(response.Json);
				_movementLogicServices.GetMovementsResponse(responseMovements);
				break;
			}
			case OperationType.GetCurrentDayMovements:
			{
				DataColibri<GetMovementsResponse> responseCurrentMovements = JsonConvert.DeserializeObject<DataColibri<GetMovementsResponse>>(response.Json);
				_movementLogicServices.GetCurrentMovementsResponse(responseCurrentMovements);
				break;
			}
			case OperationType.CreateAccount:
			case OperationType.GetCards:
				break;
			}
		}
		catch (Exception exception)
		{
			_logService.LogError("ServiceResponseMappingByOperation", exception);
		}
	}
}
