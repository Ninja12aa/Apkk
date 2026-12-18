using System.ComponentModel.DataAnnotations;

namespace Colibri.Models.Requests;

public class UpdatePushNotificationRequest
{
	[Required(ErrorMessage = "PushNotificationId, es requerido.")]
	public int PushNotificationId { get; set; }

	public string? Title { get; set; }

	public string? Message { get; set; }

	public string? Image { get; set; }

	public string? Icon { get; set; }

	public string? Badge { get; set; }
}
