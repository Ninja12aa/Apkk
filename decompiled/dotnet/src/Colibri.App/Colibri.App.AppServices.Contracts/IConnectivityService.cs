using System.Threading.Tasks;

namespace Colibri.App.AppServices.Contracts;

public interface IConnectivityService
{
	Task<bool> ValidateConnectivityAsync(bool closeApp = false, bool showToast = true, bool showAlert = false);
}
