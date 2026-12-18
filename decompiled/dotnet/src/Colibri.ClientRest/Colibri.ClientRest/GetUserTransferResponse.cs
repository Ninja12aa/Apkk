using System;
using System.CodeDom.Compiler;
using Newtonsoft.Json;

namespace Colibri.ClientRest;

[GeneratedCode("NJsonSchema", "13.18.2.0 (NJsonSchema v10.8.0.0 (Newtonsoft.Json v13.0.0.0))")]
public class GetUserTransferResponse
{
	[JsonProperty("userTransferID", Required = Required.DisallowNull, NullValueHandling = NullValueHandling.Ignore)]
	public long UserTransferID { get; set; }

	[JsonProperty("destinationAccountNumber", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string DestinationAccountNumber { get; set; }

	[JsonProperty("alias", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string Alias { get; set; }

	[JsonProperty("entryDate", Required = Required.DisallowNull, NullValueHandling = NullValueHandling.Ignore)]
	public DateTimeOffset EntryDate { get; set; }

	[JsonProperty("statusUser", Required = Required.DisallowNull, NullValueHandling = NullValueHandling.Ignore)]
	public bool StatusUser { get; set; }

	[JsonProperty("userID", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string UserID { get; set; }
}
