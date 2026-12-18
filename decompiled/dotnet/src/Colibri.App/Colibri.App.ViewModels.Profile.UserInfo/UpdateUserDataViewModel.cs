using System;
using System.Threading.Tasks;
using Colibri.App.AppServices.Managers;
using Colibri.App.Helpers;
using Microsoft.Maui.Controls;
using Microsoft.Maui.Storage;

namespace Colibri.App.ViewModels.Profile.UserInfo;

public class UpdateUserDataViewModel : BaseViewModel
{
	private WebViewSource _source;

	public WebViewSource Source
	{
		get
		{
			return _source;
		}
		set
		{
			if (!object.Equals(_source, value))
			{
				_source = value;
				OnPropertyChanged("Source");
			}
		}
	}

	public async Task HandleEventResponseFromWVAsync(string data)
	{
		if (string.IsNullOrEmpty(data))
		{
			return;
		}
		try
		{
			if (data == "FinishUpdateConfirmEmailPhone")
			{
				await _alertService.ShowAlertAsync(string.Empty, TextResourceProvider.GetCopy("LBL_CD_UPD_SUCESS"), TextResourceProvider.GetCopy("BNTA"), null);
				Preferences.Remove("EmailKey");
				await SessionManager.Instance.LogOutSessionAsync();
			}
			else
			{
				Preferences.Remove("EmailKey");
				await SessionManager.Instance.LogOutSessionAsync();
			}
		}
		catch (Exception)
		{
			_loadingService.HideLoading();
		}
	}
}
