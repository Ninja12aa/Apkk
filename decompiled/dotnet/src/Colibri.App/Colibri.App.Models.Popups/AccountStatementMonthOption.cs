using System.CodeDom.Compiler;
using System.Collections.Generic;
using System.Diagnostics.CodeAnalysis;
using CommunityToolkit.Mvvm.ComponentModel;
using CommunityToolkit.Mvvm.ComponentModel.__Internals;

namespace Colibri.App.Models.Popups;

public class AccountStatementMonthOption : ObservableObject
{
	[ObservableProperty]
	private string displayText;

	[ObservableProperty]
	private string month;

	[ObservableProperty]
	private string year;

	[ObservableProperty]
	private bool isSelected;

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public string DisplayText
	{
		get
		{
			return displayText;
		}
		[MemberNotNull("displayText")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(displayText, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.DisplayText);
				displayText = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.DisplayText);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public string Month
	{
		get
		{
			return month;
		}
		[MemberNotNull("month")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(month, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.Month);
				month = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.Month);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public string Year
	{
		get
		{
			return year;
		}
		[MemberNotNull("year")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(year, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.Year);
				year = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.Year);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public bool IsSelected
	{
		get
		{
			return isSelected;
		}
		set
		{
			if (!EqualityComparer<bool>.Default.Equals(isSelected, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.IsSelected);
				isSelected = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.IsSelected);
			}
		}
	}
}
