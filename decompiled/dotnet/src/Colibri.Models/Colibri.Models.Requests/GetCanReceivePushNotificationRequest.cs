using System.Collections.Generic;
using System.ComponentModel.DataAnnotations;
using Colibri.Models.Enums;

namespace Colibri.Models.Requests;

public class GetCanReceivePushNotificationRequest
{
	[Required(ErrorMessage = "El tipo de filtrado, es requerido.")]
	public required NotificationFilterType FilterType { get; set; }

	[Required(ErrorMessage = "La información, es requerida.")]
	public required List<string?> Data { get; set; }
}
