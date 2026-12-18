namespace Colibri.Models.Models.Products;

public class Product
{
	public string ProductCode { get; set; }

	public string ProductName { get; set; }

	public string AffinityCode { get; set; }

	public int CanChangePINID { get; set; }

	public int CanShowPINOfflineId { get; set; }

	public int CanC2CInID { get; set; }

	public int CanC2COutID { get; set; }

	public int CanSpeiInID { get; set; }

	public int CanSpeiOutID { get; set; }

	public int CanRequestFundID { get; set; }

	public int ShowSurvey { get; set; }

	public int CanRequestServices { get; set; }

	public int CanPushProvisioning { get; set; }

	public int Controls { get; set; }

	public Currency Currency { get; set; }

	public int HasGroupId { get; set; }

	public int HasDepositDateId { get; set; }

	public int CanRefreshBalance { get; set; }

	public string OwnCardsSecurityIds { get; set; }

	public string ThirdPartyCardsSecurityIds { get; set; }

	public int CanCardReplacement { get; set; }

	public int AffiliatedBusinesses { get; set; }

	public int Faqs { get; set; }

	public int HasPocket { get; set; }

	public int AccountStatementId { get; set; }

	public int C2CPocketsOutId { get; set; }

	public int OwnCardsAsRecipientsId { get; set; }

	public int ThirdPartyCardsAsRecipientsId { get; set; }

	public int PocketsAsRecipientsId { get; set; }
}
