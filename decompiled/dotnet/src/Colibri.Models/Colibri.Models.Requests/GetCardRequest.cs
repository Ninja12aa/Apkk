using System.ComponentModel.DataAnnotations;

namespace Colibri.Models.Requests;

public class GetCardRequest
{
	[Required]
	[RegularExpression("^[0-9]{16}$", ErrorMessage = "Formato incorrecto")]
	public required string TokenCard { get; set; }
}
