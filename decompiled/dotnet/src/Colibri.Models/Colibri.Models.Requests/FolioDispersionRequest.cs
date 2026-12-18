using System.ComponentModel.DataAnnotations;

namespace Colibri.Models.Requests;

public class FolioDispersionRequest
{
	[Required(ErrorMessage = "UserID, es requerido.")]
	public string UserID { get; set; }

	[Required(ErrorMessage = "Amount, es requerido.")]
	public decimal Amount { get; set; }

	[Required(ErrorMessage = "AccountNumber, es requerido.")]
	public string AccountNumber { get; set; }

	[Required(ErrorMessage = "Notes, es requerido.")]
	public string Notes { get; set; }

	public string Concept { get; set; }
}
