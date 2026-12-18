using System.Threading.Tasks;
using Microsoft.Maui.ApplicationModel;

namespace Colibri.App.Services.Contracts;

public interface IBrowserService
{
	Task OpenUrlInExternalBrowserAsync(string url, BrowserLaunchMode browserLaunchMode = BrowserLaunchMode.External);

	Task OpenUrlWithOptionsBrowserAsync(string url, BrowserLaunchOptions options);
}
