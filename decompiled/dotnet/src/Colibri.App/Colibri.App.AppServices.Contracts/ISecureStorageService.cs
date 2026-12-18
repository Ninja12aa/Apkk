using System.Threading.Tasks;

namespace Colibri.App.AppServices.Contracts;

public interface ISecureStorageService
{
	Task SaveAsync(string key, string value);

	Task<string> GetAsync(string key);

	bool ClearOnFreshInstall();
}
