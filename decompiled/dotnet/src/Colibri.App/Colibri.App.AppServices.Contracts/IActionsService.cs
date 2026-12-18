using System.Threading.Tasks;
using Colibri.App.Models.Home;

namespace Colibri.App.AppServices.Contracts;

public interface IActionsService
{
	Task GoToMovementsAsync(Account account);

	Task GoToChangeNIPAsync(Account account);

	Task GoToTransferC2CAsync(Account account);

	Task GoToRegisterCardAsync();

	Task GoToPersonalDataAsync();

	Task GoToTyCAsync();

	Task GoToHelpAsync();

	Task GoToChatAsync();

	Task GoReplacementDueToTheftOrLossAsync(Account account);

	Task GoRequestFundsAsync(Account account);

	Task GoToControlsAsync(Account account);

	Task GoToAffiliatedBusinessesAsync(Account account);

	Task GoToFaqsAsync(Account account);

	Task GoToShowPinOfflineAsync(Account account);

	Task GoToSecurityPageAsync();

	Task GoToAccountStatementAsync(Account account);
}
