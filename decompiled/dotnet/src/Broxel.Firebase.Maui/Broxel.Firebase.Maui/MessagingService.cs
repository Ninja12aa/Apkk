#define TRACE
using System;
using System.Collections.Generic;
using System.Diagnostics;
using System.Linq;
using System.Threading;
using System.Threading.Tasks;
using Broxel.Firebase.Api.Services.Implementations;
using Broxel.Firebase.CloudMessaging.Shared;
using Broxel.Firebase.CloudMessaging.Shared.EventArgs;
using Broxel.Firebase.Models.Abstractions;
using Broxel.Firebase.Models.DTOs;

namespace Broxel.Firebase.Maui;

internal sealed class MessagingService : IMessagingService, IDisposable
{
	private readonly IFirebaseCloudMessaging _firebaseCloudMessaging;

	private readonly NotificationPushApiService _notificationPushApiService;

	public event EventHandler<string>? TokenReceived;

	public event EventHandler<NotificationPayload>? NotificationReceived;

	public event EventHandler<NotificationPayload>? NotificationTapped;

	public MessagingService(IFirebaseCloudMessaging firebaseCloudMessaging, NotificationPushApiService notificationPushApiService)
	{
		_firebaseCloudMessaging = firebaseCloudMessaging ?? throw new ArgumentNullException("firebaseCloudMessaging");
		_notificationPushApiService = notificationPushApiService ?? throw new ArgumentNullException("notificationPushApiService");
		_firebaseCloudMessaging.TokenChanged += OnTokenChanged;
		_firebaseCloudMessaging.NotificationReceived += OnNotificationReceived;
		_firebaseCloudMessaging.NotificationTapped += OnNotificationTapped;
	}

	public Task<string> GetTokenAsync()
	{
		return _firebaseCloudMessaging.GetTokenAsync();
	}

	public Task CheckPermissionsAsync()
	{
		return _firebaseCloudMessaging.CheckIfValidAsync();
	}

	public Task SubscribeToTopicAsync(string topic)
	{
		return _firebaseCloudMessaging.SubscribeToTopicAsync(topic);
	}

	public Task UnsubscribeFromTopicAsync(string topic)
	{
		return _firebaseCloudMessaging.UnsubscribeFromTopicAsync(topic);
	}

	private void OnTokenChanged(object? sender, FcmTokenChangedEventArgs e)
	{
		if (!string.IsNullOrEmpty(e.Token))
		{
			TokenReceived?.Invoke(this, e.Token);
			Trace.TraceInformation("FCM Token: " + e.Token);
		}
	}

	public async Task RegisterDeviceAsync(string userId, CancellationToken cancellationToken = default(CancellationToken))
	{
		string fcmToken = await _firebaseCloudMessaging.GetTokenAsync();
		await _notificationPushApiService.RegisterDeviceAsync(fcmToken, userId, cancellationToken).ConfigureAwait(false);
	}

	private void OnNotificationReceived(object? sender, FcmNotificationReceivedEventArgs e)
	{
		if (e.Notification != null)
		{
			NotificationPayload notificationPayload = ConvertToNotificationPayload(e.Notification);
			NotificationReceived?.Invoke(this, notificationPayload);
		}
	}

	private void OnNotificationTapped(object? sender, FcmNotificationTappedEventArgs e)
	{
		if (e.Notification != null)
		{
			NotificationPayload notificationPayload = ConvertToNotificationPayload(e.Notification);
			NotificationTapped?.Invoke(this, notificationPayload);
		}
	}

	private static NotificationPayload ConvertToNotificationPayload(FcmNotification fcmNotification)
	{
		IDictionary<string, string>? data = fcmNotification.Data;
		Dictionary<string, string> data2 = ((data != null) ? data.ToDictionary((KeyValuePair<string, string> kvp) => kvp.Key, (KeyValuePair<string, string> kvp) => kvp.Value) : null) ?? new Dictionary<string, string>();
		return new NotificationPayload(fcmNotification.Title, fcmNotification.Body, data2);
	}

	public void Dispose()
	{
		_firebaseCloudMessaging.TokenChanged -= OnTokenChanged;
		_firebaseCloudMessaging.NotificationReceived -= OnNotificationReceived;
		_firebaseCloudMessaging.NotificationTapped -= OnNotificationTapped;
	}
}
