using System.Threading.Tasks;
using Colibri.App.Models.ColibriClient;
using Colibri.Models.Requests;
using Colibri.Models.Responses;

namespace Colibri.App.Services.Contracts;

public interface IAccountStatementService
{
	Task<DataColibri<GetAccountStatementDatesResponse>> GetAvailableDatesAsync(GetAccountStatementDatesRequest request);

	Task<DataColibri<GetAccountStatementResponse>> GetAccountStatementAsync(GetAccountStatementRequest request);
}
