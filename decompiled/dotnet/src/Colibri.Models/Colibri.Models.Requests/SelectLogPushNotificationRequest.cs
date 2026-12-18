using System;

namespace Colibri.Models.Requests;

public class SelectLogPushNotificationRequest
{
	public long? LogPushNotificationId { get; set; }

	public int? PushNotificationId { get; set; }

	public string? UserId { get; set; }

	public string? AccountNumber { get; set; }

	public string? Curp { get; set; }

	public string? Email { get; set; }

	public string? PhoneNumber { get; set; }

	public DateTime? EntryDateInit { get; set; }

	public DateTime? EntryDateEnd { get; set; }

	public DateTime? DispatchDateInit { get; set; }

	public DateTime? DispatchDateEnd { get; set; }
}
