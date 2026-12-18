using System;
using Colibri.App.AppServices.Contracts;
using Colibri.App.AppServices.Implements;
using Colibri.App.AppServices.Managers;
using Colibri.App.Data;
using Colibri.App.Services;
using Colibri.App.Services.Contracts;
using Colibri.App.Services.Implements;
using CommunityToolkit.Mvvm.Messaging;
using Microsoft.Extensions.Configuration;
using Microsoft.Extensions.DependencyInjection;
using Microsoft.Maui.Hosting;

namespace Colibri.App.Helpers.Extensions;

public static class ServicesExtensions
{
	public const string ColibriClient = "ColibriClient";

	public const string ColibriClientExtended = "ColibriClientExtended";

	public const string ManagerBoom = "ManagerBoom";

	public const string BackOfficeServ = "BackOfficeServ";

	public static MauiAppBuilder RegisterServices(this MauiAppBuilder builder)
	{
		builder.Services.AddSingleton<ISecureStorageService, SecureStorageService>();
		builder.Services.AddSingleton<LocalDbService>();
		builder.Services.AddSingleton<ResourceService>();
		builder.Services.AddSingleton<ILogService, LogService>();
		builder.Services.AddSingleton<ICrashlyticsService, CrashlyticsService>();
		builder.Services.AddSingleton<IAnalyticsService, AnalyticsService>();
		builder.Services.AddSingleton<IPushNotificationService, PushNotificationService>();
		builder.Services.AddSingleton<ILoadingService, LoadingService>();
		builder.Services.AddSingleton<IAlertService, AlertService>();
		builder.Services.AddSingleton<IBrowserService, BrowserService>();
		builder.Services.AddSingleton<ThemeManager>();
		builder.Services.AddSingleton<IActionsService, ActionsService>();
		builder.Services.AddSingleton((Func<IServiceProvider, ICryptSecurityService>)((IServiceProvider provider) =>
		{
			IConfiguration requiredService = provider.GetRequiredService<IConfiguration>();
			string key = requiredService["CryptographySecurity:AesKey"];
			string iv = requiredService["CryptographySecurity:AesIv"];
			return new CryptSecurityService(key, iv);
		}));
		builder.Services.AddSingleton<IAppUpdateService, AppUpdateService>();
		builder.Services.AddSingleton<ICameraService, CameraService>();
		builder.Services.AddSingleton<IFilePickerService, FilePickerService>();
		builder.Services.AddSingleton<IScreenshotService, ScreenshotService>();
		builder.Services.AddSingleton<IShareService, ShareService>();
		builder.Services.AddSingleton<IConnectivityService, ConnectivityService>();
		builder.Services.AddSingleton<IBiometricAuthService, BiometricAuthService>();
		builder.Services.AddSingleton((IMessenger)WeakReferenceMessenger.Default);
		builder.Services.AddHttpClient("CutomAppHttpClient").AddPolicyHandler(PolicyExtensions.GetRetryPolicy()).AddPolicyHandler(PolicyExtensions.GetTimeoutPolicy());
		builder.Services.AddSingleton<ILoginService, LoginService>();
		builder.Services.AddSingleton<SsoTokenClient>();
		builder.Services.AddSingleton<ISignalRService, SignalRService>();
		builder.Services.AddSingleton<IColibriNotificationService, ColibriNotificationService>();
		builder.Services.AddHttpClient<ColibriClientService>("ColibriClient").AddPolicyHandler(PolicyExtensions.GetTimeoutPolicy()).AddPolicyHandler(PolicyExtensions.GetRetryPolicy());
		builder.Services.AddHttpClient<ColibriClientService>("ColibriClientExtended").AddPolicyHandler(PolicyExtensions.GetTimeoutPolicy(40));
		builder.Services.AddTransient<ColibriClientService>();
		builder.Services.AddSingleton<IAppSettingsService, AppSettingsService>();
		builder.Services.AddSingleton<IAccountLogicService, AccountLogicService>();
		builder.Services.AddSingleton<ICardLogicService, CardLogicService>();
		builder.Services.AddSingleton<IMovementLogicService, MovementLogicService>();
		builder.Services.AddTransient<ITransferC2CLogicService, TransferC2CLogicService>();
		builder.Services.AddTransient<IRequestFundsService, RequestFundsService>();
		builder.Services.AddTransient<IAppStatusService, AppStatusService>();
		builder.Services.AddTransient<IControlsService, ControlsService>();
		builder.Services.AddSingleton<ISettingsService, SettingsService>();
		builder.Services.AddSingleton<IExpenseVerificationService, ExpenseVerificationService>();
		builder.Services.AddSingleton<IAccountStatementService, AccountStatementService>();
		builder.Services.AddHttpClient<OtpLogicService>("ManagerBoom").AddPolicyHandler(PolicyExtensions.GetRetryPolicy()).AddPolicyHandler(PolicyExtensions.GetTimeoutPolicy());
		builder.Services.AddTransient<IOtpLogicService, OtpLogicService>();
		builder.Services.AddHttpClient<ClarificationService>("BackOfficeServ").AddPolicyHandler(PolicyExtensions.GetRetryPolicy()).AddPolicyHandler(PolicyExtensions.GetTimeoutPolicy());
		builder.Services.AddTransient<IClarificationService, ClarificationService>();
		builder.Services.AddSingleton<IImageCompressionService, ImageCompressionService>();
		return builder;
	}
}
