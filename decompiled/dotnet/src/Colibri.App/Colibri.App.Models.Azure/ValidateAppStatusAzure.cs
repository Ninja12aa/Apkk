using System;
using System.Collections.Generic;
using Colibri.App.Models.Enums;

namespace Colibri.App.Models.Azure;

public class ValidateAppStatusAzure
{
	public string Message { get; set; }

	public StatusAppCodes StatusApp { get; set; }

	public ValidateAppStatusAzure(int code)
	{
		MessageApp(code);
	}

	public string MessageApp(int code)
	{
		if (Enum.TryParse<StatusAppCodes>(code.ToString(), ignoreCase: true, out var result))
		{
			StatusApp = result;
			string value = "Estamos trabajando en mejoras de nuestro servicio, inténtalo más tarde. Disculpa las molestias.";
			string value2 = "Tiene una versión antigua de la aplicación.";
			string value3 = "Intermitencia en algún servicio o funcionalidad.";
			string value4 = "Acceso Denegado";
			string value5 = "Todo se encuentra funcionando de manera correcta.";
			Dictionary<StatusAppCodes, string> dictionary = new Dictionary<StatusAppCodes, string>
			{
				{
					StatusAppCodes.InMaintenance,
					value
				},
				{
					StatusAppCodes.NoAccess,
					value4
				},
				{
					StatusAppCodes.InMaintenance | StatusAppCodes.NoAccess,
					value
				},
				{
					StatusAppCodes.DeprecatedVersion,
					value2
				},
				{
					StatusAppCodes.InMaintenance | StatusAppCodes.DeprecatedVersion,
					value
				},
				{
					StatusAppCodes.NoAccess | StatusAppCodes.DeprecatedVersion,
					value2
				},
				{
					StatusAppCodes.InMaintenance | StatusAppCodes.NoAccess | StatusAppCodes.DeprecatedVersion,
					value2
				},
				{
					StatusAppCodes.Intermitent,
					value3
				},
				{
					StatusAppCodes.InMaintenance | StatusAppCodes.Intermitent,
					value
				},
				{
					StatusAppCodes.NoAccess | StatusAppCodes.Intermitent,
					value
				},
				{
					StatusAppCodes.InMaintenance | StatusAppCodes.NoAccess | StatusAppCodes.Intermitent,
					value
				},
				{
					StatusAppCodes.DeprecatedVersion | StatusAppCodes.Intermitent,
					value
				},
				{
					StatusAppCodes.OK,
					value5
				}
			};
			if (dictionary.TryGetValue(result, out var value6))
			{
				Message = value6;
			}
		}
		return Message;
	}
}
