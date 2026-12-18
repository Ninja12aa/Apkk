using System.Threading.Tasks;
using Colibri.App.Models.ColibriClient;
using Colibri.App.Models.Home;
using Colibri.Models.Responses;

namespace Colibri.App.Services.Contracts;

public interface IRequestFundsService
{
	Task<DataColibri<FolioDispersionResponse>> GetFundsAsync(decimal amount, string notes, Account account);
}
