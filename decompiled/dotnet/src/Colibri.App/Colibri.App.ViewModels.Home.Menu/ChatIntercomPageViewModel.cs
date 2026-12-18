using System;
using System.Collections.Generic;
using System.Threading.Tasks;
using Colibri.App.AppServices.Contracts;
using Colibri.App.Data;
using Colibri.Models.Enums;
using Microsoft.Maui.Controls;
using Microsoft.Maui.Storage;

namespace Colibri.App.ViewModels.Home.Menu;

public class ChatIntercomPageViewModel : BaseViewModel
{
	private WebViewSource _sourceIntercom = new UrlWebViewSource
	{
		Url = "about:blank"
	};

	public WebViewSource SourceIntercom
	{
		get
		{
			return _sourceIntercom;
		}
		set
		{
			SetProperty(ref _sourceIntercom, value, "SourceIntercom");
		}
	}

	public ChatIntercomPageViewModel(LocalDbService localDB, ILogService logService)
	{
		_localDB = localDB;
		_logService = logService;
		LoadChatUrlAsync();
	}

	public async Task ReloadSourceAsync()
	{
		await LoadChatUrlAsync();
	}

	private async Task LoadChatUrlAsync()
	{
		_ = 1;
		try
		{
			string baseChatUrl = _localDB.GetSettingApp(GetAppSettings.SourceIntercom.ToString());
			if (!string.IsNullOrWhiteSpace(baseChatUrl))
			{
				string userId = (await SecureStorage.Default.GetAsync("Sub")) ?? string.Empty;
				string userName = (await SecureStorage.Default.GetAsync("UserNameKey")) ?? string.Empty;
				string text = BuildChatUrl(baseChatUrl, userId, userName);
				SourceIntercom = new UrlWebViewSource
				{
					Url = text
				};
				_logService.LogInformation("LoadChatUrlAsync", "Chat intercom URL loaded: " + text);
			}
		}
		catch (Exception exception)
		{
			_logService.LogError("LoadChatUrlAsync", exception);
		}
	}

	private static string BuildChatUrl(string baseUrl, string userId, string userName)
	{
		if (string.IsNullOrWhiteSpace(baseUrl))
		{
			return string.Empty;
		}
		string[] array = baseUrl.Split('?', 2);
		string text = array[0];
		List<string> list = new List<string>();
		if (array.Length == 2 && !string.IsNullOrWhiteSpace(array[1]))
		{
			string[] array2 = array[1].Split('&', StringSplitOptions.RemoveEmptyEntries | StringSplitOptions.TrimEntries);
			foreach (string text2 in array2)
			{
				if (!text2.StartsWith("userId=", StringComparison.OrdinalIgnoreCase) && !text2.StartsWith("userName=", StringComparison.OrdinalIgnoreCase))
				{
					list.Add(text2);
				}
			}
		}
		list.Add("userId=" + Uri.EscapeDataString(userId ?? string.Empty));
		list.Add("userName=" + Uri.EscapeDataString(userName ?? string.Empty));
		return text + "?" + string.Join("&", list);
	}
}
