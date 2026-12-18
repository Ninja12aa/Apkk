using System.Collections.Generic;
using Colibri.App.Data;
using Colibri.App.Models.Records;
using Colibri.Models.Enums;

namespace Colibri.App.Helpers;

public static class CardImageUrlBuilder
{
	private const string DefaultFormat = "png";

	private const string DefaultImage = "default.png";

	private const string SmallSuffix = "_SM";

	private static readonly LocalDbService _localDB = ServiceLocator.GetService<LocalDbService>();

	public static string GenerateUrl(ImageUrlParameters parameters)
	{
		string settingApp = _localDB.GetSettingApp(GetAppSettings.UrlRepository.ToString());
		if (string.IsNullOrEmpty(settingApp))
		{
			return null;
		}
		ImageUrlParameters parameters2 = NormalizeParameters(parameters);
		string text = BuildQueryString(parameters2);
		return settingApp + "?" + text;
	}

	public static string GenerateUrl(string claveCliente = null, string producto = null, string codigoAfinidad = null, string formato = "png", bool isSmall = false)
	{
		ImageUrlParameters parameters = new ImageUrlParameters(claveCliente, producto, codigoAfinidad, formato, isSmall);
		return GenerateUrl(parameters);
	}

	private static ImageUrlParameters NormalizeParameters(ImageUrlParameters parameters)
	{
		string formato = (string.IsNullOrEmpty(parameters.Formato) ? "png" : parameters.Formato);
		string text = parameters.Producto;
		if (parameters.IsSmall && !string.IsNullOrEmpty(text))
		{
			text += "_SM";
		}
		return parameters with
		{
			Formato = formato,
			Producto = text
		};
	}

	private static string BuildQueryString(ImageUrlParameters parameters)
	{
		List<string> list = new List<string>(4);
		AddParameterIfNotEmpty(list, "cc", parameters.ClaveCliente);
		AddParameterIfNotEmpty(list, "p", parameters.Producto);
		AddParameterIfNotEmpty(list, "ga", parameters.CodigoAfinidad);
		AddParameterIfNotEmpty(list, "f", parameters.Formato);
		return string.Join("&", list);
	}

	private static void AddParameterIfNotEmpty(List<string> queryParams, string key, string value)
	{
		if (!string.IsNullOrEmpty(value))
		{
			queryParams.Add(key + "=" + value);
		}
	}
}
