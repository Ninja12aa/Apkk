using System.Threading.Tasks;
using Colibri.App.Models.ColibriClient;
using Colibri.Models.Requests;
using Colibri.Models.Responses;

namespace Colibri.App.Services.Contracts;

public interface ISettingsService
{
	Task<DataColibri<GetSettingProductCustomerByKeyResponse>> GetSettingProductCustomerByKeyAsync(GetSettingProductCustomerByKeyRequest request);
}
