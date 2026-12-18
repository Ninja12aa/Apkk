using System;
using System.CodeDom.Compiler;
using Newtonsoft.Json;

namespace Colibri.ClientRest;

[GeneratedCode("NJsonSchema", "13.18.2.0 (NJsonSchema v10.8.0.0 (Newtonsoft.Json v13.0.0.0))")]
public class ResponseDataRenomination
{
	[JsonProperty("nombre", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string Nombre { get; set; }

	[JsonProperty("apellidoPaterno", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string ApellidoPaterno { get; set; }

	[JsonProperty("apellidoMaterno", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string ApellidoMaterno { get; set; }

	[JsonProperty("genero", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string Genero { get; set; }

	[JsonProperty("calle", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string Calle { get; set; }

	[JsonProperty("numeroExterior", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string NumeroExterior { get; set; }

	[JsonProperty("numeroInterior", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string NumeroInterior { get; set; }

	[JsonProperty("colonia", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string Colonia { get; set; }

	[JsonProperty("municipio", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string Municipio { get; set; }

	[JsonProperty("codigoPostal", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string CodigoPostal { get; set; }

	[JsonProperty("numeroCuenta", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string NumeroCuenta { get; set; }

	[JsonProperty("tokenTarjeta", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string TokenTarjeta { get; set; }

	[JsonProperty("telefono", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string Telefono { get; set; }

	[JsonProperty("claveCliente", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string ClaveCliente { get; set; }

	[JsonProperty("producto", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string Producto { get; set; }

	[JsonProperty("fechaNacimiento", Required = Required.DisallowNull, NullValueHandling = NullValueHandling.Ignore)]
	public DateTimeOffset FechaNacimiento { get; set; }

	[JsonProperty("correo", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string Correo { get; set; }

	[JsonProperty("estadoCivil", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string EstadoCivil { get; set; }

	[JsonProperty("userID", Required = Required.Default, NullValueHandling = NullValueHandling.Ignore)]
	public string UserID { get; set; }

	[JsonProperty("accountID", Required = Required.DisallowNull, NullValueHandling = NullValueHandling.Ignore)]
	public int AccountID { get; set; }

	[JsonProperty("cardID", Required = Required.DisallowNull, NullValueHandling = NullValueHandling.Ignore)]
	public int CardID { get; set; }
}
