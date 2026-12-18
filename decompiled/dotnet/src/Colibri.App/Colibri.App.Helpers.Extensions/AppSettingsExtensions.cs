using System.IO;
using System.Reflection;
using Microsoft.Extensions.Configuration;
using Microsoft.Maui.Hosting;

namespace Colibri.App.Helpers.Extensions;

public static class AppSettingsExtensions
{
	public static MauiAppBuilder ConfigureAppSettings(this MauiAppBuilder builder)
	{
		using Stream stream = Assembly.GetExecutingAssembly().GetManifestResourceStream("Colibri.App.appsettings.json");
		if (stream != null)
		{
			IConfigurationRoot configurationRoot = new ConfigurationBuilder().AddJsonStream(stream).Build();
			builder.Configuration.AddConfiguration(configurationRoot);
		}
		return builder;
	}
}
