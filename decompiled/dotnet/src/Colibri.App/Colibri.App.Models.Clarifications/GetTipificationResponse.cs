using System.Collections.Generic;

namespace Colibri.App.Models.Clarifications;

public class GetTipificationResponse
{
	public bool Success { get; set; }

	public List<Tipification> Tipifications { get; set; }
}
