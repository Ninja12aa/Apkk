using System.Threading.Tasks;

namespace Colibri.App.AppServices.Contracts;

public interface IShareService
{
	Task ShareFileAsync(string name, string filePath);
}
