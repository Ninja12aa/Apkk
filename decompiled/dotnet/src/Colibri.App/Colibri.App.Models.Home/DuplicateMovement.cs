using System.CodeDom.Compiler;
using System.Collections.Generic;
using System.Diagnostics.CodeAnalysis;
using System.Windows.Input;
using CommunityToolkit.Mvvm.ComponentModel;
using CommunityToolkit.Mvvm.ComponentModel.__Internals;

namespace Colibri.App.Models.Home;

public class DuplicateMovement : ObservableObject
{
	[ObservableProperty]
	private bool isSelected;

	[ObservableProperty]
	private ICommand duplicateMovementCommand;

	public Movement Movement { get; set; }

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

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public ICommand DuplicateMovementCommand
	{
		get
		{
			return duplicateMovementCommand;
		}
		[MemberNotNull("duplicateMovementCommand")]
		set
		{
			if (!EqualityComparer<ICommand>.Default.Equals(duplicateMovementCommand, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.DuplicateMovementCommand);
				duplicateMovementCommand = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.DuplicateMovementCommand);
			}
		}
	}
}
