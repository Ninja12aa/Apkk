using Colibri.App.Services.Contracts;
using Microsoft.Maui.Storage;

namespace Colibri.App.Services.Implements;

public class ImageCompressionService : IImageCompressionService
{
	public virtual byte[] CompressIfNeeded(FileResult fileResult, byte[] fileBytes)
	{
		return fileBytes;
	}
}
