using System.Threading.Tasks;

namespace Colibri.App.Services.Contracts;

public interface IAppSettingsService
{
	Task GetAndValidateAppSettingAsync();
}
