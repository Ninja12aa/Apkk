using Colibri.App.Controls;
using Colibri.App.Platforms.Android.Handlers;
using Controls.UserDialogs.Maui;
using FFImageLoading.Maui;
using Microsoft.Extensions.DependencyInjection;
using Microsoft.Maui.Hosting;
using Plugin.Maui.Biometric;
using The49.Maui.BottomSheet;

namespace Colibri.App.Helpers.Extensions;

public static class ThirdPartyExtensions
{
	public static MauiAppBuilder ConfigureThirdParty(this MauiAppBuilder builder)
	{
		builder.UseBottomSheet().UseFFImageLoading().UseUserDialogs(() =>
		{
			AlertConfig.DefaultMessageFontFamily = "Roboto-Regular.ttf";
		})
			.ConfigureFonts((IFontCollection fonts) =>
			{
				fonts.AddFont("Roboto-Black.ttf", "RobotoBlack");
				fonts.AddFont("Roboto-Bold.ttf", "RobotoBold");
				fonts.AddFont("Roboto-Light.ttf", "RobotoLight");
				fonts.AddFont("Roboto-Medium.ttf", "RobotoMedium");
				fonts.AddFont("Roboto-Regular.ttf", "RobotoRegular");
				fonts.AddFont("Broxel.ttf", "BroxelIcons");
				fonts.AddFont("fa-solid-900.ttf", "FASolid");
				fonts.AddFont("fa-light-300.ttf", "FALight");
				fonts.AddFont("fa-regular-400.ttf", "FARegular");
			})
			.ConfigureMauiHandlers((IMauiHandlersCollection handlers) =>
			{
				handlers.AddHandler<HybridWebView, HybridWebViewHandler>();
			});
		builder.Services.AddSingleton(BiometricAuthenticationService.Default);
		return builder;
	}
}
