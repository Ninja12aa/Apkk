using System.Collections.Generic;

namespace Colibri.App.Models.Security;

public class GetTokenRequest
{
	public Dictionary<string, string> Parameters { get; set; }

	public GetTokenRequest()
	{
		Parameters = new Dictionary<string, string>();
	}
}
