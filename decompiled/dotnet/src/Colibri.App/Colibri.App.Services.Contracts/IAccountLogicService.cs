using System.Threading.Tasks;
using Colibri.ClientRest;
using Colibri.Models.Responses;

namespace Colibri.App.Services.Contracts;

public interface IAccountLogicService
{
	Task<bool> GetAccountAsync();

	Task GetAccountsResponseAsync(GetAccountsResponse response);

	Task<bool> GetBalanceAsync(GetBalanceRequest request);

	Task GetBalanceResponseAsync(Colibri.Models.Responses.GetBalanceResponse response);
}
