using System.CodeDom.Compiler;
using System.Collections.Generic;
using System.Diagnostics.CodeAnalysis;
using CommunityToolkit.Mvvm.ComponentModel;
using CommunityToolkit.Mvvm.ComponentModel.__Internals;

namespace Colibri.App.Models.Home;

public class NotAvailable : ObservableObject
{
	[ObservableProperty]
	private bool value;

	[ObservableProperty]
	private string description = "No disponible";

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public bool Value
	{
		get
		{
			return value;
		}
		set
		{
			if (!EqualityComparer<bool>.Default.Equals(this.value, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.Value);
				this.value = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.Value);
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
}
