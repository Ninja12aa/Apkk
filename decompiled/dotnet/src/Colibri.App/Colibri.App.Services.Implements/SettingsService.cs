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

public class SettingsService(ILogService logService, IAlertService alertService) : ISettingsService
{
	private readonly ILogService _logService = logService;

	private readonly ColibriClientService _colibriClientService = ServiceLocator.GetService<ColibriClientService>();

	private readonly IAlertService _alertService = alertService;

	private string ConnectionLostMsg;

	public async Task<DataColibri<GetSettingProductCustomerByKeyResponse>> GetSettingProductCustomerByKeyAsync(GetSettingProductCustomerByKeyRequest request)
	{
		ConnectionLostMsg = TextResourceProvider.GetCopy("MGTECS");
		DataColibri<GetSettingProductCustomerByKeyResponse> response = new DataColibri<GetSettingProductCustomerByKeyResponse>();
		try
		{
			HttpClient httpClient = await _colibriClientService.GetHttpColibriClientConfigAsync();
			string text = "/Settings/GetSettingProductCustomerByKey";
			using HttpResponseMessage result = await httpClient.PostAsync(text, new StringContent(JsonConvert.SerializeObject(request), Encoding.UTF8, "application/json"));
			_logService.LogInformation("GetSettingProductCustomerByKeyAsync", "Solicitud (x_correlation_id: ) - Request: " + JsonConvert.SerializeObject(request));
			string text2 = await result.Content.ReadAsStringAsync();
			_logService.LogInformation("GetSettingProductCustomerByKeyAsync", "Respuesta (x_correlation_id: ) \nResponse: " + JsonConvert.SerializeObject(text2));
			if (!string.IsNullOrEmpty(text2) && JsonValidator.IsValidJson<DataColibri<GetSettingProductCustomerByKeyResponse>>(text2))
			{
				response = JsonConvert.DeserializeObject<DataColibri<GetSettingProductCustomerByKeyResponse>>(text2);
			}
		}
		catch (HttpRequestException ex) when (ex.StatusCode == HttpStatusCode.InternalServerError)
		{
			_logService.LogError("GetSettingProductCustomerByKeyAsync", ex);
			await SessionManager.Instance.LogOutSessionAsync(LogoutType.ColibriClientInternalServerError);
		}
		catch (HttpRequestException ex2) when (ex2.StatusCode == HttpStatusCode.Unauthorized)
		{
			_logService.LogError("GetSettingProductCustomerByKeyAsync", ex2);
			await SessionManager.Instance.LogOutSessionAsync(LogoutType.ColibriClientTokenUnauthorized);
		}
		catch (WebException exception)
		{
			_logService.LogError("GetSettingProductCustomerByKeyAsync", exception);
			await _alertService.ShowToastAsync(ConnectionLostMsg);
		}
		catch (Exception exception2)
		{
			_logService.LogError("GetSettingProductCustomerByKeyAsync", exception2);
		}
		return response;
	}
}
