namespace Colibri.App.Models.Auth0;

public class ResponseBaseSsoApi<T>
{
	public bool Success { get; set; }

	public string Message { get; set; }

	public T Data { get; set; }
}
