using System.Globalization;
using Colibri.App.Models.DataBase;
using Colibri.App.Models.Home;
using Colibri.Models.Models.Accounts;

namespace Colibri.App.Models.Mappers;

public static class PocketMapper
{
	public static TPocket ToTPocket(this Colibri.Models.Models.Accounts.Pocket pocket, string accountNumber)
	{
		return new TPocket
		{
			PocketKey = accountNumber + "_" + pocket.Id,
			Id = pocket.Id,
			Description = pocket.Description,
			Balance = pocket.Balance,
			CurrencyCode = pocket.Currency.Code,
			CurrencySymbol = pocket.Currency.Symbol,
			AccountNumber = accountNumber,
			ImagePocketSmall = pocket.Image
		};
	}

	public static Colibri.App.Models.Home.Pocket ToPocketUi(this TPocket tPocket)
	{
		string dateFormatted = null;
		if (tPocket.LastBalanceUpdateDate.HasValue)
		{
			CultureInfo cultureInfo = new CultureInfo("es-MX");
			dateFormatted = tPocket.LastBalanceUpdateDate.Value.ToString("d MMM yy, HH:mm 'h'", cultureInfo);
		}
		return new Colibri.App.Models.Home.Pocket
		{
			Id = tPocket.Id,
			Description = tPocket.Description,
			Balance = tPocket.Balance,
			CurrencyCode = tPocket.CurrencyCode,
			CurrencySymbol = tPocket.CurrencySymbol,
			DateFormatted = dateFormatted,
			ImagePocketSmall = tPocket.ImagePocketSmall
		};
	}
}
