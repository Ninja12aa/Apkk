using System;
using System.Linq;
using System.Net;
using System.Net.Http;
using System.Text;
using System.Threading.Tasks;
using Colibri.App.AppServices.Contracts;
using Colibri.App.Data;
using Colibri.App.Helpers;
using Colibri.App.Models.ColibriClient;
using Colibri.App.Models.DataBase;
using Colibri.App.Models.Home;
using Colibri.App.Services.Contracts;
using Colibri.ClientRest;
using Colibri.Models.Responses;
using CommunityToolkit.Mvvm.Messaging;
using Microsoft.Maui.Storage;
using Newtonsoft.Json;

namespace Colibri.App.Services.Implements;

internal class CardLogicService(ColibriClientService colibriClientService, LocalDbService localDB, IAlertService alertService, ILogService logService) : ICardLogicService
{
	private readonly ILogService _logService = logService;

	private readonly IAlertService _alertService = alertService;

	private readonly LocalDbService _localDB = localDB;

	private readonly ColibriClientService _colibriClientService = colibriClientService;

	private string _connectionLostMsg;

	public async Task<bool> GetCardOpStatusAsync(GetCardRequest request)
	{
		_connectionLostMsg = TextResourceProvider.GetCopy("MGTECS");
		try
		{
			HttpClient httpColibriClient = await _colibriClientService.GetHttpColibriClientConfigAsync();
			string path = "/Cards/GetCardStatus";
			string subscriptionId = await SecureStorage.Default.GetAsync("SubscriptionId");
			GetCardRequestPublisherRequest value = new GetCardRequestPublisherRequest
			{
				Data = request,
				SubscriptionId = subscriptionId
			};
			_logService.LogInformation("GetCardOpStatusAsync", "Request: " + JsonConvert.SerializeObject(value));
			using HttpResponseMessage result = await httpColibriClient.PostAsync(path, new StringContent(JsonConvert.SerializeObject(value), Encoding.UTF8, "application/json"));
			result.EnsureSuccessStatusCode();
			string text = await result.Content.ReadAsStringAsync();
			_logService.LogInformation("GetCardOpStatusAsync", "Reponse: " + JsonConvert.SerializeObject(text));
			if (!string.IsNullOrEmpty(text) && JsonValidator.IsValidJson<DataColibri<object>>(text))
			{
				return JsonConvert.DeserializeObject<DataColibri<object>>(text)?.Success ?? false;
			}
			return false;
		}
		catch (WebException exception)
		{
			_logService.LogError("GetCardOpStatusAsync", exception);
			await _alertService.ShowToastAsync(_connectionLostMsg);
			return false;
		}
		catch (Exception exception2)
		{
			_logService.LogError("GetCardOpStatusAsync", exception2);
			return false;
		}
	}

	public async Task GetCardOpStatusResponseAsync(DataColibri<GetCardStatusResponse> response)
	{
		try
		{
			if (response == null || (response != null && !response.Success) || (response.Errors != null && response.Errors.Any()) || string.IsNullOrEmpty(response.Data.CodeStatus))
			{
				WeakReferenceMessenger.Default.Send(new CardOpStatus(notAvailable: true));
				return;
			}
			bool _codeStatus = !string.IsNullOrEmpty(response.Data.CodeStatus) && response.Data.CodeStatus.Equals("1");
			TAccount mainAccount = _localDB.GetTable<TAccount>().ToList().Find((TAccount o) => o.Token == response.Data.TokenCard);
			if (mainAccount == null)
			{
				WeakReferenceMessenger.Default.Send(new CardOpStatus(notAvailable: true));
				return;
			}
			mainAccount.CardOpStatus = _codeStatus;
			mainAccount.CardOpStatusDescription = response.Data.DescriptionStatus;
			await _localDB.UpdateItemAsync(mainAccount);
			CardOpStatus cardOpStatus = new CardOpStatus();
			cardOpStatus.CardStatusVisibility = mainAccount.CardStatusVisibilityId == 2;
			cardOpStatus.CanChangeCardStatus = mainAccount.CanChangeCardStatusId == 2;
			cardOpStatus.CardOpStatusUpdated(_codeStatus);
			WeakReferenceMessenger.Default.Send(cardOpStatus);
		}
		catch (Exception exception)
		{
			_logService.LogError("GetCardOpStatusResponseAsync", exception);
		}
	}

	public async Task<BooleanColibriResponse> EnableCardStatusAsync(ChangeCardStatusRequestCore request)
	{
		_connectionLostMsg = TextResourceProvider.GetCopy("MGTECS");
		try
		{
			HttpClient httpClient = await _colibriClientService.GetHttpColibriClientConfigAsync();
			string text = "/Cards/ActivateCardStatus";
			_logService.LogInformation("EnableCardStatusAsync", "Request: " + JsonConvert.SerializeObject(request));
			using HttpResponseMessage result = await httpClient.PostAsync(text, new StringContent(JsonConvert.SerializeObject(request), Encoding.UTF8, "application/json"));
			result.EnsureSuccessStatusCode();
			string text2 = await result.Content.ReadAsStringAsync();
			_logService.LogInformation("EnableCardStatusAsync", "Response: " + JsonConvert.SerializeObject(text2));
			if (!string.IsNullOrEmpty(text2) && JsonValidator.IsValidJson<BooleanColibriResponse>(text2))
			{
				return JsonConvert.DeserializeObject<BooleanColibriResponse>(text2);
			}
			return new BooleanColibriResponse();
		}
		catch (WebException exception)
		{
			_logService.LogError("EnableCardStatusAsync", exception);
			await _alertService.ShowToastAsync(_connectionLostMsg);
			return new BooleanColibriResponse();
		}
		catch (Exception exception2)
		{
			_logService.LogError("EnableCardStatusAsync", exception2);
			return new BooleanColibriResponse();
		}
	}

	public async Task<BooleanColibriResponse> DisableCardStatusAsync(ChangeCardStatusRequestCore request)
	{
		_connectionLostMsg = TextResourceProvider.GetCopy("MGTECS");
		try
		{
			HttpClient httpClient = await _colibriClientService.GetHttpColibriClientConfigAsync();
			_logService.LogInformation("DisableCardStatusAsync", "Request: " + JsonConvert.SerializeObject(request));
			using HttpResponseMessage result = await httpClient.PostAsync("/Cards/LockCardStatus", new StringContent(JsonConvert.SerializeObject(request), Encoding.UTF8, "application/json"));
			result.EnsureSuccessStatusCode();
			string text = await result.Content.ReadAsStringAsync();
			_logService.LogInformation("DisableCardStatusAsync", "Response: " + JsonConvert.SerializeObject(text));
			if (!string.IsNullOrEmpty(text) && JsonValidator.IsValidJson<BooleanColibriResponse>(text))
			{
				return JsonConvert.DeserializeObject<BooleanColibriResponse>(text);
			}
			return new BooleanColibriResponse();
		}
		catch (WebException exception)
		{
			_logService.LogError("DisableCardStatusAsync", exception);
			await _alertService.ShowToastAsync(_connectionLostMsg);
			return new BooleanColibriResponse();
		}
		catch (Exception exception2)
		{
			_logService.LogError("DisableCardStatusAsync", exception2);
			return new BooleanColibriResponse();
		}
	}

	public async Task<bool?> GetAndNotifyCardStatusLoadedAsync(string token)
	{
		TAccount account = _localDB.GetTable<TAccount>().ToList().Find((TAccount o) => o.Token == token);
		if (account.CardOpStatus.HasValue)
		{
			if (!account.CardOpStatus.Value)
			{
				await _alertService.ShowAlertAsync(TextResourceProvider.GetCopy("MGTDC"), TextResourceProvider.GetCopy("MGSDC"), TextResourceProvider.GetCopy("BNTA"), null);
			}
			return account.CardOpStatus;
		}
		return null;
	}
}
