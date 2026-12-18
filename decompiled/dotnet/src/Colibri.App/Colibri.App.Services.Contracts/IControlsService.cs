using System.Threading.Tasks;
using Colibri.App.Models.ColibriClient;
using Colibri.ClientRest;
using Colibri.Models.Requests;
using Colibri.Models.Responses;

namespace Colibri.App.Services.Contracts;

public interface IControlsService
{
	Task<DataColibri<GetControlsResponse>> GetAssignedControlsAsync(GetControlsRequest request);

	Task<BooleanColibriResponse> UpdateControlsAsync(UpdateControlsRequest request);
}
