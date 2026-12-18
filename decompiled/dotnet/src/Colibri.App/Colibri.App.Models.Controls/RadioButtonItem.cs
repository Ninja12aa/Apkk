using System.CodeDom.Compiler;
using System.Collections.Generic;
using System.Diagnostics.CodeAnalysis;
using CommunityToolkit.Mvvm.ComponentModel;
using CommunityToolkit.Mvvm.ComponentModel.__Internals;

namespace Colibri.App.Models.Controls;

public class RadioButtonItem : ObservableObject
{
	[ObservableProperty]
	private string value;

	[ObservableProperty]
	private string groupName;

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public string Value
	{
		get
		{
			return value;
		}
		[MemberNotNull("value")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(this.value, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.Value);
				this.value = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.Value);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public string GroupName
	{
		get
		{
			return groupName;
		}
		[MemberNotNull("groupName")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(groupName, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.GroupName);
				groupName = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.GroupName);
			}
		}
	}
}
