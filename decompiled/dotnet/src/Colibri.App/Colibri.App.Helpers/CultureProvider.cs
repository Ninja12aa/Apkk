using System.Globalization;

namespace Colibri.App.Helpers;

public static class CultureProvider
{
	public const string CultureInfoNameKey = "es-MX";

	public static NumberFormatInfo GetCultureInfoMX(string currencySymbol = "$")
	{
		NumberFormatInfo numberFormatInfo = (NumberFormatInfo)CultureInfo.GetCultureInfo("es-MX").NumberFormat.Clone();
		numberFormatInfo.CurrencySymbol = currencySymbol;
		numberFormatInfo.CurrencyGroupSeparator = ",";
		numberFormatInfo.CurrencyDecimalSeparator = ".";
		numberFormatInfo.CurrencyDecimalDigits = 2;
		return numberFormatInfo;
	}

	public static void SetCultureInfoApp()
	{
		CultureInfo.DefaultThreadCurrentCulture = new CultureInfo("es-MX");
		CultureInfo.DefaultThreadCurrentUICulture = new CultureInfo("es-MX");
	}

	public static CultureInfo GetDefaultCultureInfoApp()
	{
		return new CultureInfo("es-MX");
	}
}
