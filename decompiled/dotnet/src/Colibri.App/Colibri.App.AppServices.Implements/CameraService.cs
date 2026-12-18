using System;
using System.Threading.Tasks;
using Colibri.App.AppServices.Contracts;
using Microsoft.Maui.ApplicationModel;
using Microsoft.Maui.Media;
using Microsoft.Maui.Storage;

namespace Colibri.App.AppServices.Implements;

public class CameraService(ILogService logService) : ICameraService
{
	private readonly ILogService _logService = logService;

	public async Task<FileResult?> TakePhotoAsync()
	{
		try
		{
			if (!MediaPicker.Default.IsCaptureSupported)
			{
				_logService.LogInformation("TakePhotoAsync", "La captura de fotos no está soportada en este dispositivo");
				return null;
			}
			return await MediaPicker.Default.CapturePhotoAsync(new MediaPickerOptions
			{
				Title = "Capturar foto"
			});
		}
		catch (FeatureNotSupportedException exception)
		{
			_logService.LogError("TakePhotoAsync", exception);
			return null;
		}
		catch (PermissionException exception2)
		{
			_logService.LogError("TakePhotoAsync", exception2);
			return null;
		}
		catch (Exception exception3)
		{
			_logService.LogError("TakePhotoAsync", exception3);
			return null;
		}
	}
}
