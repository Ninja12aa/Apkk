using System;
using System.Windows.Input;
using Colibri.Models.Models.Movements;
using Colibri.Models.Models.Products;

namespace Colibri.App.Models.Home;

public class Movement
{
	public string Date { get; set; }

	public DateTime DateTime { get; set; }

	public string Title { get; set; }

	public string Description { get; set; }

	public decimal Balance { get; set; }

	public bool MovementType { get; set; }

	public Status Status { get; set; }

	public bool IsItalic { get; set; }

	public string AutorizationNumber { get; set; }

	public string BalanceFmt { get; set; }

	public ICommand SelectedMovementCommand { get; set; }

	public long ProcessorTransaccionID { get; set; }

	public bool AllowsClarification { get; set; }

	public string ClarificationTypeAllowed { get; set; }

	public bool IsMovementOfTheDay { get; set; }

	public Currency Currency { get; set; }

	public string FolioClarification { get; set; }

	public int? ClarificationTypeId { get; set; }

	public string FolioExpense { get; set; }

	public string PocketCode { get; set; }

	public string PocketName { get; set; }
}
