using System.Collections.Generic;
using System.ComponentModel.DataAnnotations;

namespace Colibri.Models.Requests;

public class RegisterLogPushNotificationWithAccountNumberRequest : RegisterLogPushNotificationBaseResquest
{
	[Required(ErrorMessage = "El número de cuenta, es requerido.")]
	public List<string>? AccountNumber { get; set; }
}
