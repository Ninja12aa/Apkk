using System;
using System.CodeDom.Compiler;
using Newtonsoft.Json;

namespace Colibri.ClientRest;

[GeneratedCode("NJsonSchema", "13.18.2.0 (NJsonSchema v10.8.0.0 (Newtonsoft.Json v13.0.0.0))")]
public class UspSelAccountInfoByAccountNumber
{
	[JsonProperty("accountNumber", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string AccountNumber { get; set; }

	[JsonProperty("processorID", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string ProcessorID { get; set; }

	[JsonProperty("processor", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string Processor { get; set; }

	[JsonProperty("token", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string Token { get; set; }

	[JsonProperty("dueDate", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string DueDate { get; set; }

	[JsonProperty("alias", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string Alias { get; set; }

	[JsonProperty("productCode", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string ProductCode { get; set; }

	[JsonProperty("masked", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string Masked { get; set; }

	[JsonProperty("cardStatus", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string CardStatus { get; set; }

	[JsonProperty("cardGroupDescription", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string CardGroupDescription { get; set; }

	[JsonProperty("payingDate", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public DateTimeOffset? PayingDate { get; set; }

	[JsonProperty("lastPayingDate", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public DateTimeOffset? LastPayingDate { get; set; }

	[JsonProperty("nominationName", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string NominationName { get; set; }

	[JsonProperty("id", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string Id { get; set; }

	[JsonProperty("email", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string Email { get; set; }

	[JsonProperty("phoneNumber", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string PhoneNumber { get; set; }

	[JsonProperty("genderDescription", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string GenderDescription { get; set; }

	[JsonProperty("birthdate", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public DateTimeOffset? Birthdate { get; set; }

	[JsonProperty("firstName", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string FirstName { get; set; }

	[JsonProperty("middleName", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string MiddleName { get; set; }

	[JsonProperty("paternalLastName", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string PaternalLastName { get; set; }

	[JsonProperty("maternalLastName", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string MaternalLastName { get; set; }

	[JsonProperty("fullName", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string FullName { get; set; }

	[JsonProperty("curp", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string Curp { get; set; }

	[JsonProperty("cuntry", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string Cuntry { get; set; }

	[JsonProperty("zipCode", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string ZipCode { get; set; }

	[JsonProperty("neightborhood", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string Neightborhood { get; set; }

	[JsonProperty("stateProvince", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string StateProvince { get; set; }

	[JsonProperty("city", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string City { get; set; }

	[JsonProperty("street", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string Street { get; set; }

	[JsonProperty("outdoorNumber", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string OutdoorNumber { get; set; }

	[JsonProperty("indoorNumber", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string IndoorNumber { get; set; }

	[JsonProperty("wildCard", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string WildCard { get; set; }

	[JsonProperty("titularName", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string TitularName { get; set; }

	[JsonProperty("titularCuntry", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string TitularCuntry { get; set; }

	[JsonProperty("titularZipCode", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string TitularZipCode { get; set; }

	[JsonProperty("titularNeightborhood", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string TitularNeightborhood { get; set; }

	[JsonProperty("titularStateProvince", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string TitularStateProvince { get; set; }

	[JsonProperty("titularCity", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string TitularCity { get; set; }

	[JsonProperty("titularStreet", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string TitularStreet { get; set; }

	[JsonProperty("titularOutdoorNumber", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string TitularOutdoorNumber { get; set; }

	[JsonProperty("titularIndoorNumber", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string TitularIndoorNumber { get; set; }
}
