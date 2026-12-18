using System;
using System.CodeDom.Compiler;
using Newtonsoft.Json;

namespace Colibri.ClientRest;

[GeneratedCode("NJsonSchema", "13.18.2.0 (NJsonSchema v10.8.0.0 (Newtonsoft.Json v13.0.0.0))")]
public class GetMovementsRequest
{
	[JsonProperty("accountNumber", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string AccountNumber { get; set; }

	[JsonProperty("startDate", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public DateTimeOffset? StartDate { get; set; }

	[JsonProperty("endDate", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public DateTimeOffset? EndDate { get; set; }

	[JsonProperty("page", Required = Required.DisallowNull, NullValueHandling = NullValueHandling.Ignore)]
	public int Page { get; set; }

	[JsonProperty("pageSize", Required = Required.DisallowNull, NullValueHandling = NullValueHandling.Ignore)]
	public int PageSize { get; set; }
}
