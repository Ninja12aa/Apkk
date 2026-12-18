using System.Collections.Generic;
using Colibri.Models.Models.Movements;

namespace Colibri.Models.Responses;

public class GetClarificationResponse
{
	public List<Clarification>? Clarifications { get; set; }
}
