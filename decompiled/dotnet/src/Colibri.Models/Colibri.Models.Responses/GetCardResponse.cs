using Colibri.Models.Models.Cards;

namespace Colibri.Models.Responses;

public class GetCardResponse
{
	public string AccountNumber { get; set; }

	public string ProductCode { get; set; }

	public Card Card { get; set; }
}
