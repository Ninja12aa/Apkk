using System.Collections.ObjectModel;
using Colibri.App.Models.Home;

namespace Colibri.App.Models.DataBase;

public class TMovements
{
	public ObservableCollection<MovementsGroup> CurrentMovementsCollection { get; set; }

	public ObservableCollection<MovementsGroup> MoreMovementsCollection { get; set; }

	public ObservableCollection<MovementsGroup> AllMovements { get; set; }
}
