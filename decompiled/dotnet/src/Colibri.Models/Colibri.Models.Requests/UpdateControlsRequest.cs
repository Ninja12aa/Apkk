using System.Collections.Generic;
using Colibri.Models.Models.Controls;

namespace Colibri.Models.Requests;

public class UpdateControlsRequest
{
	public required string UserId { get; set; }

	public required string AccountNumber { get; set; }

	public List<ControlRequest> Controls { get; set; }
}
