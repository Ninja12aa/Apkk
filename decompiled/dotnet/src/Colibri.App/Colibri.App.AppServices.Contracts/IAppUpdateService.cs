using System.Threading.Tasks;

namespace Colibri.App.AppServices.Contracts;

public interface IAppUpdateService
{
	Task CheckAndRequestUpdateAppAsync();
}
