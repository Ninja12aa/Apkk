using System;
using System.CodeDom.Compiler;
using System.Collections.Generic;
using System.Diagnostics.CodeAnalysis;
using System.Threading.Tasks;
using Colibri.App.Models.Popups;
using CommunityToolkit.Mvvm.ComponentModel;
using CommunityToolkit.Mvvm.ComponentModel.__Internals;
using CommunityToolkit.Mvvm.Input;

namespace Colibri.App.ViewModels.Popups;

public class AlertPopupViewModel : BaseViewModel
{
	private readonly AlertPopupConfig _config;

	[ObservableProperty]
	private string icon;

	[ObservableProperty]
	private string title;

	[ObservableProperty]
	private string message;

	[ObservableProperty]
	private string actionText;

	[ObservableProperty]
	private string cancelText;

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.RelayCommandGenerator", "8.4.0.0")]
	private AsyncRelayCommand? actionCommandCommand;

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.RelayCommandGenerator", "8.4.0.0")]
	private AsyncRelayCommand? cancelCommandCommand;

	public bool HasIcon => !string.IsNullOrWhiteSpace(Icon);

	public bool HasTitle => !string.IsNullOrWhiteSpace(Title);

	public bool HasMessage => !string.IsNullOrWhiteSpace(Message);

	public bool HasCancelButton => _config?.HasCancelButton ?? false;

	public Func<Task> OnActionAsync { get; set; }

	public Func<Task> OnCancelAsync { get; set; }

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public string Icon
	{
		get
		{
			return icon;
		}
		[MemberNotNull("icon")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(icon, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.Icon);
				icon = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.Icon);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public string Title
	{
		get
		{
			return title;
		}
		[MemberNotNull("title")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(title, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.Title);
				title = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.Title);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public string Message
	{
		get
		{
			return message;
		}
		[MemberNotNull("message")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(message, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.Message);
				message = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.Message);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public string ActionText
	{
		get
		{
			return actionText;
		}
		[MemberNotNull("actionText")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(actionText, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.ActionText);
				actionText = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.ActionText);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public string CancelText
	{
		get
		{
			return cancelText;
		}
		[MemberNotNull("cancelText")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(cancelText, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.CancelText);
				cancelText = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.CancelText);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.RelayCommandGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public IAsyncRelayCommand ActionCommandCommand => actionCommandCommand ?? (actionCommandCommand = new AsyncRelayCommand(ActionCommand));

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.RelayCommandGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public IAsyncRelayCommand CancelCommandCommand => cancelCommandCommand ?? (cancelCommandCommand = new AsyncRelayCommand(CancelCommand));

	[RelayCommand]
	public async Task ActionCommand()
	{
		if (OnActionAsync != null)
		{
			await OnActionAsync();
		}
	}

	[RelayCommand]
	public async Task CancelCommand()
	{
		if (OnCancelAsync != null)
		{
			await OnCancelAsync();
		}
	}

	public AlertPopupViewModel(AlertPopupConfig config)
	{
		_config = config ?? throw new ArgumentNullException("config");
		Icon = config.Icon;
		Title = config.Title;
		Message = config.Message;
		ActionText = config.ActionText;
		CancelText = config.CancelText;
	}
}
