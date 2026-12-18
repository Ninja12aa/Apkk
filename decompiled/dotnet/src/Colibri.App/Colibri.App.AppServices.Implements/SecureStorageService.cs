using System.Threading.Tasks;
using Colibri.App.AppServices.Contracts;
using Microsoft.Maui.Storage;

namespace Colibri.App.AppServices.Implements;

public class SecureStorageService(ILogService logService) : ISecureStorageService
{
	private const string AppInitializedKey = "app_initialized";

	private readonly ILogService _logService = logService;

	public async Task<string> GetAsync(string key)
	{
		return await SecureStorage.Default.GetAsync(key);
	}

	public async Task SaveAsync(string key, string value)
	{
		await SecureStorage.Default.SetAsync(key, value);
	}

	public bool ClearOnFreshInstall()
	{
		if (Preferences.Default.ContainsKey("app_initialized"))
		{
			return false;
		}
		_logService.LogInformation("ClearOnFreshInstall", "Instalación nueva detectada. Limpiando SecureStorage.");
		SecureStorage.Default.RemoveAll();
		Preferences.Default.Set("app_initialized", true);
		return true;
	}
}
