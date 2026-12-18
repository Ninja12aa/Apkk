using System.CodeDom.Compiler;
using Newtonsoft.Json;

namespace Colibri.ClientRest;

[GeneratedCode("NJsonSchema", "13.18.2.0 (NJsonSchema v10.8.0.0 (Newtonsoft.Json v13.0.0.0))")]
public class Product
{
	[JsonProperty("productCode", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string ProductCode { get; set; }

	[JsonProperty("productName", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string ProductName { get; set; }

	[JsonProperty("canChangePINID", Required = Required.DisallowNull, NullValueHandling = NullValueHandling.Ignore)]
	public int CanChangePINID { get; set; }

	[JsonProperty("canC2CInID", Required = Required.DisallowNull, NullValueHandling = NullValueHandling.Ignore)]
	public int CanC2CInID { get; set; }

	[JsonProperty("canC2COutID", Required = Required.DisallowNull, NullValueHandling = NullValueHandling.Ignore)]
	public int CanC2COutID { get; set; }

	[JsonProperty("canSpeiInID", Required = Required.DisallowNull, NullValueHandling = NullValueHandling.Ignore)]
	public int CanSpeiInID { get; set; }

	[JsonProperty("canSpeiOutID", Required = Required.DisallowNull, NullValueHandling = NullValueHandling.Ignore)]
	public int CanSpeiOutID { get; set; }
}
