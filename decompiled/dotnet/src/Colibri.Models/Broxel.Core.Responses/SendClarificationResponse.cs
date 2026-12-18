using Colibri.Models.Models.Clarification;

namespace Broxel.Core.Responses;

public class SendClarificationResponse
{
	public bool Success { get; set; }

	public string Data { get; set; }

	public SendClarificationError Error { get; set; }
}
