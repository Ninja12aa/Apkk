using System;

namespace Colibri.Models.Models.Movements;

public class Operations
{
	public int Id { get; set; }

	public int MovementId { get; set; }

	public DateTime MovementDate { get; set; }

	public string Type { get; set; }

	public string SubType { get; set; }

	public string AccountNumber { get; set; }

	public string CodeCommerce { get; set; }

	public string DescriptionCommerce { get; set; }

	public string CurrencyCode { get; set; }

	public string CurrencyDescription { get; set; }

	public string OriginalAmount { get; set; }

	public string CodeResponseMov { get; set; }

	public string Authorization { get; set; }

	public string Neutralized { get; set; }

	public string CodeDescription { get; set; }

	public string ResponseDescriptionMovement { get; set; }

	public int TransactionType { get; set; }

	public string Modo { get; set; }

	public string Origen { get; set; }

	public string Amount { get; set; }

	public string StatementCategoryDescription { get; set; }

	public long ProcessorTransaccionID { get; set; }

	public string StatementCategoryCode { get; set; }

	public string WalletName { get; set; }

	public string WalletCode { get; set; }

	public string PocketCode { get; set; }

	public string PocketName { get; set; }
}
