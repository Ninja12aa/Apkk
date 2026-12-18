using System;
using System.Collections.Generic;
using System.Linq;
using System.Net;
using System.Net.Http;
using System.Text;
using System.Threading.Tasks;
using Colibri.App.AppServices.Contracts;
using Colibri.App.AppServices.Managers;
using Colibri.App.Data;
using Colibri.App.Helpers;
using Colibri.App.Models.ColibriClient;
using Colibri.App.Models.DataBase;
using Colibri.App.Models.Enums;
using Colibri.App.Models.Home;
using Colibri.App.Models.Mappers;
using Colibri.App.Services.Contracts;
using Colibri.ClientRest;
using Colibri.Models.Enums;
using Colibri.Models.Models.Accounts;
using Colibri.Models.Models.Cards;
using Colibri.Models.Responses;
using CommunityToolkit.Mvvm.Messaging;
using Microsoft.Maui.Storage;
using Newtonsoft.Json;

namespace Colibri.App.Services.Implements;

internal class AccountLogicService(ColibriClientService colibriClientService, LocalDbService localDB, ILogService logService, IAlertService alertService) : IAccountLogicService
{
	private readonly ILogService _logService = logService;

	private readonly IAlertService _alertService = alertService;

	private readonly LocalDbService _localDB = localDB;

	private readonly ColibriClientService _colibriClientService = colibriClientService;

	private string _connectionLostMsg;

	public async Task<bool> GetAccountAsync()
	{
		_connectionLostMsg = TextResourceProvider.GetCopy("MGTECS");
		try
		{
			HttpClient httpColibriClient = await _colibriClientService.GetHttpColibriClientConfigAsync();
			string path = "/Accounts/GetAccounts";
			string sub = await SecureStorage.Default.GetAsync("Sub");
			string userName = await SecureStorage.Default.GetAsync("EmailKey");
			string subscriptionId = await SecureStorage.Default.GetAsync("SubscriptionId");
			GetAccountRequestPublisherRequest value = new GetAccountRequestPublisherRequest
			{
				Data = new GetAccountRequest
				{
					UserId = sub,
					UserName = userName
				},
				SubscriptionId = subscriptionId
			};
			_logService.LogInformation("GetAccountAsync", "Request: " + JsonConvert.SerializeObject(value));
			using HttpResponseMessage result = await httpColibriClient.PostAsync(path, new StringContent(JsonConvert.SerializeObject(value), Encoding.UTF8, "application/json"));
			string text = await result.Content.ReadAsStringAsync();
			_logService.LogInformation("GetAccountAsync", "Response: " + JsonConvert.SerializeObject(text));
			if (!string.IsNullOrEmpty(text) && JsonValidator.IsValidJson<DataColibri<object>>(text))
			{
				return JsonConvert.DeserializeObject<DataColibri<object>>(text)?.Success ?? false;
			}
			return false;
		}
		catch (HttpRequestException ex) when (ex.StatusCode == HttpStatusCode.InternalServerError)
		{
			_logService.LogError("GetAccountAsync", ex);
			await SessionManager.Instance.LogOutSessionAsync(LogoutType.ColibriClientInternalServerError);
			return false;
		}
		catch (HttpRequestException ex2) when (ex2.StatusCode == HttpStatusCode.Unauthorized)
		{
			_logService.LogError("GetAccountAsync", ex2);
			await SessionManager.Instance.LogOutSessionAsync(LogoutType.ColibriClientTokenUnauthorized);
			return false;
		}
		catch (WebException exception)
		{
			_logService.LogError("GetAccountAsync", exception);
			await _alertService.ShowToastAsync(_connectionLostMsg);
			return false;
		}
		catch (Exception exception2)
		{
			_logService.LogError("GetAccountAsync", exception2);
			await SessionManager.Instance.LogOutSessionAsync(LogoutType.ColibriClientError);
			return false;
		}
	}

	public async Task GetAccountsResponseAsync(GetAccountsResponse response)
	{
		_ = 1;
		try
		{
			if (response.Accounts != null && response.Accounts.Count > 0)
			{
				await GetConfigByUserAsync(response);
				foreach (Colibri.Models.Models.Accounts.Account _account in response.Accounts)
				{
					int i = 0;
					foreach (Colibri.Models.Models.Cards.Card card in _account.Cards)
					{
						string assetImageUrl = CardImageUrlBuilder.GenerateUrl(card.CustomerKey, card.Product?.ProductCode, card.Product?.AffinityCode);
						string assetImageSmallUrl = CardImageUrlBuilder.GenerateUrl(card.CustomerKey, card.Product?.ProductCode, card.Product?.AffinityCode, "png", isSmall: true);
						TAccount o = card.ToTAccount(_account.AccountNumber, i == 0, assetImageUrl, assetImageSmallUrl);
						await _localDB.InsertItemAsync(o);
						i++;
					}
				}
				TAccount tAccount = _localDB.GetTable<TAccount>().FirstOrDefault();
				if (tAccount != null)
				{
					Colibri.App.Models.Home.Account account = tAccount.ToAccountUi();
					WeakReferenceMessenger.Default.Send(account);
				}
			}
			else
			{
				Colibri.App.Models.Home.Account account2 = new Colibri.App.Models.Home.Account();
				WeakReferenceMessenger.Default.Send(account2);
			}
		}
		catch (Exception exception)
		{
			_logService.LogError("GetAccountsResponseAsync", exception);
		}
	}

	public async Task<bool> GetBalanceAsync(GetBalanceRequest request)
	{
		_connectionLostMsg = TextResourceProvider.GetCopy("MGTECS");
		try
		{
			HttpClient httpColibriClient = await _colibriClientService.GetHttpColibriClientConfigAsync();
			string path = "/Balance/GetBalance";
			string subscriptionId = await SecureStorage.Default.GetAsync("SubscriptionId");
			GetBalanceRequestPublisherRequest value = new GetBalanceRequestPublisherRequest
			{
				Data = request,
				SubscriptionId = subscriptionId
			};
			_logService.LogInformation("GetBalanceAsync", "Request: " + JsonConvert.SerializeObject(value));
			using HttpResponseMessage result = await httpColibriClient.PostAsync(path, new StringContent(JsonConvert.SerializeObject(value), Encoding.UTF8, "application/json"));
			result.EnsureSuccessStatusCode();
			string text = await result.Content.ReadAsStringAsync();
			_logService.LogInformation("GetBalanceAsync", "Response: " + JsonConvert.SerializeObject(text));
			if (!string.IsNullOrEmpty(text) && JsonValidator.IsValidJson<DataColibri<object>>(text))
			{
				return JsonConvert.DeserializeObject<DataColibri<object>>(text)?.Success ?? false;
			}
			return false;
		}
		catch (WebException exception)
		{
			_logService.LogError("GetBalanceAsync", exception);
			await _alertService.ShowToastAsync(_connectionLostMsg);
			return false;
		}
		catch (Exception exception2)
		{
			_logService.LogError("GetBalanceAsync", exception2);
			return false;
		}
	}

	public async Task GetBalanceResponseAsync(Colibri.Models.Responses.GetBalanceResponse response)
	{
		try
		{
			TAccount accountData = _localDB.GetTable<TAccount>().ToList().Find((TAccount o) => o.AccountNumber == response.AccountNumber);
			if (accountData != null)
			{
				accountData.Balance = response.Balance;
				accountData.LastBalanceUpdateDate = response.DateUpdated;
				await _localDB.UpdateItemAsync(accountData);
			}
			if (response.Pockets.Count > 0)
			{
				response.Pockets.AddRange(PushItemAsPocketIfNeededAsync(accountData, response));
				foreach (Colibri.Models.Models.Accounts.Pocket pocket in response.Pockets)
				{
					string pocketKey = response.AccountNumber + "_" + pocket.Id;
					TPocket tPocket = _localDB.GetTable<TPocket>().ToList().Find((TPocket o) => o.PocketKey == pocketKey);
					if (tPocket != null)
					{
						tPocket.Balance = pocket.Balance;
						tPocket.LastBalanceUpdateDate = response.DateUpdated;
						await _localDB.UpdateItemAsync(tPocket);
					}
					else
					{
						tPocket = pocket.ToTPocket(response.AccountNumber);
						tPocket.LastBalanceUpdateDate = response.DateUpdated;
						await _localDB.InsertItemAsync(tPocket);
					}
				}
			}
			Balance balance = new Balance(response.Balance, response.DateUpdated, notAvailable: false, accountData.CurrencySymbol)
			{
				AccountNumber = response.AccountNumber,
				AccountBalance = response.Balance
			};
			WeakReferenceMessenger.Default.Send(balance);
		}
		catch (Exception exception)
		{
			_logService.LogError("GetBalanceResponseAsync", exception);
		}
	}

	private async Task GetConfigByUserAsync(GetAccountsResponse response)
	{
		bool flag = response.Accounts.Exists((Colibri.Models.Models.Accounts.Account o) => o.Cards.Exists((Colibri.Models.Models.Cards.Card p) => p.CanChangeEmail == 1));
		bool getCanChangePhoneNumber = response.Accounts.Exists((Colibri.Models.Models.Accounts.Account o) => o.Cards.Exists((Colibri.Models.Models.Cards.Card p) => p.CanChangePhoneNumber == 1));
		await _localDB.UpdateItemAsync(new TAppUrlSettings
		{
			Key = GetAppSettings.FFUpdateEmailOn.ToString(),
			Value = flag.ToString()
		});
		await _localDB.UpdateItemAsync(new TAppUrlSettings
		{
			Key = GetAppSettings.FFUpdatePhoneOn.ToString(),
			Value = getCanChangePhoneNumber.ToString()
		});
	}

	private List<Colibri.Models.Models.Accounts.Pocket> PushItemAsPocketIfNeededAsync(TAccount account, Colibri.Models.Responses.GetBalanceResponse response)
	{
		List<Colibri.Models.Models.Accounts.Pocket> list = new List<Colibri.Models.Models.Accounts.Pocket>();
		try
		{
			int hasPocket = account.HasPocket;
			if (hasPocket != 5)
			{
				return list;
			}
			string text = account.CurrencyCode.Trim().ToUpperInvariant();
			string image = CardImageUrlBuilder.GenerateUrl(null, text, null, "png", isSmall: true);
			Colibri.Models.Models.Accounts.Pocket item = new Colibri.Models.Models.Accounts.Pocket
			{
				Id = account.AccountNumber,
				Description = (text.Equals("MXN") ? TextResourceProvider.GetCopy("LBL_PESOS_MEXICANO") : response?.Currency?.Description),
				Balance = response.Balance,
				Currency = response.Currency,
				Image = image
			};
			list.Add(item);
		}
		catch (Exception exception)
		{
			_logService.LogError("PushItemAsPocketIfNeededAsync", exception);
		}
		return list;
	}
}
