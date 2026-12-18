using System.Collections.Generic;
using Colibri.Models.Models.Controls;

namespace Colibri.Models.Responses;

public class GetControlsResponse
{
	public List<ControlResponse> Controls { get; set; }
}
