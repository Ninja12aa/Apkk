using Colibri.Models.Models.Products;

namespace Colibri.Models.Models.Accounts;

public class Pocket
{
	public string Id { get; set; }

	public string Description { get; set; }

	public decimal Balance { get; set; }

	public CurrencyData Currency { get; set; }

	public string Image { get; set; }
}
