using System.ComponentModel.DataAnnotations;
using System.Numerics;

namespace Colibri.Models.Requests;

public class RegisterCardRequest
{
	[RegularExpression("^[0-9]{16}$", ErrorMessage = "Formato incorrecto")]
	public required string TokenCard { get; set; }

	public required string UserID { get; set; }

	[RegularExpression("^(0[1-9]|1[0-2])/(\\d{2})$", ErrorMessage = "Formato incorrecto - MM/AA")]
	public required string DueDate { get; set; }

	public BigInteger? OwnerCardID { get; set; }
}
