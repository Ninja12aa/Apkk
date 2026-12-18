using System.CodeDom.Compiler;
using System.Collections.Generic;
using System.Diagnostics.CodeAnalysis;
using CommunityToolkit.Mvvm.ComponentModel;
using CommunityToolkit.Mvvm.ComponentModel.__Internals;

namespace Colibri.App.Models.UIModels;

public class KeyValueItem : ObservableObject
{
	[ObservableProperty]
	private string key;

	[ObservableProperty]
	private string value;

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
}
