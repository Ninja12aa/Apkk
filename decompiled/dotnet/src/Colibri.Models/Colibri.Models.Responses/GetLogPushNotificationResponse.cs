using System;

namespace Colibri.Models.Responses;

public class GetLogPushNotificationResponse
{
	public long? LogPushNotificationId { get; set; }

	public long? TokenDeviceId { get; set; }

	public int? PushNotificationId { get; set; }

	public string? FullName { get; set; }

	public string? PlatformName { get; set; }

	public string? Title { get; set; }

	public string? Message { get; set; }

	public string? Status { get; set; }

	public byte? Retry { get; set; }

	public DateTime? EntryDate { get; set; }

	public DateTime? DispatchDate { get; set; }
}
