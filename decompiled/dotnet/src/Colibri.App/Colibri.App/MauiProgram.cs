using Broxel.Firebase.Maui;
using Broxel.Firebase.Maui.Shared;
using Broxel.Firebase.Models.Module;
using Colibri.App.Helpers;
using Colibri.App.Helpers.Extensions;
using CommunityToolkit.Maui;
using Microsoft.Maui.Controls.Hosting;
using Microsoft.Maui.Hosting;

namespace Colibri.App;

public static class MauiProgram
{
	public static MauiApp CreateMauiApp()
	{
		MauiAppBuilder builder = MauiApp.CreateBuilder();
		builder.UseMauiApp<App>().UseMauiCommunityToolkit().ConfigureAppSettings()
			.ConfigureLifecycleEventsApp()
			.ConfigureThirdParty()
			.RegisterServices()
			.RegisterViewModels()
			.UseBroxelFirebaseMobile(() => new BroxelFirebaseOptions(builder.Configuration["BroxelFirebase:NotificationsBackendUrl"], builder.Configuration["BroxelFirebase:ApiKey"]), new CrossFirebaseSettings())
			.RegisterPages();
		MauiApp mauiApp = builder.Build();
		ServiceLocator.Initialize(mauiApp.Services);
		return mauiApp;
	}
}
