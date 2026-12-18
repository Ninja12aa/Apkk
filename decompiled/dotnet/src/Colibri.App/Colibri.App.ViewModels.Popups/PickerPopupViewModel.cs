using System;
using System.CodeDom.Compiler;
using System.Collections.Generic;
using System.Diagnostics.CodeAnalysis;
using System.Threading.Tasks;
using Colibri.App.Helpers;
using Colibri.App.Models.Controls;
using CommunityToolkit.Mvvm.ComponentModel;
using CommunityToolkit.Mvvm.ComponentModel.__Internals;
using CommunityToolkit.Mvvm.Input;

namespace Colibri.App.ViewModels.Popups;

public class PickerPopupViewModel : BaseViewModel
{
	[ObservableProperty]
	private string title;

	[ObservableProperty]
	private string cancelText;

	[ObservableProperty]
	private List<PickerItem> options;

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.RelayCommandGenerator", "8.4.0.0")]
	private AsyncRelayCommand<PickerItem>? selectOptionCommand;

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.RelayCommandGenerator", "8.4.0.0")]
	private AsyncRelayCommand? cancelCommand;

	public bool HasTitle => !string.IsNullOrWhiteSpace(Title);

	public Func<PickerItem, Task> OnOptionSelected { get; set; }

	public Func<Task> OnCancel { get; set; }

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

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public List<PickerItem> Options
	{
		get
		{
			return options;
		}
		[MemberNotNull("options")]
		set
		{
			if (!EqualityComparer<List<PickerItem>>.Default.Equals(options, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.Options);
				options = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.Options);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.RelayCommandGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public IAsyncRelayCommand<PickerItem> SelectOptionCommand => selectOptionCommand ?? (selectOptionCommand = new AsyncRelayCommand<PickerItem>(SelectOptionAsync));

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.RelayCommandGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public IAsyncRelayCommand CancelCommand => cancelCommand ?? (cancelCommand = new AsyncRelayCommand(CancelAsync));

	public PickerPopupViewModel(string title, List<PickerItem> options, string cancelText)
	{
		Title = title;
		Options = options ?? new List<PickerItem>();
		CancelText = (string.IsNullOrWhiteSpace(cancelText) ? (TextResourceProvider.GetCopy("BNTCL") ?? "Cancelar") : cancelText);
	}

	[RelayCommand]
	public async Task SelectOptionAsync(PickerItem item)
	{
		if (OnOptionSelected != null)
		{
			await OnOptionSelected(item);
		}
	}

	[RelayCommand]
	public async Task CancelAsync()
	{
		if (OnCancel != null)
		{
			await OnCancel();
		}
	}
}
