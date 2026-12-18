using System.Collections.Generic;
using System.ComponentModel.DataAnnotations;

namespace Colibri.Models.Requests;

public class RegisterLogPushNotificationWithCurpRequest : RegisterLogPushNotificationBaseResquest
{
	[Required(ErrorMessage = "El curp, es requerido.")]
	public List<string>? Curp { get; set; }
}
