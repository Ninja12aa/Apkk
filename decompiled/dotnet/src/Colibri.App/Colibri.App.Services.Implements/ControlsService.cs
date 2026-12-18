using System;
using System.Net;
using System.Net.Http;
using System.Text;
using System.Threading.Tasks;
using Colibri.App.AppServices.Contracts;
using Colibri.App.AppServices.Managers;
using Colibri.App.Data;
using Colibri.App.Helpers;
using Colibri.App.Models.ColibriClient;
using Colibri.App.Models.Enums;
using Colibri.App.Services.Contracts;
using Colibri.ClientRest;
using Colibri.Models.Requests;
using Colibri.Models.Responses;
using Microsoft.Extensions.Configuration;
using Newtonsoft.Json;

namespace Colibri.App.Services.Implements;

public class ControlsService(LocalDbService localDB, IHttpClientFactory httpClientFactory, ILogService logService, IConfiguration configuration, IAlertService alertService) : IControlsService
{
	private readonly LocalDbService _localDB = localDB;

	private readonly ILogService _logService = logService;

	private readonly IHttpClientFactory _httpClientFactory = httpClientFactory;

	private readonly IConfiguration _configuration = configuration;

	private readonly ColibriClientService _colibriClientService = ServiceLocator.GetService<ColibriClientService>();

	private readonly IAlertService _alertService = alertService;

	private string _connectionLostMsg;

	public async Task<DataColibri<GetControlsResponse>> GetAssignedControlsAsync(GetControlsRequest request)
	{
		_connectionLostMsg = TextResourceProvider.GetCopy("MGTECS");
		DataColibri<GetControlsResponse> response = new DataColibri<GetControlsResponse>();
		try
		{
			HttpClient httpClient = await _colibriClientService.GetHttpColibriClientConfigAsync();
			string text = "/Accounts/GetControls";
			using HttpResponseMessage result = await httpClient.PostAsync(text, new StringContent(JsonConvert.SerializeObject(request), Encoding.UTF8, "application/json"));
			_logService.LogInformation("GetAssignedControlsAsync", "Solicitud (x_correlation_id: ) - Request: " + JsonConvert.SerializeObject(request));
			string text2 = await result.Content.ReadAsStringAsync();
			_logService.LogInformation("GetAssignedControlsAsync", "Respuesta (x_correlation_id: ) \nResponse: " + JsonConvert.SerializeObject(text2));
			if (!string.IsNullOrEmpty(text2) && JsonValidator.IsValidJson<DataColibri<GetControlsResponse>>(text2))
			{
				response = JsonConvert.DeserializeObject<DataColibri<GetControlsResponse>>(text2);
			}
		}
		catch (HttpRequestException ex) when (ex.StatusCode == HttpStatusCode.InternalServerError)
		{
			_logService.LogError("GetAssignedControlsAsync", ex);
			await SessionManager.Instance.LogOutSessionAsync(LogoutType.ColibriClientInternalServerError);
		}
		catch (HttpRequestException ex2) when (ex2.StatusCode == HttpStatusCode.Unauthorized)
		{
			_logService.LogError("GetAssignedControlsAsync", ex2);
			await SessionManager.Instance.LogOutSessionAsync(LogoutType.ColibriClientTokenUnauthorized);
		}
		catch (WebException exception)
		{
			_logService.LogError("GetAssignedControlsAsync", exception);
			await _alertService.ShowToastAsync(_connectionLostMsg);
		}
		catch (Exception exception2)
		{
			_logService.LogError("GetAssignedControlsAsync", exception2);
		}
		return response;
	}

	public async Task<BooleanColibriResponse> UpdateControlsAsync(UpdateControlsRequest request)
	{
		_connectionLostMsg = TextResourceProvider.GetCopy("MGTECS");
		BooleanColibriResponse response = new BooleanColibriResponse();
		try
		{
			HttpClient httpClient = await _colibriClientService.GetHttpColibriClientConfigAsync();
			string text = "/Accounts/UpdateControls";
			using HttpResponseMessage result = await httpClient.PostAsync(text, new StringContent(JsonConvert.SerializeObject(request), Encoding.UTF8, "application/json"));
			_logService.LogInformation("UpdateControlsAsync", "Solicitud (x_correlation_id: ) - Request: " + JsonConvert.SerializeObject(request));
			string text2 = await result.Content.ReadAsStringAsync();
			_logService.LogInformation("UpdateControlsAsync", "Respuesta (x_correlation_id: ) \nResponse: " + JsonConvert.SerializeObject(text2));
			if (!string.IsNullOrEmpty(text2) && JsonValidator.IsValidJson<BooleanColibriResponse>(text2))
			{
				response = JsonConvert.DeserializeObject<BooleanColibriResponse>(text2);
			}
		}
		catch (HttpRequestException ex) when (ex.StatusCode == HttpStatusCode.InternalServerError)
		{
			_logService.LogError("UpdateControlsAsync", ex);
			await SessionManager.Instance.LogOutSessionAsync(LogoutType.ColibriClientInternalServerError);
		}
		catch (HttpRequestException ex2) when (ex2.StatusCode == HttpStatusCode.Unauthorized)
		{
			_logService.LogError("UpdateControlsAsync", ex2);
			await SessionManager.Instance.LogOutSessionAsync(LogoutType.ColibriClientTokenUnauthorized);
		}
		catch (WebException exception)
		{
			_logService.LogError("UpdateControlsAsync", exception);
			await _alertService.ShowToastAsync(_connectionLostMsg);
		}
		catch (Exception exception2)
		{
			_logService.LogError("UpdateControlsAsync", exception2);
		}
		return response;
	}
}
