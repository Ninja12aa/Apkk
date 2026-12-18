using Colibri.App.AppServices.Contracts;
using Controls.UserDialogs.Maui;

namespace Colibri.App.AppServices.Implements;

public class LoadingService : ILoadingService
{
	private IHudDialog _loading;

	public IUserDialogs Loading()
	{
		return UserDialogs.Instance.Loading(string.Empty, null, show: true, MaskType.Black) as IUserDialogs;
	}

	public void ShowLoading()
	{
		_loading = UserDialogs.Instance.Loading(string.Empty, null, show: true, MaskType.Black);
		_loading.Show();
	}

	public void HideLoading()
	{
		UserDialogs.Instance.HideHud();
		if (_loading != null)
		{
			_loading.Hide();
			_loading.Dispose();
		}
	}

	public bool IsShowing()
	{
		return UserDialogs.Instance.IsHudShowing;
	}
}
