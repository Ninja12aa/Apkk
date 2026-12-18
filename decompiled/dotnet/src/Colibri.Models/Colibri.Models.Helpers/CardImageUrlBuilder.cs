using System.Collections.Generic;
using Colibri.Models.Records;

namespace Colibri.Models.Helpers;

public static class CardImageUrlBuilder
{
	private const string DefaultFormat = "png";

	private const string DefaultImage = "default.png";

	private const string SmallSuffix = "_SM";

	public static string GenerateUrl(ImageUrlParameters parameters, string baseUrl)
	{
		if (string.IsNullOrWhiteSpace(baseUrl))
		{
			return null;
		}
		string text = BuildQueryString(NormalizeParameters(parameters));
		return baseUrl + "?" + text;
	}

	public static string GenerateUrl(string baseUrl, string claveCliente = null, string producto = null, string codigoAfinidad = null, string formato = "png", bool isSmall = false)
	{
		return GenerateUrl(new ImageUrlParameters(claveCliente, producto, codigoAfinidad, formato, isSmall), baseUrl);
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
