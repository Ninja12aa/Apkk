using System;
using Microsoft.Extensions.DependencyInjection;

namespace Colibri.App.Helpers;

public static class ServiceLocator
{
	public static IServiceProvider Services { get; private set; }

	public static void Initialize(IServiceProvider serviceProvider)
	{
		Services = serviceProvider;
	}

	public static T GetService<T>()
	{
		return Services.GetService<T>();
	}
}
