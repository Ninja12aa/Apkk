using System;

namespace Colibri.Models.Responses;

public class GetPushNotificationResponse
{
	public int? PushNotificationId { get; set; }

	public string? Title { get; set; }

	public string? Message { get; set; }

	public string? Image { get; set; }

	public string? Icon { get; set; }

	public string? Badge { get; set; }

	public DateTime? EntryDate { get; set; }
}
