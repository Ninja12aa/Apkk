using System.Collections.Generic;
using System.Threading;
using System.Threading.Tasks;
using Broxel.Firebase.Api.Services.Base;
using Broxel.Firebase.Api.Services.Interfaces;
using Broxel.Firebase.Models.Api.Requests;

namespace Broxel.Firebase.Api.Services.Implementations;

public class WebNotificationPushApiService(INotificationPushApi api) : WebBaseApiService
{
	public Task RegisterDeviceAsync(string fcmToken, string externalUserId, string userAgent, CancellationToken cancellationToken)
	{
		return WebBaseApiService.AttemptAndRetry_WebAsync(() =>
		{
			string fid = fcmToken.Split(':')[0];
			RegisterDeviceRequest request = new RegisterDeviceRequest(fcmToken, fid, externalUserId);
			Dictionary<string, string> dynamicHeaders = new Dictionary<string, string> { ["User-Agent"] = userAgent };
			return api.RegisterDeviceAsync(request, dynamicHeaders);
		}, cancellationToken, 3, null, "RegisterDeviceAsync");
	}
}
