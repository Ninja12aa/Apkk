using System.Collections.Generic;
using System.Threading.Tasks;
using Broxel.Firebase.Models.Api.Requests;
using Refit;

namespace Broxel.Firebase.Api.Services.Interfaces;

public interface INotificationPushApi
{
	[Post("/api/v1/devices/register")]
	Task RegisterDeviceAsync([Body] RegisterDeviceRequest request, [HeaderCollection] IDictionary<string, string>? dynamicHeaders = null);
}
