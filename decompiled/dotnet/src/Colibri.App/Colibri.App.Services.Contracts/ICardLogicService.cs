using System.Threading.Tasks;
using Colibri.App.Models.ColibriClient;
using Colibri.ClientRest;
using Colibri.Models.Responses;

namespace Colibri.App.Services.Contracts;

public interface ICardLogicService
{
	Task<bool> GetCardOpStatusAsync(GetCardRequest request);

	Task GetCardOpStatusResponseAsync(DataColibri<GetCardStatusResponse> response);

	Task<BooleanColibriResponse> EnableCardStatusAsync(ChangeCardStatusRequestCore request);

	Task<BooleanColibriResponse> DisableCardStatusAsync(ChangeCardStatusRequestCore request);

	Task<bool?> GetAndNotifyCardStatusLoadedAsync(string token);
}
