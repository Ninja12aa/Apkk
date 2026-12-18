using System.Collections.Generic;

namespace Broxel.Firebase.Models.DTOs;

public class NotificationPayload
{
	public string Title { get; set; }

	public string Body { get; set; }

	public Dictionary<string, string> Data { get; set; }

	public NotificationPayload()
	{
		Title = string.Empty;
		Body = string.Empty;
		Data = new Dictionary<string, string>();
	}

	public NotificationPayload(string? title, string? body, Dictionary<string, string>? data = null)
	{
		Title = title ?? string.Empty;
		Body = body ?? string.Empty;
		Data = data ?? new Dictionary<string, string>();
	}
}
