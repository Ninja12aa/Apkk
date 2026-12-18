using System;

namespace Colibri.Models.Requests;

public class GetClarificationRequest
{
	public string? AccountNumber { get; set; }

	public string? Authorization { get; set; }

	public decimal? Amount { get; set; }

	public DateTime? MovementDate { get; set; }
}
