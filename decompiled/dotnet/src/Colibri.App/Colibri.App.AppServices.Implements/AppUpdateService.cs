using System;
using System.Threading.Tasks;
using Colibri.App.AppServices.Contracts;
using Colibri.App.Data;
using Colibri.App.Helpers;
using Colibri.Models.Enums;
using Microsoft.Extensions.Configuration;
using Microsoft.Maui.ApplicationModel;
using Microsoft.Maui.Controls;

namespace Colibri.App.AppServices.Implements;

public class AppUpdateService(ILogService logService, LocalDbService localDB, IConfiguration configuration) : IAppUpdateService
{
	private readonly ILogService _logService = logService;

	private readonly LocalDbService _localDB = localDB;

	private readonly IConfiguration _configuration = configuration;

	public async Task CheckAndRequestUpdateAppAsync()
	{
		string settingApp = _localDB.GetSettingApp(GetAppSettings.MinVersion.ToString());
		if (IsUpdateRequired(settingApp))
		{
			await ForceUpdateAsync();
		}
	}

	private bool IsUpdateRequired(string minVersionString)
	{
		if (string.IsNullOrEmpty(minVersionString))
		{
			return false;
		}
		try
		{
			Version version = new Version(minVersionString);
			Version version2 = new Version(AppInfo.VersionString);
			return version2.CompareTo(version) < 0;
		}
		catch (Exception exception)
		{
			_logService.LogError("IsUpdateRequired", exception);
			return false;
		}
	}

	private async Task ForceUpdateAsync()
	{
		await MainThread.InvokeOnMainThreadAsync(async () =>
		{
			await Application.Current.Windows[0].Page.DisplayAlert(TextResourceProvider.GetCopy("MGTW"), TextResourceProvider.GetCopy("MGTDU"), TextResourceProvider.GetCopy("BNTA"));
			if (!(await TryOpenStoreAsync()))
			{
				await ShowForceUpdateDialogAsync();
			}
		});
	}

	private async Task<bool> TryOpenStoreAsync()
	{
		_ = string.Empty;
		string text = _configuration["AppStoreConfig:PlayStoreUrl"] + AppInfo.PackageName;
		try
		{
			Uri uri = new Uri(text);
			bool flag = !string.IsNullOrEmpty(text);
			bool flag2 = flag;
			if (flag2)
			{
				flag2 = await Launcher.CanOpenAsync(uri);
			}
			if (flag2)
			{
				await Launcher.OpenAsync(uri);
				return true;
			}
			return false;
		}
		catch (Exception exception)
		{
			_logService.LogError("TryOpenStoreAsync", exception);
			return false;
		}
	}

	private static async Task ShowForceUpdateDialogAsync()
	{
		while (true)
		{
			await Application.Current.Windows[0].Page.DisplayAlert(TextResourceProvider.GetCopy("MGTW"), TextResourceProvider.GetCopy("MGTDU"), TextResourceProvider.GetCopy("BNTA"));
		}
	}
}
