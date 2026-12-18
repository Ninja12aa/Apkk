using System;

namespace Colibri.Models.Responses;

public class AccountStatementCutoff
{
	public DateTime? LastSettlementDate { get; set; }

	public string? SettlementGroup { get; set; }

	public int Id { get; set; }

	public string? PeriodFormat { get; set; }
}
