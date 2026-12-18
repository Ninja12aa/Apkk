using System.CodeDom.Compiler;
using System.Collections.Generic;
using System.Diagnostics.CodeAnalysis;
using CommunityToolkit.Mvvm.ComponentModel;
using CommunityToolkit.Mvvm.ComponentModel.__Internals;

namespace Colibri.App.Models.Controls;

public class BadgeItem : ObservableObject
{
	[ObservableProperty]
	private string text;

	[ObservableProperty]
	private bool isVisible;

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public string Text
	{
		get
		{
			return text;
		}
		[MemberNotNull("text")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(text, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.Text);
				text = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.Text);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public bool IsVisible
	{
		get
		{
			return isVisible;
		}
		set
		{
			if (!EqualityComparer<bool>.Default.Equals(isVisible, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.IsVisible);
				isVisible = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.IsVisible);
			}
		}
	}
}
