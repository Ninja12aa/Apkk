using System.Collections.Generic;

namespace Colibri.App.Models.Home;

public class CurrentMovements
{
	public List<Movement> CurrentMovementsList { get; set; }

	public string Error { get; set; }
}
