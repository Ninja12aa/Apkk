using Colibri.Models.Enums;

namespace Colibri.Models.Requests;

public class PublisherRequest
{
	public string SubscriptionId { get; set; }

	public OperationType Operation { get; set; }

	public string Json { get; set; }

	public string ApiKey { get; set; }
}
public class PublisherRequest<T>
{
	public string SubscriptionId { get; set; }

	public T Data { get; set; }

	public string ApiKey { get; set; }
}
