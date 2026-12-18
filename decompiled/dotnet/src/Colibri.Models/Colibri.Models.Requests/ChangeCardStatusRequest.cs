using Colibri.Models.Enums;

namespace Colibri.Models.Requests;

public class ChangeCardStatusRequest
{
	public string CardToken { get; set; }

	public EnumCardStatus Status { get; set; }
}
