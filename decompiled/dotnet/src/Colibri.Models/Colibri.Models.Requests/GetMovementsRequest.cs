using System;

namespace Colibri.Models.Requests;

public class GetMovementsRequest
{
	public string AccountNumber { get; set; }

	public DateTime? StartDate { get; set; }

	public DateTime? EndDate { get; set; }

	public int Page { get; set; }

	public int PageSize { get; set; }
}
