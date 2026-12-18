using Newtonsoft.Json;

namespace Colibri.App.Models.Card;

public class RegisterCardResponse
{
	[JsonProperty("message")]
	public string Message { get; set; }

	[JsonProperty("dataCard")]
	public ComponentDataCard DataCard { get; set; }
}
