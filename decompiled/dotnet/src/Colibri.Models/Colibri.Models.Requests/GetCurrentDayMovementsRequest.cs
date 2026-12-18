namespace Colibri.Models.Requests;

public class GetCurrentDayMovementsRequest
{
	public string AccountNumber { get; set; }

	public int PreviousDays { get; set; }
}
