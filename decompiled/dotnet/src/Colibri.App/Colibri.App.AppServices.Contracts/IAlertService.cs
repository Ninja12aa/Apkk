using System.Threading.Tasks;
using CommunityToolkit.Maui.Core;

namespace Colibri.App.AppServices.Contracts;

public interface IAlertService
{
	Task ShowAlertAsync(string message, string actionText = null, string icon = null);

	Task ShowAlertAsync(string title, string message, string actionText = null, string icon = null);

	Task<bool> ShowConfirmAsync(string message, string confirmText = "Sí, continuar", string cancelText = "No, cancelar", string icon = null);

	Task<bool> ShowConfirmAsync(string title, string message, string confirmText = "Sí, continuar", string cancelText = "No, cancelar", string icon = null);

	Task ShowToastAsync(string message, ToastDuration duration = ToastDuration.Short, double fontSize = 14.0);
}
