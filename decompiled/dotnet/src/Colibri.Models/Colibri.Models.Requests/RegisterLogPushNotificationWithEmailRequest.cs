using System.Collections.Generic;
using System.ComponentModel.DataAnnotations;

namespace Colibri.Models.Requests;

public class RegisterLogPushNotificationWithEmailRequest : RegisterLogPushNotificationBaseResquest
{
	[Required(ErrorMessage = "El correo, es requerido.")]
	public List<string>? Email { get; set; }
}
