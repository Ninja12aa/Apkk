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
using Colibri.App.Services.Contracts;
using Colibri.Models.Requests;
using Colibri.Models.Responses;
using Newtonsoft.Json;

namespace Colibri.App.Services.Implements;

internal class AccountStatementService(ILogService logService, IAlertService alertService, ColibriClientService colibriClientService) : IAccountStatementService
{
	private readonly ILogService _logService = logService;

	private readonly IAlertService _alertService = alertService;

	private readonly ColibriClientService _colibriClientService = colibriClientService;

	private string _connectionLostMsg;

	public async Task<DataColibri<GetAccountStatementDatesResponse>> GetAvailableDatesAsync(GetAccountStatementDatesRequest request)
	{
		_connectionLostMsg = TextResourceProvider.GetCopy("MGTECS");
		DataColibri<GetAccountStatementDatesResponse> response = new DataColibri<GetAccountStatementDatesResponse>();
		try
		{
			using HttpResponseMessage result = await (await _colibriClientService.GetHttpColibriClientConfigAsync()).PostAsync("/AccountStatement/GetAvailableDates", new StringContent(JsonConvert.SerializeObject(request), Encoding.UTF8, "application/json"));
			_logService.LogInformation("GetAvailableDatesAsync", "Solicitud - Request: " + JsonConvert.SerializeObject(request));
			string text = await result.Content.ReadAsStringAsync();
			_logService.LogInformation("GetAvailableDatesAsync", "Respuesta - Response: " + JsonConvert.SerializeObject(text));
			if (!string.IsNullOrEmpty(text) && JsonValidator.IsValidJson<DataColibri<GetAccountStatementDatesResponse>>(text))
			{
				response = JsonConvert.DeserializeObject<DataColibri<GetAccountStatementDatesResponse>>(text);
			}
		}
		catch (HttpRequestException ex) when (ex.StatusCode == HttpStatusCode.InternalServerError)
		{
			_logService.LogError("GetAvailableDatesAsync", ex);
			await SessionManager.Instance.LogOutSessionAsync(LogoutType.ColibriClientInternalServerError);
		}
		catch (HttpRequestException ex2) when (ex2.StatusCode == HttpStatusCode.Unauthorized)
		{
			_logService.LogError("GetAvailableDatesAsync", ex2);
			await SessionManager.Instance.LogOutSessionAsync(LogoutType.ColibriClientTokenUnauthorized);
		}
		catch (WebException exception)
		{
			_logService.LogError("GetAvailableDatesAsync", exception);
			await _alertService.ShowToastAsync(_connectionLostMsg);
		}
		catch (Exception exception2)
		{
			_logService.LogError("GetAvailableDatesAsync", exception2);
		}
		return response;
	}

	public async Task<DataColibri<GetAccountStatementResponse>> GetAccountStatementAsync(GetAccountStatementRequest request)
	{
		_connectionLostMsg = TextResourceProvider.GetCopy("MGTECS");
		DataColibri<GetAccountStatementResponse> response = new DataColibri<GetAccountStatementResponse>();
		try
		{
			using HttpResponseMessage result = await (await _colibriClientService.GetHttpColibriClientConfigAsync()).PostAsync("/AccountStatement/GetAccountStatement", new StringContent(JsonConvert.SerializeObject(request), Encoding.UTF8, "application/json"));
			_logService.LogInformation("GetAccountStatementAsync", "Solicitud - Request: " + JsonConvert.SerializeObject(request));
			string text = await result.Content.ReadAsStringAsync();
			_logService.LogInformation("GetAccountStatementAsync", "Respuesta - Response: " + JsonConvert.SerializeObject(text));
			if (!string.IsNullOrEmpty(text) && JsonValidator.IsValidJson<DataColibri<GetAccountStatementResponse>>(text))
			{
				response = JsonConvert.DeserializeObject<DataColibri<GetAccountStatementResponse>>(text);
			}
		}
		catch (HttpRequestException ex) when (ex.StatusCode == HttpStatusCode.InternalServerError)
		{
			_logService.LogError("GetAccountStatementAsync", ex);
			await SessionManager.Instance.LogOutSessionAsync(LogoutType.ColibriClientInternalServerError);
		}
		catch (HttpRequestException ex2) when (ex2.StatusCode == HttpStatusCode.Unauthorized)
		{
			_logService.LogError("GetAccountStatementAsync", ex2);
			await SessionManager.Instance.LogOutSessionAsync(LogoutType.ColibriClientTokenUnauthorized);
		}
		catch (WebException exception)
		{
			_logService.LogError("GetAccountStatementAsync", exception);
			await _alertService.ShowToastAsync(_connectionLostMsg);
		}
		catch (Exception exception2)
		{
			_logService.LogError("GetAccountStatementAsync", exception2);
		}
		return response;
	}
}
