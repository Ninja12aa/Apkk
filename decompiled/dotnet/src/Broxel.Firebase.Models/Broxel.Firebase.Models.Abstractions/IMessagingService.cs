using System;
using System.Threading;
using System.Threading.Tasks;
using Broxel.Firebase.Models.DTOs;

namespace Broxel.Firebase.Models.Abstractions;

public interface IMessagingService
{
	event EventHandler<string> TokenReceived;

	event EventHandler<NotificationPayload> NotificationReceived;

	event EventHandler<NotificationPayload> NotificationTapped;

	Task<string> GetTokenAsync();

	Task RegisterDeviceAsync(string userId, CancellationToken cancellationToken = default(CancellationToken));

	Task CheckPermissionsAsync();

	Task SubscribeToTopicAsync(string topic);

	Task UnsubscribeFromTopicAsync(string topic);
}
