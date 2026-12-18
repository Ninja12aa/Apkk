using System.CodeDom.Compiler;
using System.Collections.Generic;
using System.Diagnostics.CodeAnalysis;
using CommunityToolkit.Mvvm.ComponentModel;
using CommunityToolkit.Mvvm.ComponentModel.__Internals;

namespace Colibri.App.Models.Controls;

public class CategoryItem : ObservableObject
{
	[ObservableProperty]
	private string key;

	[ObservableProperty]
	private string description;

	[ObservableProperty]
	private bool isSelected;

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public string Key
	{
		get
		{
			return key;
		}
		[MemberNotNull("key")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(key, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.Key);
				key = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.Key);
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
