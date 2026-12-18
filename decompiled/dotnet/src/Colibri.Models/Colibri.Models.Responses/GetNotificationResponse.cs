using System;
using Colibri.Models.Enums;

namespace Colibri.Models.Responses;

public class GetNotificationResponse
{
	public int? PushNotificationId { get; set; }

	public StatusPushNotification? StatusPushNotificationId { get; set; }

	public string? Title { get; set; }

	public string? Message { get; set; }

	public string? Image { get; set; }

	public string? Icon { get; set; }

	public string? Badge { get; set; }

	public DateTime? RegistrationDate { get; set; }
}
