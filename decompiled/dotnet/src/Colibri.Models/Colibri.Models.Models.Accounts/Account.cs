using System.Collections.Generic;
using Colibri.Models.Models.Cards;

namespace Colibri.Models.Models.Accounts;

public class Account
{
	public string AccountNumber { get; set; }

	public List<Card> Cards { get; set; }
}
