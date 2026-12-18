using System;
using System.CodeDom.Compiler;
using Newtonsoft.Json;

namespace Colibri.ClientRest;

[GeneratedCode("NJsonSchema", "13.18.2.0 (NJsonSchema v10.8.0.0 (Newtonsoft.Json v13.0.0.0))")]
public class SearchResponse
{
	[JsonProperty("userID", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string UserID { get; set; }

	[JsonProperty("broxelProductCode", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string BroxelProductCode { get; set; }

	[JsonProperty("accountNumber", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string AccountNumber { get; set; }

	[JsonProperty("maskedCard", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string MaskedCard { get; set; }

	[JsonProperty("cardStatusDescription", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string CardStatusDescription { get; set; }

	[JsonProperty("processor", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string Processor { get; set; }

	[JsonProperty("affinityCode", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string AffinityCode { get; set; }

	[JsonProperty("fullName", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string FullName { get; set; }

	[JsonProperty("processorId", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public int? ProcessorId { get; set; }

	[JsonProperty("customerSourceKey", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string CustomerSourceKey { get; set; }

	[JsonProperty("wildCard", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string WildCard { get; set; }

	[JsonProperty("cardGroupDescription", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string CardGroupDescription { get; set; }

	[JsonProperty("payingDate", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public DateTimeOffset? PayingDate { get; set; }

	[JsonProperty("lastPayingDate", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public DateTimeOffset? LastPayingDate { get; set; }

	[JsonProperty("nominationName", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string NominationName { get; set; }

	[JsonProperty("idMaquila", Required = Required.DisallowNull, NullValueHandling = NullValueHandling.Ignore)]
	public int IdMaquila { get; set; }

	[JsonProperty("titularName", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string TitularName { get; set; }
}
