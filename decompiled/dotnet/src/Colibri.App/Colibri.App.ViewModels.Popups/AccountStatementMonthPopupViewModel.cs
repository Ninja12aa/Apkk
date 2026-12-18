using System;
using System.CodeDom.Compiler;
using System.Collections.Generic;
using System.Collections.ObjectModel;
using System.Diagnostics.CodeAnalysis;
using System.IO;
using System.Linq;
using System.Threading.Tasks;
using Colibri.App.AppServices.Contracts;
using Colibri.App.Helpers;
using Colibri.App.Models.Home;
using Colibri.App.Models.Popups;
using Colibri.App.Services.Contracts;
using Colibri.Models.Requests;
using Colibri.Models.Responses;
using CommunityToolkit.Mvvm.ComponentModel;
using CommunityToolkit.Mvvm.ComponentModel.__Internals;
using CommunityToolkit.Mvvm.Input;
using Microsoft.Maui.ApplicationModel;
using Microsoft.Maui.Devices;
using Microsoft.Maui.Storage;

namespace Colibri.App.ViewModels.Popups;

public class AccountStatementMonthPopupViewModel : BaseViewModel
{
	private readonly IAccountStatementService _accountStatementService = ServiceLocator.GetService<IAccountStatementService>();

	private readonly IShareService _shareService = ServiceLocator.GetService<IShareService>();

	private Account _account;

	[ObservableProperty]
	private string title;

	[ObservableProperty]
	private string continueText;

	[ObservableProperty]
	private string cancelText;

	[ObservableProperty]
	private ObservableCollection<AccountStatementMonthOption> options = new ObservableCollection<AccountStatementMonthOption>();

	[ObservableProperty]
	private AccountStatementMonthOption selectedOption;

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.RelayCommandGenerator", "8.4.0.0")]
	private RelayCommand<AccountStatementMonthOption>? selectOptionCommand;

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.RelayCommandGenerator", "8.4.0.0")]
	private AsyncRelayCommand? continueCommand;

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.RelayCommandGenerator", "8.4.0.0")]
	private AsyncRelayCommand? cancelCommand;

	public Func<AccountStatementMonthOption, Task> OnContinue { get; set; }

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
	public string ContinueText
	{
		get
		{
			return continueText;
		}
		[MemberNotNull("continueText")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(continueText, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.ContinueText);
				continueText = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.ContinueText);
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
	public ObservableCollection<AccountStatementMonthOption> Options
	{
		get
		{
			return options;
		}
		[MemberNotNull("options")]
		set
		{
			if (!EqualityComparer<ObservableCollection<AccountStatementMonthOption>>.Default.Equals(options, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.Options);
				options = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.Options);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public AccountStatementMonthOption SelectedOption
	{
		get
		{
			return selectedOption;
		}
		[MemberNotNull("selectedOption")]
		set
		{
			if (!EqualityComparer<AccountStatementMonthOption>.Default.Equals(selectedOption, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.SelectedOption);
				selectedOption = value;
				OnSelectedOptionChanged(value);
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.SelectedOption);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.RelayCommandGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public IRelayCommand<AccountStatementMonthOption> SelectOptionCommand => selectOptionCommand ?? (selectOptionCommand = new RelayCommand<AccountStatementMonthOption>(SelectOption));

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.RelayCommandGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public IAsyncRelayCommand ContinueCommand => continueCommand ?? (continueCommand = new AsyncRelayCommand(ContinueAsync, CanContinue));

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.RelayCommandGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public IAsyncRelayCommand CancelCommand => cancelCommand ?? (cancelCommand = new AsyncRelayCommand(CancelAsync));

	public void Configure()
	{
		Title = TextResourceProvider.GetCopy("AITSA");
		ContinueText = TextResourceProvider.GetCopy("BNTC");
		CancelText = TextResourceProvider.GetCopy("BNTCL");
	}

	public async Task LoadInitialDataAsync(Account account)
	{
		_account = account;
		if (_account == null || string.IsNullOrWhiteSpace(_account.AccountNumber))
		{
			await _alertService.ShowToastAsync(TextResourceProvider.GetCopy("MGTETL"));
			if (OnCancel != null)
			{
				await OnCancel();
			}
			return;
		}
		try
		{
			_loadingService.ShowLoading();
			List<AccountStatementMonthOption> list = BuildMonthOptions((await _accountStatementService.GetAvailableDatesAsync(new GetAccountStatementDatesRequest
			{
				AccountNumber = _account.AccountNumber
			}))?.Data?.AvailableCutoffs);
			if (list.Count == 0)
			{
				await _alertService.ShowToastAsync(TextResourceProvider.GetCopy("MGTNAFM"));
				if (OnCancel != null)
				{
					await OnCancel();
				}
				return;
			}
			Options = new ObservableCollection<AccountStatementMonthOption>(list);
			SelectedOption = Options.FirstOrDefault((AccountStatementMonthOption x) => x.IsSelected);
			OnPropertyChanged("Options");
			OnPropertyChanged("SelectedOption");
		}
		catch (Exception exception)
		{
			_logService.LogError("LoadInitialDataAsync", exception);
			await _alertService.ShowToastAsync(TextResourceProvider.GetCopy("MGTETL"));
			if (OnCancel != null)
			{
				await OnCancel();
			}
		}
		finally
		{
			_loadingService.HideLoading();
		}
	}

	[RelayCommand]
	private void SelectOption(AccountStatementMonthOption option)
	{
		if (option == null)
		{
			return;
		}
		foreach (AccountStatementMonthOption option2 in Options)
		{
			option2.IsSelected = option2 == option;
		}
		SelectedOption = option;
	}

	[RelayCommand(CanExecute = "CanContinue")]
	private async Task ContinueAsync()
	{
		if (SelectedOption == null || _account == null)
		{
			return;
		}
		try
		{
			_loadingService.ShowLoading();
			string base64Pdf = (await _accountStatementService.GetAccountStatementAsync(new GetAccountStatementRequest
			{
				AccountNumber = _account.AccountNumber,
				Month = SelectedOption.Month,
				Year = SelectedOption.Year
			}))?.Data?.Pdf;
			if (!TryGetPdfBytes(base64Pdf, out var pdfBytes))
			{
				await _alertService.ShowToastAsync(TextResourceProvider.GetCopy("MGTNAFM"));
				return;
			}
			string fileName = $"EstadoCuenta_{_account.AccountNumber}_{SelectedOption.Year}{SelectedOption.Month}.pdf";
			string filePath = Path.Combine(FileSystem.AppDataDirectory, fileName);
			await File.WriteAllBytesAsync(filePath, pdfBytes);
			await OpenStatementFileAsync(fileName, filePath);
			if (OnContinue != null)
			{
				await OnContinue(SelectedOption);
			}
		}
		catch (Exception exception)
		{
			_logService.LogError("ContinueAsync", exception);
			await _alertService.ShowToastAsync(TextResourceProvider.GetCopy("MGTETL"));
		}
		finally
		{
			_loadingService.HideLoading();
		}
	}

	[RelayCommand]
	private async Task CancelAsync()
	{
		if (OnCancel != null)
		{
			await OnCancel();
		}
	}

	private bool CanContinue()
	{
		return SelectedOption != null;
	}

	private static List<AccountStatementMonthOption> BuildMonthOptions(IEnumerable<AccountStatementCutoff> availableCutoffs)
	{
		List<AccountStatementMonthOption> list = availableCutoffs?.Where((AccountStatementCutoff x) => x?.LastSettlementDate.HasValue ?? false)?.Select((AccountStatementCutoff x) => new AccountStatementMonthOption
		{
			DisplayText = (x.PeriodFormat ?? string.Empty),
			Month = x.LastSettlementDate.Value.Month.ToString("00"),
			Year = x.LastSettlementDate.Value.Year.ToString(),
			IsSelected = false
		})?.ToList() ?? new List<AccountStatementMonthOption>();
		if (list.Count > 0)
		{
			list[0].IsSelected = true;
		}
		return list;
	}

	private static bool TryGetPdfBytes(string base64Pdf, out byte[] pdfBytes)
	{
		pdfBytes = Array.Empty<byte>();
		if (string.IsNullOrWhiteSpace(base64Pdf))
		{
			return false;
		}
		string text = base64Pdf;
		int num = text.IndexOf(',');
		if (num >= 0 && num < text.Length - 1)
		{
			text = text.Substring(num + 1);
		}
		try
		{
			pdfBytes = Convert.FromBase64String(text);
			return pdfBytes.Length != 0;
		}
		catch (FormatException)
		{
			return false;
		}
	}

	private async Task OpenStatementFileAsync(string fileName, string filePath)
	{
		if (DeviceInfo.Current.Platform == DevicePlatform.iOS)
		{
			await _shareService.ShareFileAsync(fileName, filePath);
			return;
		}
		await Launcher.Default.OpenAsync(new OpenFileRequest
		{
			File = new ReadOnlyFile(filePath)
		});
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	private void OnSelectedOptionChanged(AccountStatementMonthOption value)
	{
		ContinueCommand.NotifyCanExecuteChanged();
	}
}
