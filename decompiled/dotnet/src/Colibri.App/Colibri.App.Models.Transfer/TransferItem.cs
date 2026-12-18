using System.CodeDom.Compiler;
using System.Collections.Generic;
using System.Diagnostics.CodeAnalysis;
using Colibri.App.Models.Controls;
using Colibri.App.Models.Enums;
using CommunityToolkit.Mvvm.ComponentModel;
using CommunityToolkit.Mvvm.ComponentModel.__Internals;

namespace Colibri.App.Models.Transfer;

public class TransferItem : ActionItem
{
	[ObservableProperty]
	public string identifier;

	[ObservableProperty]
	public string alias;

	[ObservableProperty]
	public string currencyCode;

	[ObservableProperty]
	public bool saveAccount;

	public TransferItemType ItemType { get; set; }

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public string Identifier
	{
		get
		{
			return identifier;
		}
		[MemberNotNull("identifier")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(identifier, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.Identifier);
				identifier = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.Identifier);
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
	public bool SaveAccount
	{
		get
		{
			return saveAccount;
		}
		set
		{
			if (!EqualityComparer<bool>.Default.Equals(saveAccount, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.SaveAccount);
				saveAccount = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.SaveAccount);
			}
		}
	}
}
