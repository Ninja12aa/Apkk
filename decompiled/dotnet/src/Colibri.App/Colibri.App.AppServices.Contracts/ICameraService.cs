using System.Threading.Tasks;
using Microsoft.Maui.Storage;

namespace Colibri.App.AppServices.Contracts;

public interface ICameraService
{
	Task<FileResult?> TakePhotoAsync();
}
