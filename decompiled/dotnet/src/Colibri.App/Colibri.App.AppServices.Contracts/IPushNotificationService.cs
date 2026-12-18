using System.Threading;
using System.Threading.Tasks;

namespace Colibri.App.AppServices.Contracts;

public interface IPushNotificationService
{
	Task InitializeAsync();

	Task UpdateFirebaseTokenAsync(string token, CancellationToken cancellationToken = default(CancellationToken));

	Task TryRegisterFirebaseDeviceAsync(CancellationToken cancellationToken = default(CancellationToken));
}
