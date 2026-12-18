using System.Net.Http;

namespace Colibri.ClientRest;

internal class Example
{
	public Example()
	{
		new ColibriClient("", new HttpClient
		{
			DefaultRequestHeaders = { { "Accept", "application/json" } }
		});
	}
}
