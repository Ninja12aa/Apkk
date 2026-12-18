using System.Collections.Generic;
using Colibri.App.Models.Controls;

namespace Colibri.App.Models.Home;

public class MovementActionsGroup(string key, List<ActionItem> actions) : List<ActionItem>((IEnumerable<ActionItem>)actions)
{
	public string Key { get; private set; } = key;
}
