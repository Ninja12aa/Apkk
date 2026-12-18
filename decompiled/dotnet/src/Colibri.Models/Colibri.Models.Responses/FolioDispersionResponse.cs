using System.ComponentModel.DataAnnotations;

namespace Colibri.Models.Responses;

public class FolioDispersionResponse
{
	[Required(ErrorMessage = "Success, es requerido.")]
	public bool Success { get; set; }

	[Required(ErrorMessage = "Message, es requerido.")]
	public string Message { get; set; }
}
