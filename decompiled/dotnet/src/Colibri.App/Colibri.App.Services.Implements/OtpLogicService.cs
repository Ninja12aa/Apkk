using System;
using System.Net.Http;
using System.Text;
using System.Threading.Tasks;
using Colibri.App.AppServices.Contracts;
using Colibri.App.Data;
using Colibri.App.Helpers;
using Colibri.App.Models.Enums.Otp;
using Colibri.App.Models.Otp;
using Colibri.App.Services.Contracts;
using Colibri.Models.Enums;
using Newtonsoft.Json;

namespace Colibri.App.Services.Implements;

internal class OtpLogicService(LocalDbService localDB, IHttpClientFactory httpClientFactory, ILogService logService) : IOtpLogicService
{
	private readonly LocalDbService _localDB = localDB;

	private readonly ILogService _logService = logService;

	private readonly IHttpClientFactory _httpClientFactory = httpClientFactory;

	public async Task<OtpResponse> SendOtpAsync(OptRequest request)
	{
		OtpResponse response = new OtpResponse();
		try
		{
			string settingApp = _localDB.GetSettingApp(GetAppSettings.ManagerBoomBaseUrl.ToString());
			string settingApp2 = _localDB.GetSettingApp(GetAppSettings.GetOtp.ToString());
			using HttpClient httpClient = _httpClientFactory.CreateClient("ManagerBoom");
			httpClient.BaseAddress = new Uri(settingApp);
			using HttpResponseMessage result = await httpClient.PostAsync(settingApp2, new StringContent(JsonConvert.SerializeObject(request), Encoding.UTF8, "application/json"));
			_logService.LogInformation("SendOtpAsync", "Se envió petición: SendOtpAsync  \nRequest: " + JsonConvert.SerializeObject(request));
			string text = await result.Content.ReadAsStringAsync();
			_logService.LogInformation("SendOtpAsync", "Respuesta para: SendOtpAsync \nResponse: " + text);
			if (!string.IsNullOrEmpty(text) && JsonValidator.IsValidJson<OtpResponse>(text))
			{
				response = JsonConvert.DeserializeObject<OtpResponse>(text);
			}
		}
		catch (Exception exception)
		{
			_logService.LogError("SendOtpAsync", exception);
		}
		return response;
	}

	public async Task<OtpResponse> ValidateOtpAsync(OptRequest request)
	{
		OtpResponse otpResponse = new OtpResponse();
		try
		{
			string settingApp = _localDB.GetSettingApp(GetAppSettings.ManagerBoomBaseUrl.ToString());
			string settingApp2 = _localDB.GetSettingApp(GetAppSettings.ValidateOTP.ToString());
			using HttpClient httpClient = _httpClientFactory.CreateClient("ManagerBoom");
			httpClient.BaseAddress = new Uri(settingApp);
			using HttpResponseMessage result = await httpClient.PostAsync(settingApp2, new StringContent(JsonConvert.SerializeObject(request), Encoding.UTF8, "application/json"));
			_logService.LogInformation("ValidateOtpAsync", "Se envió petición: ValidateOtpAsync  \nRequest: " + JsonConvert.SerializeObject(request));
			string text = await result.Content.ReadAsStringAsync();
			_logService.LogInformation("ValidateOtpAsync", "Respuesta para: ValidateOtpAsync \nResponse: " + text);
			if (!string.IsNullOrEmpty(text) && JsonValidator.IsValidJson<OtpResponse>(text))
			{
				otpResponse = JsonConvert.DeserializeObject<OtpResponse>(text);
				otpResponse.Error = otpResponse.Status.Equals(1) && otpResponse.Data.Equals(OtpCodeIndicator.Valid.GetEnumDescription());
				otpResponse.CodeError = otpResponse.Data.ToString();
			}
		}
		catch (Exception exception)
		{
			_logService.LogError("ValidateOtpAsync", exception);
		}
		return otpResponse;
	}
}
