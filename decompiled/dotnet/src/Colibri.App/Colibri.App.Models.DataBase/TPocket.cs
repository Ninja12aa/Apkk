using System;
using SQLite;

namespace Colibri.App.Models.DataBase;

[Table("TPocket")]
public class TPocket
{
	[PrimaryKey]
	public string PocketKey { get; set; }

	public string AccountNumber { get; set; }

	public string Id { get; set; }

	public string Description { get; set; }

	public decimal Balance { get; set; }

	public string CurrencyCode { get; set; }

	public string CurrencySymbol { get; set; }

	public DateTime? LastBalanceUpdateDate { get; set; }

	public string ImagePocketSmall { get; set; }
}
