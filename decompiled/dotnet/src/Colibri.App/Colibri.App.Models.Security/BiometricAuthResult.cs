namespace Colibri.App.Models.Security;

public class BiometricAuthResult
{
	public bool IsAuthenticated { get; set; }

	public string ErrorMessage { get; set; } = string.Empty;

	public BiometricErrorType ErrorType { get; set; }

	public bool IsCancelled { get; set; }
}
