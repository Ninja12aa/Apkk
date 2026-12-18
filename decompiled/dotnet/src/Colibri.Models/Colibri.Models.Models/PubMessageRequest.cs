using Colibri.Models.Enums;

namespace Colibri.Models.Models;

public class PubMessageRequest
{
	public string SubscriptionId { get; set; }

	public OperationType Operation { get; set; }

	public string Json { get; set; }
}
