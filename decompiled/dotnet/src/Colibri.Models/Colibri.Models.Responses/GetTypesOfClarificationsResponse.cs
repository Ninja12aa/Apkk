using System.Collections.Generic;
using Colibri.Models.Models.Movements;

namespace Colibri.Models.Responses;

public class GetTypesOfClarificationsResponse
{
	public List<ClarificationType>? TypesOfClarifications { get; set; }
}
