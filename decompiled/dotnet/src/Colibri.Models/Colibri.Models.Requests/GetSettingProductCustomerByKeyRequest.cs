namespace Colibri.Models.Requests;

public class GetSettingProductCustomerByKeyRequest
{
	public string? SettingKey { get; set; }

	public string? ProductCode { get; set; }

	public string? CustomerKey { get; set; }

	public string? AffinityCode { get; set; }
}
