using Colibri.Models.Enums;

namespace Colibri.Models.Requests;

public class PublisherRequestOperation<T>
{
	public string SubscriptionId { get; set; }

	public OperationType Operation { get; set; }

	public T Data { get; set; }

	public string ApiKey { get; set; }
}
