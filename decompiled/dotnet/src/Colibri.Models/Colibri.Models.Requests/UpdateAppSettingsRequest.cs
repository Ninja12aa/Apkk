using System.Collections.Generic;

namespace Colibri.Models.Requests;

public class UpdateAppSettingsRequest
{
	public int AppId { get; set; }

	public Dictionary<string, string> SettingsApp { get; set; }
}
