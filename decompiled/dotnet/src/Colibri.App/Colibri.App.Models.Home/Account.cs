using System;
using System.CodeDom.Compiler;
using System.Collections.Generic;
using System.Collections.ObjectModel;
using System.Diagnostics.CodeAnalysis;
using System.Globalization;
using System.Linq;
using System.Windows.Input;
using Colibri.App.Helpers;
using Colibri.Models.Enums;
using CommunityToolkit.Mvvm.ComponentModel;
using CommunityToolkit.Mvvm.ComponentModel.__Internals;

namespace Colibri.App.Models.Home;

public class Account : ObservableObject
{
	[ObservableProperty]
	private string accountNumber;

	[ObservableProperty]
	private string token;

	[ObservableProperty]
	private string expirationDate;

	[ObservableProperty]
	private string alias;

	[ObservableProperty]
	private string masked;

	[ObservableProperty]
	private int processorID;

	[ObservableProperty]
	private string description;

	[ObservableProperty]
	private bool isMainCard;

	[ObservableProperty]
	private bool isLoaded;

	[ObservableProperty]
	private Balance balance;

	[ObservableProperty]
	private CardOpStatus cardOpStatus;

	[ObservableProperty]
	private string wildCard;

	[ObservableProperty]
	private string customerKey;

	[ObservableProperty]
	private string payingDateLabel;

	[ObservableProperty]
	private string cardGroupDescription;

	[ObservableProperty]
	private string product;

	[ObservableProperty]
	private bool canChangeNip;

	[ObservableProperty]
	private string imageProduct;

	[ObservableProperty]
	private string imageProductSmall = "card_default_sm";

	[ObservableProperty]
	private bool cardDetailVisibility;

	[ObservableProperty]
	private bool canC2COut;

	[ObservableProperty]
	private bool canRequestFunds;

	[ObservableProperty]
	private string currencyCode;

	[ObservableProperty]
	private string currencySymbol;

	[ObservableProperty]
	private bool hasGroup;

	[ObservableProperty]
	private bool hasDepositDate;

	[ObservableProperty]
	private bool canRefreshBalance;

	[ObservableProperty]
	private bool affiliatedBusinesses;

	[ObservableProperty]
	private bool faqs;

	[ObservableProperty]
	private bool canShowPinOffline;

	[ObservableProperty]
	[NotifyPropertyChangedFor("HasActivePockets")]
	[NotifyPropertyChangedFor("IsMainBalanceSectionVisible")]
	[NotifyPropertyChangedFor("DisplayedMainBalanceTitle")]
	[NotifyPropertyChangedFor("DisplayedMainBalanceLabel")]
	[NotifyPropertyChangedFor("DisplayedMainBalanceCurrency")]
	[NotifyPropertyChangedFor("IsPocketsSectionVisible")]
	[NotifyPropertyChangedFor("DisplayedPocketsSectionBalanceLabel")]
	[NotifyPropertyChangedFor("IsBalanceTooltipVisible")]
	[NotifyPropertyChangedFor("IsBalanceRefreshVisible")]
	[NotifyPropertyChangedFor("DisplayedDetailsBalanceTitle")]
	private PocketConfiguration hasPockets;

	[ObservableProperty]
	private ObservableCollection<Pocket> pockets;

	public DateTime? PayingDate { get; set; }

	public DateTime? LastPayingDate { get; set; }

	public ICommand SelectedAccountCommand { get; set; }

	public string AffinityCode { get; set; }

	public bool CanRequestServices { get; set; }

	public bool Controls { get; set; }

	public string OwnCardsSecurityIds { get; set; }

	public string ThirdPartyCardsSecurityIds { get; set; }

	public bool CanCardReplacement { get; set; }

	public int BalanceRefreshAttempts { get; set; }

	public bool HasActivePockets => HasPockets != PocketConfiguration.SingleBalance;

	public decimal TotalPocketsBalance
	{
		get
		{
			if (Pockets == null || Pockets.Count == 0)
			{
				return 0m;
			}
			List<string> list = (from p in Pockets
				where p.CurrencyCode != null
				select p.CurrencyCode).Distinct().ToList();
			if (list.Count > 1)
			{
				return -1m;
			}
			return Pockets.Sum((Pocket p) => p.Balance);
		}
	}

	public string TotalPocketsBalanceLabel
	{
		get
		{
			if (Pockets == null || Pockets.Count == 0)
			{
				return "0.00";
			}
			if (TotalPocketsBalance == -1m)
			{
				return "No Disponible";
			}
			return CurrencySymbol + TotalPocketsBalance.ToString("N2", CultureInfo.CurrentCulture) + " " + CurrencyCode;
		}
	}

	public Pocket CurrentPocket { get; set; }

	public bool AccountStatement { get; set; }

	public bool IsMainBalanceSectionVisible => true;

	public string DisplayedMainBalanceTitle
	{
		get
		{
			switch (HasPockets)
			{
			case PocketConfiguration.MonocurrencyWithoutMainBalance:
			{
				string copy2 = TextResourceProvider.GetCopy("LBTAMP");
				if (string.IsNullOrEmpty(copy2))
				{
					return "Acumulado en monederos";
				}
				return copy2;
			}
			case PocketConfiguration.MulticurrencyWithoutMainSolo:
			case PocketConfiguration.MulticurrencyWithMainBalanceInPocketList:
				return string.Empty;
			default:
			{
				string copy = TextResourceProvider.GetCopy("LBTB");
				if (string.IsNullOrEmpty(copy))
				{
					return "Saldo";
				}
				return copy;
			}
			}
		}
	}

	public bool IsBalanceTooltipVisible
	{
		get
		{
			if (HasPockets != PocketConfiguration.MulticurrencyWithoutMainSolo)
			{
				return HasPockets != PocketConfiguration.MulticurrencyWithMainBalanceInPocketList;
			}
			return false;
		}
	}

	public bool IsBalanceRefreshVisible
	{
		get
		{
			if (HasPockets != PocketConfiguration.MulticurrencyWithoutMainSolo)
			{
				return HasPockets != PocketConfiguration.MulticurrencyWithMainBalanceInPocketList;
			}
			return false;
		}
	}

	public string DisplayedMainBalanceLabel
	{
		get
		{
			switch (HasPockets)
			{
			case PocketConfiguration.MonocurrencyWithoutMainBalance:
				return TotalPocketsBalanceLabel;
			case PocketConfiguration.MulticurrencyWithoutMainSolo:
			case PocketConfiguration.MulticurrencyWithMainBalanceInPocketList:
			{
				string copy = TextResourceProvider.GetCopy("LBL_MULTICURRENCY");
				if (string.IsNullOrEmpty(copy))
				{
					return "Multidivisa";
				}
				return copy;
			}
			default:
				return Balance?.BalanceLabel ?? "0.00";
			}
		}
	}

	public string DisplayedMainBalanceCurrency
	{
		get
		{
			switch (HasPockets)
			{
			case PocketConfiguration.MonocurrencyWithoutMainBalance:
			case PocketConfiguration.MulticurrencyWithoutMainSolo:
			case PocketConfiguration.MulticurrencyWithMainBalanceInPocketList:
				return string.Empty;
			default:
				return CurrencyCode;
			}
		}
	}

	public string DisplayedDetailsBalanceTitle
	{
		get
		{
			switch (HasPockets)
			{
			case PocketConfiguration.MonocurrencyWithoutMainBalance:
			{
				string copy2 = TextResourceProvider.GetCopy("LBTAMP");
				if (string.IsNullOrEmpty(copy2))
				{
					return "Acumulado en monederos";
				}
				return copy2;
			}
			case PocketConfiguration.MulticurrencyWithoutMainSolo:
			case PocketConfiguration.MulticurrencyWithMainBalanceInPocketList:
				return string.Empty;
			default:
			{
				string copy = TextResourceProvider.GetCopy("LBTAB");
				if (string.IsNullOrEmpty(copy))
				{
					return "Saldo disponible";
				}
				return copy;
			}
			}
		}
	}

	public bool IsPocketsSectionVisible
	{
		get
		{
			if ((HasPockets == PocketConfiguration.MonocurrencyWithMainBalance || HasPockets == PocketConfiguration.MulticurrencyWithMainBalance || HasPockets == PocketConfiguration.MulticurrencyWithMainBalanceInPocketList) && Pockets != null)
			{
				return Pockets.Count > 0;
			}
			return false;
		}
	}

	public string DisplayedPocketsSectionBalanceLabel
	{
		get
		{
			switch (HasPockets)
			{
			case PocketConfiguration.MonocurrencyWithMainBalance:
			case PocketConfiguration.MonocurrencyWithoutMainBalance:
				return TotalPocketsBalanceLabel;
			case PocketConfiguration.MulticurrencyWithMainBalance:
			case PocketConfiguration.MulticurrencyWithoutMainSolo:
			case PocketConfiguration.MulticurrencyWithMainBalanceInPocketList:
			{
				string copy = TextResourceProvider.GetCopy("LBL_MULTICURRENCY");
				if (string.IsNullOrEmpty(copy))
				{
					return "Multidivisa";
				}
				return copy;
			}
			default:
				return string.Empty;
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public string AccountNumber
	{
		get
		{
			return accountNumber;
		}
		[MemberNotNull("accountNumber")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(accountNumber, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.AccountNumber);
				accountNumber = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.AccountNumber);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public string Token
	{
		get
		{
			return token;
		}
		[MemberNotNull("token")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(token, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.Token);
				token = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.Token);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public string ExpirationDate
	{
		get
		{
			return expirationDate;
		}
		[MemberNotNull("expirationDate")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(expirationDate, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.ExpirationDate);
				expirationDate = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.ExpirationDate);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public string Alias
	{
		get
		{
			return alias;
		}
		[MemberNotNull("alias")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(alias, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.Alias);
				alias = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.Alias);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public string Masked
	{
		get
		{
			return masked;
		}
		[MemberNotNull("masked")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(masked, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.Masked);
				masked = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.Masked);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public int ProcessorID
	{
		get
		{
			return processorID;
		}
		set
		{
			if (!EqualityComparer<int>.Default.Equals(processorID, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.ProcessorID);
				processorID = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.ProcessorID);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public string Description
	{
		get
		{
			return description;
		}
		[MemberNotNull("description")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(description, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.Description);
				description = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.Description);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public bool IsMainCard
	{
		get
		{
			return isMainCard;
		}
		set
		{
			if (!EqualityComparer<bool>.Default.Equals(isMainCard, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.IsMainCard);
				isMainCard = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.IsMainCard);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public bool IsLoaded
	{
		get
		{
			return isLoaded;
		}
		set
		{
			if (!EqualityComparer<bool>.Default.Equals(isLoaded, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.IsLoaded);
				isLoaded = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.IsLoaded);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public Balance Balance
	{
		get
		{
			return balance;
		}
		[MemberNotNull("balance")]
		set
		{
			if (!EqualityComparer<Colibri.App.Models.Home.Balance>.Default.Equals(balance, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.Balance);
				balance = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.Balance);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public CardOpStatus CardOpStatus
	{
		get
		{
			return cardOpStatus;
		}
		[MemberNotNull("cardOpStatus")]
		set
		{
			if (!EqualityComparer<Colibri.App.Models.Home.CardOpStatus>.Default.Equals(cardOpStatus, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.CardOpStatus);
				cardOpStatus = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.CardOpStatus);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public string WildCard
	{
		get
		{
			return wildCard;
		}
		[MemberNotNull("wildCard")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(wildCard, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.WildCard);
				wildCard = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.WildCard);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public string CustomerKey
	{
		get
		{
			return customerKey;
		}
		[MemberNotNull("customerKey")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(customerKey, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.CustomerKey);
				customerKey = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.CustomerKey);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public string PayingDateLabel
	{
		get
		{
			return payingDateLabel;
		}
		[MemberNotNull("payingDateLabel")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(payingDateLabel, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.PayingDateLabel);
				payingDateLabel = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.PayingDateLabel);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public string CardGroupDescription
	{
		get
		{
			return cardGroupDescription;
		}
		[MemberNotNull("cardGroupDescription")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(cardGroupDescription, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.CardGroupDescription);
				cardGroupDescription = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.CardGroupDescription);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public string Product
	{
		get
		{
			return product;
		}
		[MemberNotNull("product")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(product, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.Product);
				product = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.Product);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public bool CanChangeNip
	{
		get
		{
			return canChangeNip;
		}
		set
		{
			if (!EqualityComparer<bool>.Default.Equals(canChangeNip, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.CanChangeNip);
				canChangeNip = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.CanChangeNip);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public string ImageProduct
	{
		get
		{
			return imageProduct;
		}
		[MemberNotNull("imageProduct")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(imageProduct, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.ImageProduct);
				imageProduct = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.ImageProduct);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public string ImageProductSmall
	{
		get
		{
			return imageProductSmall;
		}
		[MemberNotNull("imageProductSmall")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(imageProductSmall, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.ImageProductSmall);
				imageProductSmall = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.ImageProductSmall);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public bool CardDetailVisibility
	{
		get
		{
			return cardDetailVisibility;
		}
		set
		{
			if (!EqualityComparer<bool>.Default.Equals(cardDetailVisibility, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.CardDetailVisibility);
				cardDetailVisibility = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.CardDetailVisibility);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public bool CanC2COut
	{
		get
		{
			return canC2COut;
		}
		set
		{
			if (!EqualityComparer<bool>.Default.Equals(canC2COut, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.CanC2COut);
				canC2COut = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.CanC2COut);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public bool CanRequestFunds
	{
		get
		{
			return canRequestFunds;
		}
		set
		{
			if (!EqualityComparer<bool>.Default.Equals(canRequestFunds, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.CanRequestFunds);
				canRequestFunds = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.CanRequestFunds);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public string CurrencyCode
	{
		get
		{
			return currencyCode;
		}
		[MemberNotNull("currencyCode")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(currencyCode, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.CurrencyCode);
				currencyCode = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.CurrencyCode);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public string CurrencySymbol
	{
		get
		{
			return currencySymbol;
		}
		[MemberNotNull("currencySymbol")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(currencySymbol, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.CurrencySymbol);
				currencySymbol = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.CurrencySymbol);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public bool HasGroup
	{
		get
		{
			return hasGroup;
		}
		set
		{
			if (!EqualityComparer<bool>.Default.Equals(hasGroup, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.HasGroup);
				hasGroup = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.HasGroup);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public bool HasDepositDate
	{
		get
		{
			return hasDepositDate;
		}
		set
		{
			if (!EqualityComparer<bool>.Default.Equals(hasDepositDate, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.HasDepositDate);
				hasDepositDate = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.HasDepositDate);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public bool CanRefreshBalance
	{
		get
		{
			return canRefreshBalance;
		}
		set
		{
			if (!EqualityComparer<bool>.Default.Equals(canRefreshBalance, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.CanRefreshBalance);
				canRefreshBalance = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.CanRefreshBalance);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public bool AffiliatedBusinesses
	{
		get
		{
			return affiliatedBusinesses;
		}
		set
		{
			if (!EqualityComparer<bool>.Default.Equals(affiliatedBusinesses, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.AffiliatedBusinesses);
				affiliatedBusinesses = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.AffiliatedBusinesses);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public bool Faqs
	{
		get
		{
			return faqs;
		}
		set
		{
			if (!EqualityComparer<bool>.Default.Equals(faqs, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.Faqs);
				faqs = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.Faqs);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public bool CanShowPinOffline
	{
		get
		{
			return canShowPinOffline;
		}
		set
		{
			if (!EqualityComparer<bool>.Default.Equals(canShowPinOffline, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.CanShowPinOffline);
				canShowPinOffline = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.CanShowPinOffline);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public PocketConfiguration HasPockets
	{
		get
		{
			return hasPockets;
		}
		set
		{
			if (!EqualityComparer<PocketConfiguration>.Default.Equals(hasPockets, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.HasPockets);
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.HasActivePockets);
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.IsMainBalanceSectionVisible);
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.DisplayedMainBalanceTitle);
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.DisplayedMainBalanceLabel);
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.DisplayedMainBalanceCurrency);
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.IsPocketsSectionVisible);
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.DisplayedPocketsSectionBalanceLabel);
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.IsBalanceTooltipVisible);
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.IsBalanceRefreshVisible);
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.DisplayedDetailsBalanceTitle);
				hasPockets = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.HasPockets);
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.HasActivePockets);
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.IsMainBalanceSectionVisible);
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.DisplayedMainBalanceTitle);
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.DisplayedMainBalanceLabel);
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.DisplayedMainBalanceCurrency);
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.IsPocketsSectionVisible);
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.DisplayedPocketsSectionBalanceLabel);
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.IsBalanceTooltipVisible);
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.IsBalanceRefreshVisible);
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.DisplayedDetailsBalanceTitle);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public ObservableCollection<Pocket> Pockets
	{
		get
		{
			return pockets;
		}
		[MemberNotNull("pockets")]
		set
		{
			if (!EqualityComparer<ObservableCollection<Pocket>>.Default.Equals(pockets, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.Pockets);
				pockets = value;
				OnPocketsChanged(value);
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.Pockets);
			}
		}
	}

	public Account()
	{
		ImageProductSmall = "card_default_sm";
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	private void OnPocketsChanged(ObservableCollection<Pocket> value)
	{
		OnPropertyChanged("TotalPocketsBalance");
		OnPropertyChanged("TotalPocketsBalanceLabel");
		OnPropertyChanged("DisplayedMainBalanceLabel");
		OnPropertyChanged("DisplayedPocketsSectionBalanceLabel");
		OnPropertyChanged("IsPocketsSectionVisible");
		OnPropertyChanged("HasActivePockets");
	}
}
