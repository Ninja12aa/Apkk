using System;
using System.Threading;
using System.Threading.Tasks;
using Broxel.Firebase.Models.Abstractions;
using Broxel.Firebase.Models.DTOs;
using Colibri.App.AppServices.Contracts;
using Colibri.App.Helpers;
using Colibri.App.Models.Enums.Analytics;
using Colibri.App.Services.Contracts;
using Microsoft.Maui.ApplicationModel;
using Microsoft.Maui.Storage;

namespace Colibri.App.AppServices.Implements;

public sealed class PushNotificationService : IPushNotificationService
{
	private static bool _initialized;

	private readonly ILogService _logService;

	private readonly IAnalyticsService _analyticsService;

	private readonly IMessagingService _messagingService;

	private readonly IColibriNotificationService _colibriNotificationService;

	private readonly SemaphoreSlim _firebaseRegistrationSemaphore = new SemaphoreSlim(1, 1);

	public PushNotificationService(ILogService logService, IAnalyticsService analyticsService, IMessagingService messagingService = null, IColibriNotificationService colibriNotificationService = null)
	{
		_logService = logService;
		_analyticsService = analyticsService;
		_messagingService = messagingService;
		_colibriNotificationService = colibriNotificationService;
	}

	public async Task InitializeAsync()
	{
		if (_initialized)
		{
			return;
		}
		_initialized = true;
		if (_messagingService == null)
		{
			_logService?.LogInformation("InitializeAsync", "IMessagingService no está registrado; se omite inicialización de push.");
			return;
		}
		RegisterEventHandlers();
		try
		{
			await EnsureAndroidPostNotificationsPermissionAsync();
			await _messagingService.CheckPermissionsAsync();
			string text = await _messagingService.GetTokenAsync();
			if (!string.IsNullOrWhiteSpace(text))
			{
				Console.WriteLine("[Firebase] GetTokenAsync(): " + text);
				await UpdateFirebaseTokenAsync(text);
			}
		}
		catch (Exception exception)
		{
			_logService?.LogError("InitializeAsync", exception);
		}
	}

	public async Task UpdateFirebaseTokenAsync(string token, CancellationToken cancellationToken = default(CancellationToken))
	{
		if (string.IsNullOrWhiteSpace(token))
		{
			return;
		}
		try
		{
			if (!string.Equals(await SecureStorage.Default.GetAsync("FirebaseToken"), token, StringComparison.Ordinal))
			{
				await SecureStorage.Default.SetAsync("FirebaseToken", token);
			}
			await TryRegisterFirebaseDeviceAsync(cancellationToken);
		}
		catch (Exception exception)
		{
			_logService?.LogError("UpdateFirebaseTokenAsync", exception);
		}
	}

	public async Task TryRegisterFirebaseDeviceAsync(CancellationToken cancellationToken = default(CancellationToken))
	{
		if (_messagingService == null)
		{
			return;
		}
		await _firebaseRegistrationSemaphore.WaitAsync(cancellationToken);
		try
		{
			string userId = await SecureStorage.Default.GetAsync("Sub");
			if (string.IsNullOrWhiteSpace(userId))
			{
				return;
			}
			string firebaseToken = await SecureStorage.Default.GetAsync("FirebaseToken");
			if (string.IsNullOrWhiteSpace(firebaseToken))
			{
				firebaseToken = await _messagingService.GetTokenAsync();
				if (!string.IsNullOrWhiteSpace(firebaseToken))
				{
					await SecureStorage.Default.SetAsync("FirebaseToken", firebaseToken);
				}
			}
			if (!string.IsNullOrWhiteSpace(firebaseToken))
			{
				string lastUser = await SecureStorage.Default.GetAsync("FirebaseUserLastRegistered");
				string a = await SecureStorage.Default.GetAsync("FirebaseTokenLastRegistered");
				if (!string.Equals(lastUser, userId, StringComparison.Ordinal) || !string.Equals(a, firebaseToken, StringComparison.Ordinal))
				{
					await _messagingService.RegisterDeviceAsync(userId, cancellationToken);
					await SecureStorage.Default.SetAsync("FirebaseUserLastRegistered", userId);
					await SecureStorage.Default.SetAsync("FirebaseTokenLastRegistered", firebaseToken);
					_logService?.LogInformation("TryRegisterFirebaseDeviceAsync", "Dispositivo registrado/actualizado en backend de notificaciones.");
				}
			}
		}
		catch (Exception exception)
		{
			_logService?.LogError("TryRegisterFirebaseDeviceAsync", exception);
		}
		finally
		{
			_firebaseRegistrationSemaphore.Release();
		}
	}

	private void RegisterEventHandlers()
	{
		_messagingService.TokenReceived += async (object? _, string token) =>
		{
			try
			{
				_logService?.LogInformation("FCM Token", token);
				await UpdateFirebaseTokenAsync(token);
			}
			catch (Exception exception)
			{
				_logService?.LogError("TokenReceived", exception);
			}
		};
		_messagingService.NotificationReceived += (object? sender, NotificationPayload payload) =>
		{
			_logService?.LogInformation("NotificationReceived", $"Title='{payload?.Title}', Body='{payload?.Body}'");
			if (payload != null)
			{
				_colibriNotificationService?.OnFcmMessageReceived(sender, payload);
			}
		};
		_messagingService.NotificationTapped += (object? _, NotificationPayload payload) =>
		{
			_logService?.LogInformation("NotificationTapped", $"Title='{payload?.Title}', Body='{payload?.Body}'");
			_analyticsService?.LogEvent(AnalyticsEvent.NotificationOpen, ("source", AnalyticsContentType.Push.GetEnumDescription()), ("has_title", !string.IsNullOrWhiteSpace(payload?.Title)), ("has_body", !string.IsNullOrWhiteSpace(payload?.Body)));
		};
	}

	private static async Task EnsureAndroidPostNotificationsPermissionAsync()
	{
		if (OperatingSystem.IsAndroidVersionAtLeast(33) && await Permissions.CheckStatusAsync<Permissions.PostNotifications>() != PermissionStatus.Granted)
		{
			PermissionStatus permissionStatus = await Permissions.RequestAsync<Permissions.PostNotifications>();
			Console.WriteLine($"[Notifications] POST_NOTIFICATIONS status: {permissionStatus}");
			if (permissionStatus != PermissionStatus.Granted)
			{
				Console.WriteLine("[Notifications] Permission not granted. User may need to enable it in Settings.");
			}
		}
	}
}
