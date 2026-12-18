using System;
using System.IO;
using System.Text;
using System.Threading.Tasks;
using Colibri.App.AppServices.Contracts;
using Colibri.App.Services.Contracts;
using Microsoft.Maui.Storage;

namespace Colibri.App.Helpers;

public static class DataConverter
{
	public static string ToBase64(string value)
	{
		byte[] bytes = Encoding.UTF8.GetBytes(value);
		return Convert.ToBase64String(bytes);
	}

	public static string FromBase64(string base64Value)
	{
		byte[] array = Convert.FromBase64String(base64Value);
		return Encoding.UTF8.GetString(array);
	}

	public static async Task<byte[]> FileResultToBytesAsync(FileResult fileResult)
	{
		using Stream stream = await fileResult.OpenReadAsync();
		using MemoryStream memoryStream = new MemoryStream();
		await stream.CopyToAsync(memoryStream);
		byte[] array = memoryStream.ToArray();
		IImageCompressionService service = ServiceLocator.GetService<IImageCompressionService>();
		byte[] array2 = service.CompressIfNeeded(fileResult, array);
		if (array2.Length < array.Length)
		{
			ILogService service2 = ServiceLocator.GetService<ILogService>();
			service2.LogInformation("FileResultToBytesAsync", $"Imagen comprimida. Original: {array.Length} bytes | Comprimido: {array2.Length} bytes.");
		}
		return array2;
	}
}
