using System.Threading.Tasks;
using Microsoft.Maui.Controls;

namespace Colibri.App.AppServices.Contracts;

public interface IScreenshotService
{
	Task<(string title, string path)> TakeScreenshotAsync(View content);
}
