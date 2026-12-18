using System;
using System.IO;
using System.Threading.Tasks;
using Colibri.App.AppServices.Contracts;
using Colibri.App.Helpers;
using Microsoft.Maui.Controls;
using Microsoft.Maui.Storage;
using Newtonsoft.Json;

namespace Colibri.App.AppServices.Implements;

public class ResourceService
{
	private readonly ILogService _logService = ServiceLocator.GetService<ILogService>();

	public ResourceDictionary TextResources { get; set; } = new ResourceDictionary();

	public ResourceService()
	{
		Task.Run(async () =>
		{
			await InitAsync();
		}).Wait();
	}

	public async Task InitAsync()
	{
		_logService.LogInformation("ResourceService", "Initializing...");
		try
		{
			await LoadTextResourcesAsync();
			_logService.LogInformation("ResourceService", "Se finalizo la carga de recursos.");
		}
		catch (Exception exception)
		{
			_logService.LogError("ResourceService", exception);
		}
	}

	private async Task LoadTextResourcesAsync()
	{
		_ = 1;
		try
		{
			using Stream streamCopy = await FileSystem.OpenAppPackageFileAsync("AppResources/Raw/Copys/Copys.json");
			using StreamReader readerCopy = new StreamReader(streamCopy);
			dynamic val = JsonConvert.DeserializeObject<object>(await readerCopy.ReadToEndAsync());
			foreach (dynamic item in val)
			{
				TextResources.Add(item.Name, item.Value);
			}
			_logService.LogInformation("TextResourceProvider", "Se finalizó la recuperación de copys desde el archivo local.");
		}
		catch (Exception exception)
		{
			_logService.LogError("ResourceService", exception);
		}
	}
}
