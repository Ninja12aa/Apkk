using Controls.UserDialogs.Maui;

namespace Colibri.App.AppServices.Contracts;

public interface ILoadingService
{
	IUserDialogs Loading();

	void ShowLoading();

	void HideLoading();

	bool IsShowing();
}
