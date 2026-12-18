using System;
using System.CodeDom.Compiler;
using System.Collections.Generic;
using System.Diagnostics.CodeAnalysis;
using System.Globalization;
using Colibri.App.Helpers;
using CommunityToolkit.Mvvm.ComponentModel;
using CommunityToolkit.Mvvm.ComponentModel.__Internals;

namespace Colibri.App.Models.Home;

public class Balance : ObservableObject
{
	[ObservableProperty]
	private string balanceLabel;

	[ObservableProperty]
	private string lastDateUpdate;

	[ObservableProperty]
	private bool isLoaded;

	public string AccountNumber { get; set; }

	public decimal AccountBalance { get; set; }

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public string BalanceLabel
	{
		get
		{
			return balanceLabel;
		}
		[MemberNotNull("balanceLabel")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(balanceLabel, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.BalanceLabel);
				balanceLabel = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.BalanceLabel);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public string LastDateUpdate
	{
		get
		{
			return lastDateUpdate;
		}
		[MemberNotNull("lastDateUpdate")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(lastDateUpdate, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.LastDateUpdate);
				lastDateUpdate = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.LastDateUpdate);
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

	public Balance()
	{
		IsLoaded = false;
		BalanceLabel = "...";
	}

	public Balance(decimal? value, DateTime? dateUpdated, bool notAvailable = false, string currencySymbol = "$")
	{
		if (!notAvailable && value.HasValue)
		{
			AccountBalance = value.Value;
			BalanceFormat(currencySymbol);
			DateUpdatedFormat(dateUpdated);
		}
		else
		{
			IsLoaded = true;
			BalanceLabel = TextResourceProvider.GetCopy("MGTNA");
		}
	}

	private void BalanceFormat(string currencySymbol)
	{
		IsLoaded = true;
		NumberFormatInfo cultureInfoMX = CultureProvider.GetCultureInfoMX(currencySymbol);
		string text = AccountBalance.ToString("C", cultureInfoMX);
		BalanceLabel = text;
	}

	public void DateUpdatedFormat(DateTime? date)
	{
		if (date.HasValue)
		{
			DateTime value = date.Value;
			CultureInfo cultureInfo = new CultureInfo("es-MX");
			string text = value.ToString("d MMM yy, HH:mm 'h'", cultureInfo);
			string text2 = TextResourceProvider.GetCopy("LBL_HDLU") ?? "Última actualización";
			LastDateUpdate = text2 + " " + text;
		}
	}
}
