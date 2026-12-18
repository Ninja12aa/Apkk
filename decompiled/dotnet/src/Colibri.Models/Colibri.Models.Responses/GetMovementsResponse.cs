using System.Collections.Generic;

namespace Colibri.Models.Responses;

public class GetMovementsResponse
{
	public string AccountNumber { get; set; }

	public List<Operations> ListOperations { get; set; }
}
