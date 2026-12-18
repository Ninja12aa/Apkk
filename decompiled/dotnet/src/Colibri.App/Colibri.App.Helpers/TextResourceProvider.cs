using System;
using Colibri.App.AppServices.Contracts;
using Colibri.App.AppServices.Implements;
using Microsoft.Maui.Controls;

namespace Colibri.App.Helpers;

public static class TextResourceProvider
{
	public static void LoadCopiesAsResourceDictionaryAsync()
	{
		ILogService service = ServiceLocator.GetService<ILogService>();
		ResourceService service2 = ServiceLocator.GetService<ResourceService>();
		try
		{
			if (service2.TextResources.Count == 0)
			{
				service.LogInformation("TextResourceProvider", "No se encontraron recursos para agregar al diccionario de recursos.");
				return;
			}
			ResourceDictionary textResources = service2.TextResources;
			Application.Current.Resources.MergedDictionaries.Add(textResources);
			service.LogInformation("TextResourceProvider", "Se finalizó carga de copys al diccionario de recursos.");
		}
		catch (Exception exception)
		{
			service.LogError("TextResourceProvider", exception);
		}
	}

	public static string GetCopy(string key)
	{
		try
		{
			if (Application.Current == null || Application.Current.Resources == null)
			{
				return string.Empty;
			}
			if (Application.Current.Resources.TryGetValue(key, out var value))
			{
				return value?.ToString() ?? string.Empty;
			}
		}
		catch
		{
		}
		return string.Empty;
	}
}
