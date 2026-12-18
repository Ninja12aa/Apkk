using System;
using System.Threading.Tasks;
using Broxel.Core.Responses;
using Colibri.App.Models.ColibriClient;
using Colibri.App.Models.DataBase;
using Colibri.App.Models.Home;
using Colibri.Models.Enums;
using Colibri.Models.Models.Movements;
using Colibri.Models.Requests;
using Colibri.Models.Responses;

namespace Colibri.App.Services.Contracts;

public interface IClarificationService
{
	Task<SendClarificationResponse> SendClarificationAsync(SendClarificationRequest request, TypeOfClarification type);

	TClarificationType GetTipificationByClarificationType(TypeOfClarification type);

	Task<DataColibri<GetTypesOfClarificationsResponse>> GetTypeOfClarificationsAsync();

	Task<DataColibri<GetClarificationResponse>> GetClarificationAsync(GetClarificationRequest request);

	Task<(bool, Clarification, bool)> ValidateExistingClarificationAsync(string accountNumber, string authorizationNumber, decimal? amount, DateTime? date, TypeOfClarification? typeOfClarification);

	(Colibri.Models.Enums.MovementActionType?, string) ValidateExistingFolioAsync(Movement movement);

	Task GetAndSaveActionsToMovementAsync();
}
