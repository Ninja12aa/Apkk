using System;
using System.Collections.Generic;
using System.Threading.Tasks;
using Colibri.App.AppServices.Contracts;
using Microsoft.Maui.Devices;
using Microsoft.Maui.Storage;

namespace Colibri.App.AppServices.Implements;

public class FilePickerService(ILogService logService) : IFilePickerService
{
	private readonly ILogService _logService = logService;

	private static readonly FilePickerFileType AllowedFileTypes = new FilePickerFileType(new Dictionary<DevicePlatform, IEnumerable<string>>
	{
		{
			DevicePlatform.iOS,
			new string[2] { "public.image", "com.adobe.pdf" }
		},
		{
			DevicePlatform.Android,
			new string[4] { "image/png", "image/jpeg", "image/jpg", "application/pdf" }
		}
	});

	public async Task<FileResult?> PickFileAsync()
	{
		try
		{
			FileResult fileResult = await FilePicker.Default.PickAsync(new PickOptions
			{
				PickerTitle = "Seleccionar archivo",
				FileTypes = AllowedFileTypes
			});
			if (fileResult != null)
			{
				_logService.LogInformation("PickFileAsync", "Archivo seleccionado: " + fileResult.FileName + " - Tipo: " + fileResult.ContentType);
			}
			return fileResult;
		}
		catch (Exception exception)
		{
			_logService.LogError("PickFileAsync", exception);
			return null;
		}
	}
}
