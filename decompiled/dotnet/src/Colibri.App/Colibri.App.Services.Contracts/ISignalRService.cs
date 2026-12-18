using System.Threading.Tasks;

namespace Colibri.App.Services.Contracts;

public interface ISignalRService
{
	bool IsOnline { get; }

	Task InitConnectionAsync();

	Task StartConnectionAsync();

	Task SendMessageAsync(string message);

	void OnMessageReceived(string messag);

	Task StopConnectionAsync();
}
