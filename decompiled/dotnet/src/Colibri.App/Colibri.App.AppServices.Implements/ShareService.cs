using System.Threading.Tasks;
using Colibri.App.AppServices.Contracts;
using Microsoft.Maui.ApplicationModel.DataTransfer;

namespace Colibri.App.AppServices.Implements;

public class ShareService : IShareService
{
	public async Task ShareFileAsync(string name, string filePath)
	{
		await Share.Default.RequestAsync(new ShareFileRequest
		{
			Title = name,
			File = new ShareFile(filePath)
		});
	}
}
