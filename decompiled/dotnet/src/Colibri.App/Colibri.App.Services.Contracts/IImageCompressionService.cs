using Microsoft.Maui.Storage;

namespace Colibri.App.Services.Contracts;

public interface IImageCompressionService
{
	byte[] CompressIfNeeded(FileResult fileResult, byte[] fileBytes);
}
