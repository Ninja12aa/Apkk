using System;

namespace Colibri.Models.Models.Movements;

public class Clarification
{
	public string? AccountNumber { get; set; }

	public string? Authorization { get; set; }

	public decimal? Amount { get; set; }

	public DateTime? MovementDate { get; set; }

	public string? Comerce { get; set; }

	public string? Comments { get; set; }

	public string? Folio { get; set; }

	public int? ClarificationTypeId { get; set; }

	public int? OpsTypeId { get; set; }
}
