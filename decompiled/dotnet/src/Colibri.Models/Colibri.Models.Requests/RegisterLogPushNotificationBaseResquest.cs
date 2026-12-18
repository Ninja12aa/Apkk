using System.ComponentModel.DataAnnotations;

namespace Colibri.Models.Requests;

public class RegisterLogPushNotificationBaseResquest
{
	[Required(ErrorMessage = "Title, es requerido.")]
	public required string Title { get; set; }

	[Required(ErrorMessage = "Message, es requerido.")]
	public required string Message { get; set; }

	public string? Image { get; set; } = string.Empty;

	public string? Icon { get; set; } = string.Empty;

	public string? Badge { get; set; } = string.Empty;
}
