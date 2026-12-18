using System.Collections.Generic;

namespace Colibri.Models.Requests;

public class MessageRequest
{
	public string Title { get; set; }

	public string Body { get; set; }

	public string Topic { get; set; }

	public string Token { get; set; }

	public Dictionary<string, string> DataSettings { get; set; }
}
