using Microsoft.Maui.Controls;

namespace Colibri.App.Helpers;

public static class NavigationProvider
{
	public static INavigation GetNavigation()
	{
		return Application.Current.Windows[0].Page.Navigation;
	}
}
