using System;
using SQLite;

namespace Colibri.App.Models.DataBase;

[Table("TAccount")]
public class TAccount
{
	[PrimaryKey]
	public string AccountNumber { get; set; }

	public string Token { get; set; }

	public string ExpirationDate { get; set; }

	public string Alias { get; set; }

	public string Masked { get; set; }

	public int ProcessorID { get; set; }

	public string ProcessorDescription { get; set; }

	public int CardStatusID { get; set; }

	public string CardStatusDescription { get; set; }

	public string ProductCode { get; set; }

	public string ProductName { get; set; }

	public string AffinityCode { get; set; }

	public bool? CardOpStatus { get; set; }

	public string CardOpStatusDescription { get; set; }

	public string WildCard { get; set; }

	public string CustomerKey { get; set; }

	public bool IsMainCard { get; set; }

	public decimal? Balance { get; set; }

	public string BalanceLabel => Balance?.ToString("C2");

	public DateTime? LastBalanceUpdateDate { get; set; }

	public string CardGroupDescription { get; set; }

	public DateTime? PayingDate { get; set; }

	public DateTime? LastPayingDate { get; set; }

	public string ImageCard { get; set; }

	public string ImageCardSmall { get; set; }

	public string CurrencyCode { get; set; }

	public string CurrencySymbol { get; set; }

	public int CanChangeCardStatusId { get; set; }

	public int CardStatusVisibilityId { get; set; }

	public int CanChangeNipId { get; set; }

	public int CardDetailVisibility { get; set; }

	public int CanC2CIn { get; set; }

	public int CanC2COut { get; set; }

	public int CanSpeiIn { get; set; }

	public int CanSpeiOut { get; set; }

	public int CanRequestFunds { get; set; }

	public int CanRequestServices { get; set; }

	public int Controls { get; set; }

	public int HasGroupId { get; set; }

	public int HasDepositDateId { get; set; }

	public string OwnCardsSecurityIds { get; set; }

	public string ThirdPartyCardsSecurityIds { get; set; }

	public int CanRefreshBalance { get; set; }

	public int BalanceRefreshAttempts { get; set; }

	public int CanCardReplacement { get; set; }

	public int AffiliatedBusinesses { get; set; }

	public int Faqs { get; set; }

	public int CanShowPinOffline { get; set; }

	public int HasPocket { get; set; }

	public int PocketTypeId { get; set; }

	public int AccountStatementId { get; set; }
}
