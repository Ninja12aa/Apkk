using System;
using System.Collections.Generic;
using System.Globalization;
using System.Linq;
using System.Net;
using System.Net.Http;
using System.Text;
using System.Threading.Tasks;
using Colibri.App.AppServices.Contracts;
using Colibri.App.Helpers;
using Colibri.App.Models.ColibriClient;
using Colibri.App.Models.Home;
using Colibri.App.Services.Contracts;
using Colibri.ClientRest;
using Colibri.Models.Responses;
using CommunityToolkit.Mvvm.Messaging;
using Microsoft.Maui.Storage;
using Newtonsoft.Json;

namespace Colibri.App.Services.Implements;

internal class MovementLogicService(ColibriClientService colibriClientService, ILogService logService, IAlertService alertService) : IMovementLogicService
{
	private readonly ILogService _logService = logService;

	private readonly IAlertService _alertService = alertService;

	private readonly ColibriClientService _colibriClientService = colibriClientService;

	public async Task<bool> GetMovementsCurrentDayAsync(Account currentAccount)
	{
		try
		{
			HttpClient httpColibriClient = await _colibriClientService.GetHttpColibriClientConfigAsync();
			string path = "/Movements/GetCurrentDayMovements";
			string subscriptionId = await SecureStorage.Default.GetAsync("SubscriptionId");
			GetCurrentDayMovementsRequestPublisherRequest value = new GetCurrentDayMovementsRequestPublisherRequest
			{
				Data = new GetCurrentDayMovementsRequest
				{
					AccountNumber = currentAccount.AccountNumber
				},
				SubscriptionId = subscriptionId
			};
			_logService.LogInformation("GetMovementsCurrentDayAsync", "Request: " + JsonConvert.SerializeObject(value));
			using HttpResponseMessage result = await httpColibriClient.PostAsync(path, new StringContent(JsonConvert.SerializeObject(value), Encoding.UTF8, "application/json"));
			result.EnsureSuccessStatusCode();
			string text = await result.Content.ReadAsStringAsync();
			_logService.LogInformation("GetMovementsCurrentDayAsync", "Response: " + JsonConvert.SerializeObject(text));
			if (!string.IsNullOrEmpty(text) && JsonValidator.IsValidJson<DataColibri<bool>>(text))
			{
				return JsonConvert.DeserializeObject<DataColibri<bool>>(text)?.Data ?? false;
			}
			return false;
		}
		catch (WebException exception)
		{
			_logService.LogError("GetMovementsCurrentDayAsync", exception);
			await _alertService.ShowToastAsync(TextResourceProvider.GetCopy("MGTECS"));
			return false;
		}
		catch (Exception exception2)
		{
			_logService.LogError("GetMovementsCurrentDayAsync", exception2);
			return false;
		}
	}

	public async Task<bool> GetMovementsAsync(Account currentAccount, DateTime dateFrom, DateTime dateTo)
	{
		try
		{
			HttpClient httpColibriClient = await _colibriClientService.GetHttpColibriClientConfigAsync();
			string subscriptionId = await SecureStorage.Default.GetAsync("SubscriptionId");
			GetMovementsRequestPublisherRequest value = new GetMovementsRequestPublisherRequest
			{
				Data = new GetMovementsRequest
				{
					AccountNumber = currentAccount.AccountNumber,
					StartDate = GetStartOfDay(dateFrom),
					EndDate = GetEndOfDay(dateTo)
				},
				SubscriptionId = subscriptionId
			};
			_logService.LogInformation("GetMovementsAsync", "Request: " + JsonConvert.SerializeObject(value) + ")");
			using HttpResponseMessage result = await httpColibriClient.PostAsync("/Movements/GetMovements", new StringContent(JsonConvert.SerializeObject(value), Encoding.UTF8, "application/json"));
			result.EnsureSuccessStatusCode();
			string text = await result.Content.ReadAsStringAsync();
			_logService.LogInformation("GetMovementsAsync", "Response: " + JsonConvert.SerializeObject(text));
			if (!string.IsNullOrEmpty(text) && JsonValidator.IsValidJson<DataColibri<object>>(text))
			{
				return JsonConvert.DeserializeObject<DataColibri<object>>(text)?.Success ?? false;
			}
			return false;
		}
		catch (WebException exception)
		{
			_logService.LogError("GetMovementsAsync", exception);
			await _alertService.ShowToastAsync(TextResourceProvider.GetCopy("MGTECS"));
			return false;
		}
		catch (Exception exception2)
		{
			_logService.LogError("GetMovementsAsync", exception2);
			return false;
		}
	}

	public void GetMovementsResponse(DataColibri<GetMovementsResponse> responseMovements)
	{
		MoreMovements moreMovements = new MoreMovements();
		try
		{
			if (responseMovements.Data != null && responseMovements.Data?.ListOperations != null)
			{
				List<Operations> listOperations = responseMovements.Data.ListOperations;
				if (listOperations == null || listOperations.Count != 0)
				{
					List<Movement> moreMovementsList = responseMovements.Data.ListOperations.Select((Operations o) => new Movement
					{
						Date = new CultureInfo("es-MX", useUserOverride: false).TextInfo.ToTitleCase(o.MovementDate.ToString("dd MMMM yyyy")),
						DateTime = o.MovementDate,
						Title = o.TransactionType,
						Description = o.MovementDescription,
						Balance = decimal.Parse(o.Amount),
						MovementType = o.MovementType,
						AutorizationNumber = o.AuthorizationNumber,
						BalanceFmt = decimal.Parse(o.Amount).ToString("C", CultureProvider.GetCultureInfoMX()),
						Status = o?.Status,
						IsItalic = (o.Status != null && o.Status.Code.Equals("2")),
						ProcessorTransaccionID = o.ProcessorTransaccionID,
						AllowsClarification = o.AllowsClarification,
						ClarificationTypeAllowed = o.ClarificationTypeAllowed,
						Currency = o.Currency,
						FolioClarification = o.FolioClarification,
						ClarificationTypeId = o.ClarificationTypeId,
						FolioExpense = o.FolioExpense,
						PocketCode = o.PocketCode,
						PocketName = o.PocketName
					}).ToList();
					moreMovements.MoreMovementsList = moreMovementsList;
					WeakReferenceMessenger.Default.Send(moreMovements);
					return;
				}
			}
			moreMovements.Error = TextResourceProvider.GetCopy("MGTNMM");
			WeakReferenceMessenger.Default.Send(moreMovements);
			_logService.LogInformation("GetMovementsResponse", moreMovements.Error);
		}
		catch (Exception exception)
		{
			moreMovements.Error = TextResourceProvider.GetCopy("MGTNA");
			WeakReferenceMessenger.Default.Send(moreMovements);
			_logService.LogError("GetMovementsResponse", exception);
		}
	}

	public void GetCurrentMovementsResponse(DataColibri<GetMovementsResponse> responseCurrentMovements)
	{
		CurrentMovements currentMovements = new CurrentMovements();
		try
		{
			if (responseCurrentMovements.Data != null && responseCurrentMovements.Data?.ListOperations != null)
			{
				GetMovementsResponse data = responseCurrentMovements.Data;
				if (data == null || data.ListOperations.Count != 0)
				{
					List<Movement> currentMovementsList = responseCurrentMovements.Data.ListOperations.Select((Operations o) => new Movement
					{
						Date = new CultureInfo("es-MX", useUserOverride: false).TextInfo.ToTitleCase(o.MovementDate.ToString("dd MMMM yyyy")),
						DateTime = o.MovementDate,
						Title = o.TransactionType,
						Description = o.MovementDescription,
						Balance = decimal.Parse(o.Amount),
						MovementType = o.MovementType,
						AutorizationNumber = o.AuthorizationNumber,
						BalanceFmt = decimal.Parse(o.Amount).ToString("C", CultureProvider.GetCultureInfoMX()),
						Status = o.Status,
						IsItalic = o.Status.Code.Equals("2"),
						ProcessorTransaccionID = o.ProcessorTransaccionID,
						AllowsClarification = o.AllowsClarification,
						IsMovementOfTheDay = true,
						Currency = o.Currency,
						PocketCode = o.PocketCode,
						PocketName = o.PocketName
					}).ToList();
					currentMovements.CurrentMovementsList = currentMovementsList;
					WeakReferenceMessenger.Default.Send(currentMovements);
					return;
				}
			}
			currentMovements.Error = TextResourceProvider.GetCopy("MGTNMT");
			WeakReferenceMessenger.Default.Send(currentMovements);
			_logService.LogInformation("GetCurrentMovementsResponse", currentMovements.Error);
		}
		catch (Exception exception)
		{
			currentMovements.Error = TextResourceProvider.GetCopy("MGTNA");
			WeakReferenceMessenger.Default.Send(currentMovements);
			_logService.LogError("GetCurrentMovementsResponse", exception);
		}
	}

	private static DateTime GetStartOfDay(DateTime date)
	{
		return date.Date;
	}

	private static DateTime GetEndOfDay(DateTime date)
	{
		return date.Date.AddDays(1.0).AddTicks(-1L);
	}
}
