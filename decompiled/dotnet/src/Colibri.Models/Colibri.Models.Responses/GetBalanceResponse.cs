using System;
using System.Collections.Generic;
using Colibri.Models.Models.Accounts;
using Colibri.Models.Models.Products;

namespace Colibri.Models.Responses;

public class GetBalanceResponse
{
	public decimal Balance { get; set; }

	public string AccountNumber { get; set; }

	public DateTime DateUpdated { get; set; }

	public CurrencyData Currency { get; set; }

	public List<Pocket> Pockets { get; set; } = new List<Pocket>();
}
