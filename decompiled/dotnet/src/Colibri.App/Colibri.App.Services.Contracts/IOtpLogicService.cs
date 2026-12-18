using System.Threading.Tasks;
using Colibri.App.Models.Otp;

namespace Colibri.App.Services.Contracts;

public interface IOtpLogicService
{
	Task<OtpResponse> SendOtpAsync(OptRequest request);

	Task<OtpResponse> ValidateOtpAsync(OptRequest request);
}
