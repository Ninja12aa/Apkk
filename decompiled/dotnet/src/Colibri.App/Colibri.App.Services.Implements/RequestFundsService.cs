using System;
using System.Net;
using System.Net.Http;
using System.Text;
using System.Threading.Tasks;
using Colibri.App.AppServices.Contracts;
using Colibri.App.AppServices.Managers;
using Colibri.App.Helpers;
using Colibri.App.Models.ColibriClient;
using Colibri.App.Models.Enums;
using Colibri.App.Models.Home;
using Colibri.App.Services.Contracts;
using Colibri.Models.Requests;
using Colibri.Models.Responses;
using Microsoft.Maui.Storage;
using Newtonsoft.Json;

namespace Colibri.App.Services.Implements;

internal class RequestFundsService : IRequestFundsService
{
	private readonly ILogService _logService;

	private readonly IAlertService _alertService;

	private readonly ColibriClientService _colibriClientService;

	private string _connectionLostMsg;

	public RequestFundsService(ColibriClientService colibriClientService, ILogService logService, IAlertService alertService)
	{
		_colibriClientService = colibriClientService;
		_logService = logService;
		_alertService = alertService;
	}

	public async Task<DataColibri<FolioDispersionResponse>> GetFundsAsync(decimal amount, string notes, Account account)
	{
		_connectionLostMsg = TextResourceProvider.GetCopy("MGTECS");
		DataColibri<FolioDispersionResponse> response = new DataColibri<FolioDispersionResponse>();
		try
		{
			HttpClient httpColibriClient = await _colibriClientService.GetHttpColibriClientConfigAsync();
			string path = "/Transfer/SetDispersion";
			string userID = await SecureStorage.Default.GetAsync("Sub");
			FolioDispersionRequest value = new FolioDispersionRequest
			{
				AccountNumber = account.AccountNumber,
				Amount = amount,
				Notes = notes,
				UserID = userID
			};
			_logService.LogInformation("GetFundsAsync", "Solicitud - Request: " + JsonConvert.SerializeObject(value));
			using HttpResponseMessage result = await httpColibriClient.PostAsync(path, new StringContent(JsonConvert.SerializeObject(value), Encoding.UTF8, "application/json"));
			string text = await result.Content.ReadAsStringAsync();
			_logService.LogInformation("GetFundsAsync", "Respuesta - Response: " + JsonConvert.SerializeObject(text));
			if (!string.IsNullOrEmpty(text) && JsonValidator.IsValidJson<DataColibri<FolioDispersionResponse>>(text))
			{
				response = JsonConvert.DeserializeObject<DataColibri<FolioDispersionResponse>>(text);
			}
		}
		catch (HttpRequestException ex) when (ex.StatusCode == HttpStatusCode.InternalServerError)
		{
			_logService.LogError("GetFundsAsync", ex);
			await SessionManager.Instance.LogOutSessionAsync(LogoutType.ColibriClientInternalServerError);
		}
		catch (HttpRequestException ex2) when (ex2.StatusCode == HttpStatusCode.Unauthorized)
		{
			_logService.LogError("GetFundsAsync", ex2);
			await SessionManager.Instance.LogOutSessionAsync(LogoutType.ColibriClientTokenUnauthorized);
		}
		catch (WebException exception)
		{
			_logService.LogError("GetFundsAsync", exception);
			await _alertService.ShowToastAsync(_connectionLostMsg);
		}
		catch (Exception exception2)
		{
			_logService.LogError("GetFundsAsync", exception2);
		}
		return response;
	}
}
