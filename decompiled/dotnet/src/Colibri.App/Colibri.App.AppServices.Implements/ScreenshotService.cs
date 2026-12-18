using System;
using System.IO;
using System.Threading.Tasks;
using Colibri.App.AppServices.Contracts;
using Microsoft.Maui;
using Microsoft.Maui.Controls;
using Microsoft.Maui.Media;
using Microsoft.Maui.Storage;

namespace Colibri.App.AppServices.Implements;

public class ScreenshotService : IScreenshotService
{
	public async Task<(string title, string path)> TakeScreenshotAsync(View content)
	{
		if (!Screenshot.Default.IsCaptureSupported)
		{
			return (title: string.Empty, path: string.Empty);
		}
		using Stream stream = await (await content.CaptureAsync()).OpenReadAsync();
		string nameFile = "transaction_" + DateTime.Now.ToString("yyyyMMddHHmmss") + ".png";
		string appDataDirectory = FileSystem.Current.AppDataDirectory;
		string filePath = Path.Combine(appDataDirectory, nameFile);
		try
		{
			Directory.CreateDirectory(appDataDirectory);
			using (FileStream fileStream = File.Create(filePath))
			{
				stream.Seek(0L, SeekOrigin.Begin);
				await stream.CopyToAsync(fileStream);
			}
			return (title: nameFile, path: filePath);
		}
		catch (Exception ex)
		{
			Console.WriteLine("Error al guardar la captura de pantalla: " + ex.Message);
			return (title: string.Empty, path: string.Empty);
		}
	}
}
