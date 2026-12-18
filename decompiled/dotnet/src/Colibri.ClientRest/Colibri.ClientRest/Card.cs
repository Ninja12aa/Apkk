using System;
using System.CodeDom.Compiler;
using Newtonsoft.Json;

namespace Colibri.ClientRest;

[GeneratedCode("NJsonSchema", "13.18.2.0 (NJsonSchema v10.8.0.0 (Newtonsoft.Json v13.0.0.0))")]
public class Card
{
	[JsonProperty("token", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string Token { get; set; }

	[JsonProperty("expirationDate", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string ExpirationDate { get; set; }

	[JsonProperty("alias", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string Alias { get; set; }

	[JsonProperty("masked", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string Masked { get; set; }

	[JsonProperty("maskedShort", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string MaskedShort { get; set; }

	[JsonProperty("processor", Required = Required.DisallowNull, NullValueHandling = NullValueHandling.Ignore)]
	public Processor Processor { get; set; }

	[JsonProperty("cardStatus", Required = Required.DisallowNull, NullValueHandling = NullValueHandling.Ignore)]
	public CardStatus CardStatus { get; set; }

	[JsonProperty("product", Required = Required.DisallowNull, NullValueHandling = NullValueHandling.Ignore)]
	public Product Product { get; set; }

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

	[JsonProperty("titularName", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string TitularName { get; set; }

	[JsonProperty("canChangeEmail", Required = Required.DisallowNull, NullValueHandling = NullValueHandling.Ignore)]
	public int CanChangeEmail { get; set; }

	[JsonProperty("canChangePhoneNumber", Required = Required.DisallowNull, NullValueHandling = NullValueHandling.Ignore)]
	public int CanChangePhoneNumber { get; set; }

	[JsonProperty("cardDetailVisibility", Required = Required.DisallowNull, NullValueHandling = NullValueHandling.Ignore)]
	public int CardDetailVisibility { get; set; }
}
