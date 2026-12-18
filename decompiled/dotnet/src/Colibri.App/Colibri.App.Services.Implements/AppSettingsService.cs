using System;
using System.Collections.Generic;
using System.Globalization;
using System.Linq;
using System.Net.Http;
using System.Text;
using System.Threading.Tasks;
using Colibri.App.AppServices.Contracts;
using Colibri.App.Data;
using Colibri.App.Helpers;
using Colibri.App.Models.DataBase;
using Colibri.App.Services.Contracts;
using Colibri.Models.Enums;
using Colibri.Models.Requests;
using Microsoft.Extensions.Configuration;
using Newtonsoft.Json;

namespace Colibri.App.Services.Implements;

public class AppSettingsService(LocalDbService localDB, ILogService logService, IConfiguration configuration) : IAppSettingsService
{
	private readonly LocalDbService _localDB = localDB;

	private readonly ILogService _logService = logService;

	private readonly ColibriClientService _colibriClientService = ServiceLocator.GetService<ColibriClientService>();

	private readonly IConfiguration _configuration = configuration;

	public async Task GetAndValidateAppSettingAsync()
	{
		bool.TryParse(_configuration["FFAppSettingsOn"], out var result);
		if (result && ValidateNextUpdateSettings())
		{
			string text = await GetAppSettingsAsync();
			if (!string.IsNullOrEmpty(text))
			{
				await ReloadAppSettingsAsync(text);
				_logService.LogInformation("GetAndValidateAppSettingAsync", "Se finaliza carga de AppSettings");
			}
		}
	}

	private async Task<string> GetAppSettingsAsync()
	{
		_logService.LogInformation("GetAppSettingsAsync", "Obteniendo settings desde el servicio.");
		try
		{
			HttpClient httpClient = await _colibriClientService.GetHttpColibriClientConfigAsync();
			string text = "/AppSettings/GetAppSettings";
			ColibriRequest<int> request = new ColibriRequest<int>
			{
				Data = 1
			};
			using HttpResponseMessage result = await httpClient.PostAsync(text, new StringContent(JsonConvert.SerializeObject(request), Encoding.UTF8, "application/json"));
			_logService.LogInformation("GetAppSettingsAsync", "Solicitud - Request: " + JsonConvert.SerializeObject(request));
			string text2 = await result.Content.ReadAsStringAsync();
			_logService.LogInformation("GetAppSettingsAsync", "Response: " + JsonConvert.SerializeObject(text2));
			return (!string.IsNullOrEmpty(text2)) ? text2 : string.Empty;
		}
		catch (Exception exception)
		{
			_logService.LogError("GetAppSettingsAsync", exception);
			return string.Empty;
		}
	}

	private double GetDaysToNextUpdate()
	{
		string settingApp = _localDB.GetSettingApp(GetAppSettings.MinutesToNextUpdateSettings.ToString());
		return double.Parse(settingApp);
	}

	private async Task ReloadAppSettingsAsync(string response)
	{
		_logService.LogInformation("ReloadAppSettingsAsync", "Validando y guardando actualizaciones de settings");
		try
		{
			if (string.IsNullOrEmpty(response) || !JsonValidator.IsValidJson<Dictionary<string, string>>(response))
			{
				return;
			}
			Dictionary<string, string> dictionary = JsonConvert.DeserializeObject<Dictionary<string, string>>(response);
			foreach (KeyValuePair<string, string> url in dictionary)
			{
				TAppUrlSettings urlLocal = _localDB.GetTable<TAppUrlSettings>().AsEnumerable().FirstOrDefault((TAppUrlSettings setting) => setting.Key == url.Key);
				if (urlLocal != null)
				{
					urlLocal.Value = url.Value;
					await _localDB.UpdateItemAsync(urlLocal);
					_logService.LogInformation(urlLocal.Key, "Actualizado: " + urlLocal.Value);
				}
			}
			double daysToNextUpdate = GetDaysToNextUpdate();
			TAppUrlSettings settingsGral = new TAppUrlSettings
			{
				Key = "NextDateToUpdate",
				Value = DateTime.Now.AddMinutes(daysToNextUpdate).ToString()
			};
			string text = _localDB.GetTable<TAppUrlSettings>().First((TAppUrlSettings ts) => ts.Key == "NextDateToUpdate")?.Value;
			if (!string.IsNullOrEmpty(text))
			{
				await _localDB.UpdateItemAsync(settingsGral);
			}
			else
			{
				await _localDB.InsertItemAsync(settingsGral);
			}
			_logService.LogInformation("ReloadAppSettingsAsync", settingsGral.Key + " " + settingsGral.Value);
		}
		catch (Exception exception)
		{
			_logService.LogError("ReloadAppSettingsAsync", exception);
		}
	}

	private bool ValidateNextUpdateSettings()
	{
		_logService.LogInformation("ValidateNextUpdateSettings", "Validando fecha de siguiente actualización.");
		try
		{
			TAppUrlSettings tAppUrlSettings = _localDB.GetTable<TAppUrlSettings>().First((TAppUrlSettings ts) => ts.Key == "NextDateToUpdate");
			if (tAppUrlSettings == null)
			{
				return false;
			}
			if (!DateTime.TryParse(tAppUrlSettings.Value, CultureProvider.GetDefaultCultureInfoApp(), DateTimeStyles.None, out var dateTime))
			{
				_logService.LogInformation("ValidateNextUpdateSettings", "No se pudo parsear la fecha: " + tAppUrlSettings.Value);
				return false;
			}
			if (DateTime.Now >= dateTime)
			{
				return true;
			}
			return false;
		}
		catch (Exception exception)
		{
			_logService.LogError("ValidateNextUpdateSettings", exception);
			return false;
		}
	}
}
