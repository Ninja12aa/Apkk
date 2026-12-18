using System;
using System.Linq;
using System.Threading;
using System.Threading.Tasks;
using System.Timers;
using Colibri.App.AppServices.Contracts;
using Colibri.App.Data;
using Colibri.App.Helpers;
using Colibri.App.Models.Enums;
using Colibri.App.Models.Enums.Analytics;
using Colibri.App.Services.Contracts;
using CommunityToolkit.Mvvm.Messaging;
using Microsoft.Extensions.Configuration;
using Microsoft.Maui.ApplicationModel;
using Microsoft.Maui.Controls;
using Microsoft.Maui.Devices;
using Microsoft.Maui.Storage;
using The49.Maui.BottomSheet;

namespace Colibri.App.AppServices.Managers;

public class SessionManager
{
	private readonly System.Timers.Timer _idleTimer = new System.Timers.Timer();

	private bool _startBackgroundIdle;

	private DateTime _lastTimeOfUserInteraction = DateTime.UtcNow;

	private LocalDbService _localDb;

	private ISignalRService _signalR;

	private ILogService _logService;

	private IConfiguration _configuration;

	private ICryptSecurityService _cryptographySecurity;

	private ICrashlyticsService _crashlyticsService;

	private IAnalyticsService _analyticsService;

	public const string AccessTokenKey = "AccessTokenKey";

	public const string RefreshTokenKey = "RefreshTokenKey";

	public const string UserNameKey = "UserNameKey";

	public const string EmailKey = "EmailKey";

	public const string Sub = "Sub";

	public const string SignalRToken = "SignalRToken";

	public const string FirebaseToken = "FirebaseToken";

	public const string FirebaseTokenLastRegistered = "FirebaseTokenLastRegistered";

	public const string FirebaseUserLastRegistered = "FirebaseUserLastRegistered";

	public const string SubscriptionId = "SubscriptionId";

	public const string LadaKey = "LadaKey";

	public const string PhoneNumberKey = "PhoneNumberKey";

	public const string UserSecretKey = "UserSecretKey";

	private double CloseSessionInterval { get; set; } = 180000.0;

	private double CloseSessionIntervalOnResume { get; set; } = 60000.0;

	private bool AppInBackground { get; set; }

	public bool IsActiveUserSession { get; private set; }

	public CancellationTokenSource CtsPopUps { get; set; }

	public bool IsFirstNotificationAlert { get; set; }

	public bool ConfirmedEmail { get; set; }

	public bool ConfirmedPhone { get; set; }

	public string UserToken { get; set; }

	public static SessionManager Instance { get; } = new SessionManager();

	public void Init(LocalDbService localDb, ISignalRService signalR, ILogService logService, IConfiguration configuration, ICryptSecurityService cryptographySecurity)
	{
		_localDb = localDb;
		_signalR = signalR;
		_logService = logService;
		_configuration = configuration;
		_cryptographySecurity = cryptographySecurity;
		_crashlyticsService = ServiceLocator.GetService<ICrashlyticsService>();
		_analyticsService = ServiceLocator.GetService<IAnalyticsService>();
		SetIdleTimer();
	}

	public async Task StartUserSessionManagementAsync(string id, string email, string fullName, string accessToken, string refreshToken, string lada, string phone, string encryptedSecretKey)
	{
		_ = 1;
		try
		{
			IsActiveUserSession = true;
			await CleanUserDataSesionAsync();
			await SaveUserDataSesionAsync(id, email, fullName, accessToken, refreshToken, lada, phone, encryptedSecretKey);
			StartIdleTimer();
		}
		catch (Exception exception)
		{
			_logService.LogError("StartUserSessionManagementAsync", exception);
		}
	}

	public void ResetIdleTimer()
	{
		if (_idleTimer.Enabled)
		{
			_idleTimer.Interval = CloseSessionInterval;
		}
	}

	public async Task<string> GetRefreshTokenKeyAsync()
	{
		string setting = string.Empty;
		try
		{
			await SecureStorage.Default.GetAsync("RefreshTokenKey");
		}
		catch (Exception exception)
		{
			_logService.LogError("GetRefreshTokenKeyAsync", exception);
		}
		return setting;
	}

	public async Task UpdateUserDataSesionAsync(string data)
	{
		try
		{
			await SecureStorage.Default.SetAsync("RefreshTokenKey", data);
		}
		catch (Exception exception)
		{
			_logService.LogError("UpdateUserDataSesionAsync", exception);
		}
	}

	public async Task LogOutSessionAsync(LogoutType logoutType = LogoutType.User)
	{
		if (MainThread.IsMainThread)
		{
			_logService.LogInformation("LogOutSessionAsync", $"Cierre de sesión desde el hilo Main Thread. Causa: {logoutType}");
			await CloseSessionAsync(logoutType);
			return;
		}
		_logService.LogInformation("LogOutSessionAsync", $"Cierre de sesión forzando hilo Main Thread. Causa: {logoutType}");
		MainThread.BeginInvokeOnMainThread(async () =>
		{
			await CloseSessionAsync(logoutType);
		});
	}

	public void OnSleep()
	{
		if (IsActiveUserSession)
		{
			AppInBackground = true;
			_startBackgroundIdle = true;
			_lastTimeOfUserInteraction = DateTime.UtcNow;
		}
	}

	public async void OnResumeAsync()
	{
		if (IsActiveUserSession && _startBackgroundIdle)
		{
			AppInBackground = false;
			if (DateTime.UtcNow.Subtract(_lastTimeOfUserInteraction).TotalMilliseconds > CloseSessionIntervalOnResume)
			{
				await LogOutSessionAsync(LogoutType.DueToInactivity);
			}
		}
	}

	public async Task<bool> ValidateSecureUserSecretAsync(string userSecret)
	{
		bool result = false;
		try
		{
			string cipherText = await SecureStorage.Default.GetAsync("UserSecretKey");
			string value = _cryptographySecurity.Decrypt(cipherText);
			if (userSecret.Equals(value))
			{
				result = true;
			}
		}
		catch (Exception exception)
		{
			_logService.LogError("ValidateSecureUserSecretAsync", exception);
		}
		return result;
	}

	public async Task<string> GetUserContactDetailsAsync(VerificationType type)
	{
		string contactDetail = string.Empty;
		try
		{
			switch (type)
			{
			case VerificationType.SMS:
				contactDetail = await SecureStorage.Default.GetAsync("PhoneNumberKey");
				break;
			case VerificationType.Email:
				contactDetail = await SecureStorage.Default.GetAsync("EmailKey");
				break;
			}
		}
		catch (Exception exception)
		{
			_logService.LogError("GetUserContactDetailsAsync", exception);
		}
		return contactDetail;
	}

	private void SetIdleTimer(double? interval = null)
	{
		_idleTimer.AutoReset = false;
		_idleTimer.Interval = interval ?? CloseSessionInterval;
		_idleTimer.Elapsed += OnIdleTimerElapsedAsync;
	}

	private void StartIdleTimer()
	{
		_idleTimer.Enabled = true;
	}

	private void StopIdleTimer()
	{
		_idleTimer.Enabled = false;
	}

	private async void OnIdleTimerElapsedAsync(object sender, ElapsedEventArgs e)
	{
		if (!AppInBackground)
		{
			await LogOutSessionAsync(LogoutType.DueToInactivity);
		}
	}

	private async Task SaveUserDataSesionAsync(string id, string email, string fullName, string accessToken, string refreshToken, string lada, string phone, string encryptedSecretKey)
	{
		_ = 8;
		try
		{
			await SecureStorage.Default.SetAsync("AccessTokenKey", accessToken);
			await SecureStorage.Default.SetAsync("RefreshTokenKey", refreshToken);
			await SecureStorage.Default.SetAsync("UserNameKey", fullName);
			await SecureStorage.Default.SetAsync("EmailKey", email);
			lada = (string.IsNullOrEmpty(lada) ? _configuration["OnboardingServices:ManagerBoom:DefaultLada"] : lada);
			lada = lada.Replace("+", "");
			await SecureStorage.Default.SetAsync("LadaKey", lada);
			await SecureStorage.Default.SetAsync("PhoneNumberKey", phone);
			await SecureStorage.Default.SetAsync("Sub", id);
			await SecureStorage.Default.SetAsync("UserSecretKey", encryptedSecretKey);
			await CreateSubscriptionIdForRequestAsync(email);
			_crashlyticsService?.SetUserId(id);
			_analyticsService?.SetUserId(id);
			_analyticsService?.LogEvent(AnalyticsEvent.Login);
			ServiceLocator.GetService<IPushNotificationService>()?.TryRegisterFirebaseDeviceAsync().ContinueWith((Task task) =>
			{
				if (task.Exception != null)
				{
					_logService?.LogError("SaveUserDataSesionAsync_FirebaseRegistration", task.Exception);
				}
			}, TaskScheduler.Default);
		}
		catch (Exception exception)
		{
			_logService.LogError("SaveUserDataSesionAsync", exception);
		}
	}

	public async Task CleanUserDataSesionAsync()
	{
		try
		{
			SecureStorage.Default.RemoveAll();
			await _localDb.CleanUserSessionDataAsync();
		}
		catch (Exception exception)
		{
			_logService.LogError("CleanUserDataSesion", exception);
		}
	}

	private async Task CreateSubscriptionIdForRequestAsync(string email)
	{
		_ = string.Empty;
		string text = Guid.NewGuid().ToString();
		string text2 = $"{text}|Mobile|{DeviceInfo.Platform}|App|{email}";
		_logService.LogInformation("CreateSubscriptionIdForRequest", "Token para conexion a SignalR generado");
		string signalRToken = DataConverter.ToBase64($"{text2}|Mobile|{DeviceInfo.Platform}|App|{email}");
		await SecureStorage.Default.SetAsync("SignalRToken", signalRToken);
		string firebaseToken = _configuration["ConfigLocal:FirebaseTokenDevice"];
		await SecureStorage.Default.SetAsync("FirebaseToken", firebaseToken);
		string text3 = "SignalR&" + signalRToken + "|Firebase&" + firebaseToken;
		await SecureStorage.Default.SetAsync("SubscriptionId", text3);
	}

	private async Task CloseSessionAsync(LogoutType logoutType)
	{
		if (!IsActiveUserSession)
		{
			_logService.LogInformation("CloseSessionAsync", "La sesión del usuario ya ha invocado. Intento de cierre por:" + Enum.GetName(logoutType));
			return;
		}
		try
		{
			_analyticsService?.LogEvent(AnalyticsEvent.Logout, ("logout_type", Enum.GetName(logoutType) ?? logoutType.ToString()));
			IsActiveUserSession = false;
			ConfirmedEmail = false;
			ConfirmedPhone = false;
			_crashlyticsService?.ClearUser();
			_analyticsService?.ClearUser();
			StopIdleTimer();
			if (Shell.Current?.Navigation?.NavigationStack != null)
			{
				Page[] array = Shell.Current.Navigation.NavigationStack.ToArray();
				for (int num = array.Length - 1; num > 0; num--)
				{
					Shell.Current.Navigation.RemovePage(array[num]);
				}
			}
			if (logoutType != LogoutType.User)
			{
				CloseAllBottomSheets();
			}
			WeakReferenceMessenger.Default.Reset();
			await _signalR.StopConnectionAsync();
			if (logoutType != LogoutType.ClearSessionAndRedirect)
			{
				await ((App)Application.Current).ShowLoginPageAsync(logoutType);
			}
			_logService.LogInformation("CloseSessionAsync", "Se finalizo la sesión del usuario.");
		}
		catch (Exception exception)
		{
			_logService.LogError("CloseSessionAsync", exception);
			await ((App)Application.Current).ShowLoginPageAsync(logoutType);
		}
	}

	private static void CloseAllBottomSheets()
	{
		WeakReferenceMessenger.Default.Send(new BottomSheet());
	}
}
