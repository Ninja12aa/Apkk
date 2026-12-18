using System;
using System.ComponentModel.DataAnnotations;
using Colibri.Models.Enums;

namespace Colibri.Models.Requests;

public class UpdateLogPushNotificationRequest
{
	[Required(ErrorMessage = "LogPushNotificationId, es requerido.")]
	public long LogPushNotificationId { get; set; }

	public long? TokenDeviceId { get; set; }

	public int? PushNotificationId { get; set; }

	public StatusPushNotification? StatusPushNotificationId { get; set; }

	public byte? Retry { get; set; }

	public DateTime? DispatchDate { get; set; }
}
