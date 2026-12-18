using System;
using System.Threading;
using System.Threading.Tasks;
using Broxel.Firebase.Api.Services.Base;
using Broxel.Firebase.Api.Services.Interfaces;
using Broxel.Firebase.Models.Api.Requests;

namespace Broxel.Firebase.Api.Services.Implementations;

public class NotificationPushApiService(INotificationPushApi api) : MobileBaseApiService
{
	public Task RegisterDeviceAsync(string fcmToken, string externalUserId, CancellationToken cancellationToken)
	{
		if (string.IsNullOrWhiteSpace(fcmToken))
		{
			throw new ArgumentNullException("fcmToken");
		}
		if (string.IsNullOrWhiteSpace(externalUserId))
		{
			throw new ArgumentNullException("externalUserId");
		}
		return MobileBaseApiService.AttemptAndRetry_MobileAsync(() =>
		{
			string fid = fcmToken.Split(':')[0];
			return api.RegisterDeviceAsync(new RegisterDeviceRequest(fcmToken, fid, externalUserId));
		}, cancellationToken, 3, null, "RegisterDeviceAsync");
	}
}
