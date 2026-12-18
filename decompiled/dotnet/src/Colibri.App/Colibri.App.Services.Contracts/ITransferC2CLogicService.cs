using System.Threading.Tasks;
using Colibri.App.Models.Transfer.Pockets;
using Colibri.ClientRest;

namespace Colibri.App.Services.Contracts;

public interface ITransferC2CLogicService
{
	Task<GetUserTransferResponseListColibriResponse> GetDestinationAccountsByUserAsync();

	Task<TransferResponseColibriResponse> TransferC2CAsync(string originAccount, string destinationAccount, decimal amount, string concept);

	Task<BooleanColibriResponse> SaveDestinationAccountAsync(string destinationAccount, string nickName);

	Task<PocketTransferResponse> TransferPocketAsync(string mainAccount, string fromIdentifier, string toIdentifier, decimal amount, string concept);
}
