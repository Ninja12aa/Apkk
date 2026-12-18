using System.Collections.Generic;

namespace Colibri.Models.Responses;

public class GetAppSettingsResponse
{
	public Dictionary<string, string> ValuesDictionary { get; set; }

	public string Message { get; set; }

	public bool Error { get; set; }
}
