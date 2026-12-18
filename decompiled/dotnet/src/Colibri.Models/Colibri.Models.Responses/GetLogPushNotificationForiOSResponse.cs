using System;

namespace Colibri.Models.Responses;

public class GetLogPushNotificationForiOSResponse
{
	public long LogPushNotificationId { get; set; }

	public DateTime? EntryDate { get; set; }

	public DateTime? DispatchDate { get; set; }

	public string? Title { get; set; }

	public string? Message { get; set; }

	public string? Image { get; set; }

	public string? Icon { get; set; }

	public string? Badge { get; set; }
}
