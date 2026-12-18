using System.CodeDom.Compiler;
using System.Collections.Generic;
using System.Diagnostics.CodeAnalysis;
using System.Windows.Input;
using CommunityToolkit.Mvvm.ComponentModel;
using CommunityToolkit.Mvvm.ComponentModel.__Internals;

namespace Colibri.App.Models.Controls;

public class ActionItem : ObservableObject
{
	[ObservableProperty]
	private int id;

	[ObservableProperty]
	private string text;

	[ObservableProperty]
	private string detail;

	[ObservableProperty]
	private ICommand command;

	[ObservableProperty]
	private bool isVisible;

	[ObservableProperty]
	private bool isEnabled;

	[ObservableProperty]
	private string imageLeft;

	[ObservableProperty]
	private string fontFamilyLeft = "FASolid";

	[ObservableProperty]
	private ICommand commandLeft;

	[ObservableProperty]
	private string imageRight;

	[ObservableProperty]
	private ICommand commandRight;

	public object Data { get; set; }

	public int CustomDataTemplate { get; set; }

	public BadgeItem Badge { get; set; }

	public RadioButtonItem RadioBtnItem { get; set; }

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public int Id
	{
		get
		{
			return id;
		}
		set
		{
			if (!EqualityComparer<int>.Default.Equals(id, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.Id);
				id = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.Id);
			}
		}
	}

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
	public string Detail
	{
		get
		{
			return detail;
		}
		[MemberNotNull("detail")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(detail, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.Detail);
				detail = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.Detail);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public ICommand Command
	{
		get
		{
			return command;
		}
		[MemberNotNull("command")]
		set
		{
			if (!EqualityComparer<ICommand>.Default.Equals(command, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.Command);
				command = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.Command);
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

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public bool IsEnabled
	{
		get
		{
			return isEnabled;
		}
		set
		{
			if (!EqualityComparer<bool>.Default.Equals(isEnabled, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.IsEnabled);
				isEnabled = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.IsEnabled);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public string ImageLeft
	{
		get
		{
			return imageLeft;
		}
		[MemberNotNull("imageLeft")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(imageLeft, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.ImageLeft);
				imageLeft = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.ImageLeft);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public string FontFamilyLeft
	{
		get
		{
			return fontFamilyLeft;
		}
		[MemberNotNull("fontFamilyLeft")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(fontFamilyLeft, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.FontFamilyLeft);
				fontFamilyLeft = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.FontFamilyLeft);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public ICommand CommandLeft
	{
		get
		{
			return commandLeft;
		}
		[MemberNotNull("commandLeft")]
		set
		{
			if (!EqualityComparer<ICommand>.Default.Equals(commandLeft, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.CommandLeft);
				commandLeft = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.CommandLeft);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public string ImageRight
	{
		get
		{
			return imageRight;
		}
		[MemberNotNull("imageRight")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(imageRight, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.ImageRight);
				imageRight = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.ImageRight);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public ICommand CommandRight
	{
		get
		{
			return commandRight;
		}
		[MemberNotNull("commandRight")]
		set
		{
			if (!EqualityComparer<ICommand>.Default.Equals(commandRight, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.CommandRight);
				commandRight = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.CommandRight);
			}
		}
	}
}
