using Broxel.Firebase.Maui;
using Broxel.Firebase.Maui.Shared;
using Broxel.Firebase.Models.Module;
using Colibri.App.Helpers.Extensions;
using DotNet.Meteor.HotReload.Plugin;

namespace Colibri.App;
/// <summary>
/// Clase MauiProgram - Punto de entrada para la configuración de la aplicación MAUI.
/// </summary>
public static partial class MauiProgram
{
    /// <summary>
    /// Configuración de datos y registro de servicios de una aplicación .NET MAUI.
    /// </summary>
    /// <returns>La aplicación MAUI configurada.</returns>
    public static MauiApp CreateMauiApp()
    {
        var builder = MauiApp.CreateBuilder();

        builder
            .UseMauiApp<App>()
            .UseMauiCommunityToolkit()
            .ConfigureAppSettings()
#if DEBUG
            .EnableHotReload()
#endif
            .ConfigureLifecycleEventsApp()
            .ConfigureThirdParty()
            .RegisterServices()            
            .RegisterViewModels()
            .UseBroxelFirebaseMobile(
                () => new BroxelFirebaseOptions(builder.Configuration["BroxelFirebase:NotificationsBackendUrl"], 
                                                builder.Configuration["BroxelFirebase:ApiKey"]),
                new CrossFirebaseSettings(
                    isAnalyticsEnabled: true,
                    isCloudMessagingEnabled: true,
                    isCrashlyticsEnabled: true
                )
            )
            .RegisterPages();   

        var app = builder.Build();
        ServiceLocator.Initialize(app.Services);

        return app;
    }
}