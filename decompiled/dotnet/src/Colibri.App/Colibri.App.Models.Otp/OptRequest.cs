using Colibri.App.Models.Enums.Otp;

namespace Colibri.App.Models.Otp;

public class OptRequest
{
	public TipoOtp Tipo { get; set; }

	public int Proceso { get; set; } = 106;

	public Multilenguage Multilenguage { get; set; }

	public GenerarPara GenerarPara { get; set; }

	public string Destinatario { get; set; }

	public string Titulo { get; set; }

	public string Cuerpo { get; set; }

	public string Lada { get; set; }

	public string Codigo { get; set; }

	public bool ReturnOtp { get; set; }
}
