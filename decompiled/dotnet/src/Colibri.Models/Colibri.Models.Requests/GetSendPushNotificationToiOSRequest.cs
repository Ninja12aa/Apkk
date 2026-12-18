using System.ComponentModel.DataAnnotations;

namespace Colibri.Models.Requests;

public class GetSendPushNotificationToiOSRequest
{
	[Required(ErrorMessage = "El id del usuario, es requerido.")]
	public string? UserId { get; set; }
}
