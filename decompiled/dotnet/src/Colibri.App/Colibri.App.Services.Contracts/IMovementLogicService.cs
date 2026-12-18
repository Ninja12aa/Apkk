using System;
using System.Threading.Tasks;
using Colibri.App.Models.ColibriClient;
using Colibri.App.Models.Home;
using Colibri.Models.Responses;

namespace Colibri.App.Services.Contracts;

public interface IMovementLogicService
{
	Task<bool> GetMovementsCurrentDayAsync(Account currentAccount);

	Task<bool> GetMovementsAsync(Account currentAccount, DateTime dateFrom, DateTime dateTo);

	void GetCurrentMovementsResponse(DataColibri<GetMovementsResponse> responseCurrentMovements);

	void GetMovementsResponse(DataColibri<GetMovementsResponse> responseMovements);
}
