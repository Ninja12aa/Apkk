namespace Colibri.App.Models;

public class HeaderValue
{
	public string Name { get; set; }

	public string Value { get; set; }

	public static HeaderValue BearerAuthorization(string token)
	{
		return new HeaderValue
		{
			Name = "Authorization",
			Value = "Bearer " + token
		};
	}

	public static HeaderValue ApiKey(string key)
	{
		return new HeaderValue
		{
			Name = "ApiKey",
			Value = (key ?? "")
		};
	}
}
