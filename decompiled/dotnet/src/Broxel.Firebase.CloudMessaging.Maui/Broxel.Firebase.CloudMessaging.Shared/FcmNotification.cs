using System.Collections.Generic;
using System.Linq;

namespace Broxel.Firebase.CloudMessaging.Shared;

public sealed class FcmNotification
{
	private readonly string? _body;

	private readonly string? _title;

	public string Body
	{
		get
		{
			string text = _body;
			if (text == null)
			{
				if (Data == null || !Data.TryGetValue("body", out string text2))
				{
					return "";
				}
				text = text2;
			}
			return text;
		}
	}

	public string Title
	{
		get
		{
			string text = _title;
			if (text == null)
			{
				if (Data == null || !Data.TryGetValue("title", out string text2))
				{
					return "";
				}
				text = text2;
			}
			return text;
		}
	}

	public bool IsSilentInForeground
	{
		get
		{
			bool result = default;
			return (Data != null && Data.ContainsKey("is_silent_in_foreground") && bool.TryParse(Data["is_silent_in_foreground"], out result)) & result;
		}
	}

	public string? ImageUrl { get; }

	public IDictionary<string, string>? Data { get; }

	public static FcmNotification Empty()
	{
		return new FcmNotification();
	}

	public FcmNotification(string? body = null, string? title = null, string? imageUrl = null, IDictionary<string, string>? data = null)
	{
		_body = body;
		_title = title;
		ImageUrl = imageUrl;
		Data = data;
	}

	public override string ToString()
	{
		return $"[FcmNotification: Body={Body}, Title={Title}, Data={((Data == null) ? "" : string.Join(", ", Data.Select((KeyValuePair<string, string> kvp) => kvp.Key + ":" + kvp.Value)))}]";
	}
}
