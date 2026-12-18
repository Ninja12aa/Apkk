using System;

namespace Colibri.Models.Requests;

public class SelectPushNotificationRequest
{
	public int? PushNotificationId { get; set; }

	public DateTime? EntryDateInit { get; set; }

	public DateTime? EntryDateEnd { get; set; }
}
