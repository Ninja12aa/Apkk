using System.CodeDom.Compiler;
using System.Collections.Generic;
using System.Diagnostics.CodeAnalysis;
using CommunityToolkit.Mvvm.ComponentModel;
using CommunityToolkit.Mvvm.ComponentModel.__Internals;

namespace Colibri.App.Models.Controls;

public class PickerItem : ObservableObject
{
	[ObservableProperty]
	private string text;

	public object Data { get; set; }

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
}
