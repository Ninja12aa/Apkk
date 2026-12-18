using Colibri.App.Models.DataBase;
using Colibri.App.Models.Home;
using Colibri.Models.Enums;
using Colibri.Models.Models.Cards;

namespace Colibri.App.Models.Mappers;

public static class AccountMapper
{
	public static TAccount ToTAccount(this Colibri.Models.Models.Cards.Card card, string accountNumber, bool isMainCard = false, string assetImageUrl = "", string assetImageSmallUrl = "")
	{
		if (card == null)
		{
			return null;
		}
		return new TAccount
		{
			AccountNumber = accountNumber,
			Token = card.Token,
			Alias = card.Alias,
			Masked = card.MaskedShort,
			ExpirationDate = card.ExpirationDate,
			CardGroupDescription = card.CardGroupDescription,
			WildCard = card.WildCard,
			PayingDate = card.PayingDate,
			LastPayingDate = card.LastPayingDate,
			ImageCard = assetImageUrl,
			ImageCardSmall = assetImageSmallUrl,
			CardDetailVisibility = card.CardDetailVisibility,
			CustomerKey = card.CustomerKey,
			ProductCode = card.Product?.ProductCode,
			ProductName = card.Product?.ProductName,
			AffinityCode = card.Product?.AffinityCode,
			CanChangeNipId = (card.Product?.CanChangePINID ?? 0),
			CanC2CIn = (card.Product?.CanC2CInID ?? 0),
			CanC2COut = (card.Product?.CanC2COutID ?? 0),
			CanSpeiIn = (card.Product?.CanSpeiInID ?? 0),
			CanSpeiOut = (card.Product?.CanSpeiOutID ?? 0),
			CanRequestFunds = (card.Product?.CanRequestFundID ?? 0),
			CanRequestServices = (card.Product?.CanRequestServices ?? 0),
			Controls = (card.Product?.Controls ?? 0),
			HasGroupId = (card.Product?.HasGroupId ?? 0),
			HasDepositDateId = (card.Product?.HasDepositDateId ?? 0),
			OwnCardsSecurityIds = (card.Product?.OwnCardsSecurityIds ?? string.Empty),
			ThirdPartyCardsSecurityIds = (card.Product?.ThirdPartyCardsSecurityIds ?? string.Empty),
			CanRefreshBalance = (card.Product?.CanRefreshBalance ?? 0),
			BalanceRefreshAttempts = 0,
			CanCardReplacement = (card.Product?.CanCardReplacement ?? 0),
			AffiliatedBusinesses = (card.Product?.AffiliatedBusinesses ?? 0),
			Faqs = (card.Product?.Faqs ?? 0),
			CanShowPinOffline = (card.Product?.CanShowPINOfflineId ?? 0),
			HasPocket = (card.Product?.HasPocket ?? 0),
			AccountStatementId = (card.Product?.AccountStatementId ?? 0),
			CurrencyCode = card.Product?.Currency?.ISOCode,
			CurrencySymbol = card.Product?.Currency?.ISOSymbol,
			ProcessorID = (card.Processor?.ProcessorID ?? 0),
			ProcessorDescription = card.Processor?.Description,
			CardStatusID = (card.CardStatus?.CardStatusID ?? 0),
			CardStatusDescription = card.CardStatus?.Description,
			CanChangeCardStatusId = (card.CardStatus?.CanChangeCardStatusID ?? 0),
			CardStatusVisibilityId = (card.CardStatus?.CardStatusVisibilityID ?? 0),
			IsMainCard = isMainCard
		};
	}

	public static Account ToAccountUi(this TAccount tAccount)
	{
		if (tAccount == null)
		{
			return null;
		}
		return new Account
		{
			AccountNumber = tAccount.AccountNumber,
			Token = tAccount.Token,
			Alias = tAccount.Alias,
			Masked = tAccount.Masked,
			CardGroupDescription = tAccount.CardGroupDescription,
			WildCard = tAccount.WildCard,
			PayingDate = tAccount.PayingDate,
			LastPayingDate = tAccount.LastPayingDate,
			ImageProduct = tAccount.ImageCard,
			ImageProductSmall = tAccount.ImageCardSmall,
			CustomerKey = tAccount.CustomerKey,
			CanChangeNip = (tAccount.CanChangeNipId == 1),
			CardDetailVisibility = (tAccount.CardDetailVisibility == 1),
			CanC2COut = (tAccount.CanC2COut == 1),
			CanRequestFunds = (tAccount.CanRequestFunds == 1),
			CanRequestServices = (tAccount.CanRequestServices == 1),
			Controls = (tAccount.Controls == 1),
			HasGroup = (tAccount.HasGroupId == 1),
			HasDepositDate = (tAccount.HasDepositDateId == 1),
			OwnCardsSecurityIds = tAccount.OwnCardsSecurityIds,
			ThirdPartyCardsSecurityIds = tAccount.ThirdPartyCardsSecurityIds,
			CanRefreshBalance = (tAccount.CanRefreshBalance == 1),
			BalanceRefreshAttempts = tAccount.BalanceRefreshAttempts,
			CanCardReplacement = (tAccount.CanCardReplacement == 1),
			AffiliatedBusinesses = (tAccount.AffiliatedBusinesses == 1),
			Faqs = (tAccount.Faqs == 1),
			CanShowPinOffline = (tAccount.CanShowPinOffline == 1),
			HasPockets = (PocketConfiguration)tAccount.HasPocket,
			AccountStatement = (tAccount.AccountStatementId == 1),
			Product = tAccount.ProductCode,
			AffinityCode = tAccount.AffinityCode,
			CurrencyCode = tAccount.CurrencyCode,
			CurrencySymbol = tAccount.CurrencySymbol,
			ProcessorID = tAccount.ProcessorID,
			CardOpStatus = new CardOpStatus
			{
				CardStatusVisibility = (tAccount.CardStatusVisibilityId == 2),
				CanChangeCardStatus = (tAccount.CanChangeCardStatusId == 2)
			},
			Balance = (tAccount.Balance.HasValue ? new Balance(tAccount.Balance, tAccount.LastBalanceUpdateDate, notAvailable: false, tAccount.CurrencySymbol) : new Balance()),
			IsMainCard = tAccount.IsMainCard
		};
	}
}
