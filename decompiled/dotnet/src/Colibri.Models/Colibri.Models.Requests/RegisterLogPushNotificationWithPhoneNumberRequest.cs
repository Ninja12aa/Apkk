using System.Collections.Generic;
using System.ComponentModel.DataAnnotations;

namespace Colibri.Models.Requests;

public class RegisterLogPushNotificationWithPhoneNumberRequest : RegisterLogPushNotificationBaseResquest
{
	[Required(ErrorMessage = "El telefono, es requerido.")]
	public List<string>? PhoneNumber { get; set; }
}
