using System.Collections.Generic;
using System.Threading.Tasks;
using Colibri.App.Models.Azure;

namespace Colibri.App.Services.Contracts;

public interface IAppStatusService
{
	Task<List<ResponseAppMnto>> GetAppStatusAsync(RequestAppMnto request);

	Task<(bool, string)> InvalidAppStatusAsync();
}
