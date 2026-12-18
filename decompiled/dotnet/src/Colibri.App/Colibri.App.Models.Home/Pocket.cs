using System.CodeDom.Compiler;
using System.Collections.Generic;
using System.Diagnostics.CodeAnalysis;
using System.Globalization;
using System.Windows.Input;
using CommunityToolkit.Mvvm.ComponentModel;
using CommunityToolkit.Mvvm.ComponentModel.__Internals;

namespace Colibri.App.Models.Home;

public class Pocket : ObservableObject
{
	[ObservableProperty]
	private string id;

	[ObservableProperty]
	private string description;

	[ObservableProperty]
	private decimal balance;

	[ObservableProperty]
	private string currencyCode;

	[ObservableProperty]
	private string currencySymbol;

	[ObservableProperty]
	private bool isMainPocket;

	[ObservableProperty]
	private string dateFormatted;

	[ObservableProperty]
	private string imagePocketSmall;

	public ICommand SelectedPocketCommand { get; set; }

	public string BalanceLabel
	{
		get
		{
			if (Balance == 0m)
			{
				return "0.00";
			}
			return Balance.ToString("N2", CultureInfo.CurrentCulture);
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public string Id
	{
		get
		{
			return id;
		}
		[MemberNotNull("id")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(id, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.Id);
				id = value;
				OnIdChanged(value);
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.Id);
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
	public decimal Balance
	{
		get
		{
			return balance;
		}
		set
		{
			if (!EqualityComparer<decimal>.Default.Equals(balance, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.Balance);
				balance = value;
				OnBalanceChanged(value);
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.Balance);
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
	public bool IsMainPocket
	{
		get
		{
			return isMainPocket;
		}
		set
		{
			if (!EqualityComparer<bool>.Default.Equals(isMainPocket, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.IsMainPocket);
				isMainPocket = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.IsMainPocket);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public string DateFormatted
	{
		get
		{
			return dateFormatted;
		}
		[MemberNotNull("dateFormatted")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(dateFormatted, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.DateFormatted);
				dateFormatted = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.DateFormatted);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public string ImagePocketSmall
	{
		get
		{
			return imagePocketSmall;
		}
		[MemberNotNull("imagePocketSmall")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(imagePocketSmall, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.ImagePocketSmall);
				imagePocketSmall = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.ImagePocketSmall);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	private void OnIdChanged(string value)
	{
		OnPropertyChanged("ImagePocketSmall");
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	private void OnBalanceChanged(decimal value)
	{
		OnPropertyChanged("BalanceLabel");
	}
}
