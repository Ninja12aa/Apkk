using System;
using System.CodeDom.Compiler;
using System.Collections.Generic;
using System.ComponentModel;
using System.Diagnostics.CodeAnalysis;
using System.Runtime.CompilerServices;
using System.Threading.Tasks;
using System.Windows.Input;
using Colibri.App.AppServices.Contracts;
using Colibri.App.AppServices.Managers;
using Colibri.App.Controls.Alert;
using Colibri.App.Data;
using Colibri.App.Helpers;
using Colibri.App.Models;
using Colibri.App.Models.Controls;
using Colibri.App.Models.Enums;
using Colibri.App.Models.Home;
using Colibri.App.Services.Contracts;
using Colibri.Models.Enums;
using CommunityToolkit.Maui.Extensions;
using CommunityToolkit.Mvvm.ComponentModel;
using CommunityToolkit.Mvvm.ComponentModel.__Internals;
using CommunityToolkit.Mvvm.Input;
using Microsoft.Extensions.Configuration;
using Microsoft.Maui.ApplicationModel;
using Microsoft.Maui.Controls;
using Microsoft.Maui.Graphics;

namespace Colibri.App.ViewModels;

public class BaseViewModel : ObservableObject, INotifyPropertyChanged
{
	protected ILogService _logService = ServiceLocator.GetService<ILogService>();

	protected IAnalyticsService _analyticsService = ServiceLocator.GetService<IAnalyticsService>();

	protected ILoadingService _loadingService = ServiceLocator.GetService<ILoadingService>();

	protected IAlertService _alertService = ServiceLocator.GetService<IAlertService>();

	protected IBrowserService _browserService = ServiceLocator.GetService<IBrowserService>();

	protected IAccountLogicService _accountLogicServices;

	protected ICardLogicService _cardLogicService;

	protected IMovementLogicService _movementsLogicServices;

	protected ISecureStorageService _secureStorage;

	protected ISignalRService _signalRService;

	protected IAppSettingsService _appSettingsService;

	protected LocalDbService _localDB = ServiceLocator.GetService<LocalDbService>();

	protected IConfiguration _configuration = ServiceLocator.GetService<IConfiguration>();

	protected ThemeManager _themeManager = ServiceLocator.GetService<ThemeManager>();

	protected IActionsService _actionsService = ServiceLocator.GetService<IActionsService>();

	protected IClarificationService _clarificationService;

	protected ISettingsService _settings;

	protected IConnectivityService _connectivityService;

	public const string DisplayMsgTitle = "Error";

	public const string DisplayMsgOk = "Aceptar";

	[ObservableProperty]
	private string versionApp;

	private string _environment;

	private bool _canExecuteCommand = true;

	private Color _isBusyColor = Color.FromRgb(144, 33, 49);

	private bool _isBusy;

	private double _isBusyOpacity;

	[ObservableProperty]
	private string imageCardHome;

	[ObservableProperty]
	private string imageLogo;

	[ObservableProperty]
	private string iconRowLeft;

	[ObservableProperty]
	private Account currentAccount;

	public INavigation Navigation { get; set; }

	public AppIdentifier IdApp { get; set; }

	public string Environment
	{
		get
		{
			return _environment;
		}
		set
		{
			_environment = value;
			OnPropertyChanged("Environment");
		}
	}

	public bool CanExecuteCommand
	{
		get
		{
			return _canExecuteCommand;
		}
		set
		{
			_canExecuteCommand = value;
			OnPropertyChanged("CanExecuteCommand");
		}
	}

	public Color IsBusyColor
	{
		get
		{
			return _isBusyColor;
		}
		set
		{
			_isBusyColor = value;
			OnPropertyChanged("IsBusyColor");
		}
	}

	public bool IsBusy
	{
		get
		{
			return _isBusy;
		}
		set
		{
			_isBusy = value;
			OnPropertyChanged("IsBusy");
		}
	}

	public double IsBusyOpacity
	{
		get
		{
			return _isBusyOpacity;
		}
		set
		{
			_isBusyOpacity = value;
			OnPropertyChanged("IsBusyOpacity");
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public string VersionApp
	{
		get
		{
			return versionApp;
		}
		[MemberNotNull("versionApp")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(versionApp, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.VersionApp);
				versionApp = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.VersionApp);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public string ImageCardHome
	{
		get
		{
			return imageCardHome;
		}
		[MemberNotNull("imageCardHome")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(imageCardHome, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.ImageCardHome);
				imageCardHome = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.ImageCardHome);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public string ImageLogo
	{
		get
		{
			return imageLogo;
		}
		[MemberNotNull("imageLogo")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(imageLogo, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.ImageLogo);
				imageLogo = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.ImageLogo);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public string IconRowLeft
	{
		get
		{
			return iconRowLeft;
		}
		[MemberNotNull("iconRowLeft")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(iconRowLeft, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.IconRowLeft);
				iconRowLeft = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.IconRowLeft);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public Account CurrentAccount
	{
		get
		{
			return currentAccount;
		}
		[MemberNotNull("currentAccount")]
		set
		{
			if (!EqualityComparer<Account>.Default.Equals(currentAccount, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.CurrentAccount);
				currentAccount = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.CurrentAccount);
			}
		}
	}

	public new event PropertyChangedEventHandler PropertyChanged;

	protected new void OnPropertyChanged([CallerMemberName] string propertyName = "")
	{
		if (PropertyChanged != null)
		{
			PropertyChanged?.Invoke(this, new PropertyChangedEventArgs(propertyName));
		}
	}

	public BaseViewModel()
	{
		_themeManager.SelectedThemeChanged += OnThemeChanged;
		SetImageProperty((!(_themeManager.SelectedTheme == "Dark")) ? AppTheme.Light : AppTheme.Dark);
		iconRowLeft = "icon_row_left";
		Enum.TryParse<AppIdentifier>(_configuration["ColibriConfig:IdApp"], out var result);
		IdApp = result;
		GetAppVersion();
	}

	public static async Task OnBackPagePressedCommandAsync()
	{
		Page page = Shell.Current.Navigation.NavigationStack[Shell.Current.Navigation.NavigationStack.Count - 1];
		if (page != null)
		{
			await page.Navigation.PopAsync();
		}
	}

	public static async Task GoBackLoginPageAsync()
	{
		await ((App)Application.Current).ShowLoginPageAsync();
	}

	public void ChangeCanExecuteCommand(bool canExecute, ICommand command)
	{
		CanExecuteCommand = canExecute;
		((Command)command).ChangeCanExecute();
	}

	public void ChangeCanExecuteCommand(bool canExecute, IRelayCommand command)
	{
		CanExecuteCommand = canExecute;
		((RelayCommand)command).NotifyCanExecuteChanged();
	}

	public void ChangeCanExecuteCommand(bool canExecute, IAsyncRelayCommand command)
	{
		CanExecuteCommand = canExecute;
		((AsyncRelayCommand)command).NotifyCanExecuteChanged();
	}

	public ICommand AttachCommandActionAsync()
	{
		return new Command(async (object e) =>
		{
			if (IsBusy)
			{
				return;
			}
			try
			{
				IsBusy = true;
				ChangeCanExecuteCommand(canExecute: false, AttachCommandActionAsync());
				_loadingService.ShowLoading();
				ActionItem actionItem = (ActionItem)e;
				switch (actionItem.Id)
				{
				case 1:
					await _actionsService.GoToMovementsAsync(CurrentAccount);
					break;
				case 3:
					await _actionsService.GoToChangeNIPAsync(CurrentAccount);
					break;
				case 5:
					await _actionsService.GoToTransferC2CAsync(CurrentAccount);
					break;
				case 6:
					await _alertService.ShowAlertAsync(TextResourceProvider.GetCopy("MGTW"), TextResourceProvider.GetCopy("FTTNA"), TextResourceProvider.GetCopy("BNTA"), null);
					break;
				case 7:
					await _actionsService.GoReplacementDueToTheftOrLossAsync(CurrentAccount);
					break;
				case 8:
					await _actionsService.GoRequestFundsAsync(CurrentAccount);
					break;
				case 9:
					await _actionsService.GoToControlsAsync(CurrentAccount);
					break;
				case 10:
					await _actionsService.GoToAffiliatedBusinessesAsync(CurrentAccount);
					break;
				case 11:
					await _actionsService.GoToFaqsAsync(CurrentAccount);
					break;
				case 12:
					await _actionsService.GoToShowPinOfflineAsync(CurrentAccount);
					break;
				case 13:
					await _actionsService.GoToAccountStatementAsync(CurrentAccount);
					break;
				case 2:
				case 4:
					break;
				}
			}
			catch (Exception exception)
			{
				_logService.LogError("AttachCommandActionAsync", exception);
			}
			finally
			{
				_loadingService.HideLoading();
				ChangeCanExecuteCommand(canExecute: true, AttachCommandActionAsync());
				IsBusy = false;
			}
		}, (object e) => CanExecuteCommand && !IsBusy);
	}

	public static async Task ShowAlertAsync(string message, string iconName)
	{
		string icon = FontAwesomeIcons.GetIcon(iconName);
		AlertPopup alertPopup = new AlertPopup(message, icon);
		await Shell.Current.ShowPopupAsync(alertPopup);
	}

	public async Task RecoverPasswordAsync()
	{
		try
		{
			string settingApp = _localDB.GetSettingApp(GetAppSettings.RecoverPassword.ToString());
			if (!string.IsNullOrEmpty(settingApp))
			{
				await _browserService.OpenUrlInExternalBrowserAsync(settingApp);
			}
		}
		catch (Exception exception)
		{
			_logService.LogError("RecoverPasswordAsync", exception);
		}
	}

	private void OnThemeChanged(string themeName)
	{
		AppTheme imageProperty = ((!(themeName == "Dark")) ? AppTheme.Light : AppTheme.Dark);
		SetImageProperty(imageProperty);
	}

	private void SetImageProperty(AppTheme theme)
	{
		ImageLogo = ((theme == AppTheme.Dark) ? "logodark" : "logo");
		OnPropertyChanged("ImageLogo");
	}

	private void GetAppVersion()
	{
		string text = _configuration["ColibriConfig:Environment"];
		VersionApp = (string.IsNullOrEmpty(text) ? (AppInfo.Current.VersionString ?? "") : $"{TextResourceProvider.GetCopy("LBL_LG_VERSION")} {AppInfo.Current.VersionString} ({text})");
	}

	protected void GetMovementsOption(List<ActionItem> options, bool isVisible = true, bool isEnabled = true)
	{
		if (isVisible | isEnabled)
		{
			options.Add(new ActionItem
			{
				Id = 1,
				Text = TextResourceProvider.GetCopy("AITVM"),
				Detail = TextResourceProvider.GetCopy("AISVM"),
				ImageLeft = "ArrowRightLeftFill",
				ImageRight = "ChevronRight",
				Command = AttachCommandActionAsync(),
				IsVisible = isVisible,
				IsEnabled = isEnabled,
				CommandRight = AttachCommandActionAsync()
			});
		}
	}

	protected void GetChangeNipOption(List<ActionItem> options, bool isVisible = true, bool isEnabled = true)
	{
		if (isVisible | isEnabled)
		{
			options.Add(new ActionItem
			{
				Id = 3,
				Text = TextResourceProvider.GetCopy("AITCN"),
				Detail = TextResourceProvider.GetCopy("AISCN"),
				ImageLeft = "UnlockKeyhole",
				ImageRight = "ChevronRight",
				Command = AttachCommandActionAsync(),
				IsVisible = isVisible,
				IsEnabled = isEnabled,
				CommandRight = AttachCommandActionAsync()
			});
		}
	}

	protected void GetTransferC2COption(List<ActionItem> options, bool isVisible = true, bool isEnabled = true)
	{
		if (isVisible | isEnabled)
		{
			options.Add(new ActionItem
			{
				Id = 5,
				Text = TextResourceProvider.GetCopy("AITT"),
				Detail = TextResourceProvider.GetCopy("AITTD"),
				ImageLeft = "MoneyBillTransferFill",
				ImageRight = "ChevronRight",
				Command = AttachCommandActionAsync(),
				IsVisible = isVisible,
				IsEnabled = isEnabled,
				CommandRight = AttachCommandActionAsync()
			});
		}
	}

	protected void GetStatementAccountOption(List<ActionItem> options, bool isVisible = true, bool isEnabled = true)
	{
		if (isVisible | isEnabled)
		{
			options.Add(new ActionItem
			{
				Id = 6,
				Text = TextResourceProvider.GetCopy("AITSA"),
				Detail = TextResourceProvider.GetCopy("AISSA"),
				ImageLeft = "FileInvoiceFill",
				ImageRight = "ChevronRight",
				Command = AttachCommandActionAsync(),
				IsVisible = isVisible,
				IsEnabled = isEnabled,
				CommandRight = AttachCommandActionAsync()
			});
		}
	}

	protected void GetReplacementDueToTheftOrLoss(List<ActionItem> options, bool isVisible = true, bool isEnabled = true)
	{
		if (isVisible | isEnabled)
		{
			options.Add(new ActionItem
			{
				Id = 7,
				Text = TextResourceProvider.GetCopy("AITRT"),
				Detail = TextResourceProvider.GetCopy("AISRT"),
				ImageLeft = "CreditCard",
				FontFamilyLeft = "FARegular",
				ImageRight = "ChevronRight",
				Command = AttachCommandActionAsync(),
				IsVisible = isVisible,
				IsEnabled = isEnabled,
				CommandRight = AttachCommandActionAsync()
			});
		}
	}

	protected void GetRequestFunds(List<ActionItem> options, bool isVisible = true, bool isEnabled = true)
	{
		string text = _configuration["ColibriConfig:IdApp"];
		if ((isVisible | isEnabled) && text == "2")
		{
			options.Add(new ActionItem
			{
				Id = 8,
				Text = TextResourceProvider.GetCopy("LBTRF"),
				Detail = TextResourceProvider.GetCopy("AISRF"),
				ImageLeft = "HandHoldingDollar",
				FontFamilyLeft = "FASolid",
				ImageRight = "ChevronRight",
				Command = AttachCommandActionAsync(),
				IsVisible = isVisible,
				IsEnabled = isEnabled,
				CommandRight = AttachCommandActionAsync()
			});
		}
	}

	protected void GetControlsOption(List<ActionItem> options, bool isVisible = true, bool isEnabled = true)
	{
		string text = _configuration["ColibriConfig:IdApp"];
		if ((isVisible | isEnabled) && text == "2")
		{
			options.Add(new ActionItem
			{
				Id = 9,
				Text = TextResourceProvider.GetCopy("LBL_TM_CTRLS"),
				Detail = TextResourceProvider.GetCopy("LBL_STM_CTRLS"),
				ImageLeft = "Sliders",
				FontFamilyLeft = "FASolid",
				ImageRight = "ChevronRight",
				Command = AttachCommandActionAsync(),
				IsVisible = isVisible,
				IsEnabled = isEnabled,
				CommandRight = AttachCommandActionAsync()
			});
		}
	}

	protected void GetAffiliatedBusinessesOption(List<ActionItem> options, bool isVisible = true, bool isEnabled = true)
	{
		string text = _configuration["ColibriConfig:IdApp"];
		if ((isVisible | isEnabled) && text == "2")
		{
			options.Add(new ActionItem
			{
				Id = 10,
				Text = TextResourceProvider.GetCopy("LBL_TM_AFFILIATED_BUSINESSES"),
				Detail = TextResourceProvider.GetCopy("LBL_STM_AFFILIATED_BUSINESSES"),
				ImageLeft = "store",
				FontFamilyLeft = "FASolid",
				ImageRight = "ChevronRight",
				Command = AttachCommandActionAsync(),
				IsVisible = isVisible,
				IsEnabled = isEnabled,
				CommandRight = AttachCommandActionAsync()
			});
		}
	}

	protected void GetFaqsOption(List<ActionItem> options, bool isVisible = true, bool isEnabled = true)
	{
		string text = _configuration["ColibriConfig:IdApp"];
		if ((isVisible | isEnabled) && text == "2")
		{
			options.Add(new ActionItem
			{
				Id = 11,
				Text = TextResourceProvider.GetCopy("LBL_TM_FAQS"),
				Detail = TextResourceProvider.GetCopy("LBL_STM_FAQS"),
				ImageLeft = "QuestionCircle",
				FontFamilyLeft = "FASolid",
				ImageRight = "ChevronRight",
				Command = AttachCommandActionAsync(),
				IsVisible = isVisible,
				IsEnabled = isEnabled,
				CommandRight = AttachCommandActionAsync()
			});
		}
	}

	protected void GetShowPinOfflineOption(List<ActionItem> options, bool isVisible = true, bool isEnabled = true)
	{
		if (isVisible | isEnabled)
		{
			options.Add(new ActionItem
			{
				Id = 12,
				Text = TextResourceProvider.GetCopy("AITSP"),
				Detail = TextResourceProvider.GetCopy("AISSP"),
				ImageLeft = "UnlockKeyhole",
				ImageRight = "ChevronRight",
				Command = AttachCommandActionAsync(),
				IsVisible = isVisible,
				IsEnabled = isEnabled,
				CommandRight = AttachCommandActionAsync()
			});
		}
	}

	protected void GetAccountStatementOption(List<ActionItem> options, bool isVisible = true, bool isEnabled = true)
	{
		if (isVisible | isEnabled)
		{
			options.Add(new ActionItem
			{
				Id = 13,
				Text = TextResourceProvider.GetCopy("LBL_TM_ACCOUNT_STATEMENT"),
				Detail = TextResourceProvider.GetCopy("LBL_STM_ACCOUNT_STATEMENT"),
				ImageLeft = "FileLines",
				FontFamilyLeft = "FASolid",
				ImageRight = "ChevronRight",
				Command = AttachCommandActionAsync(),
				IsVisible = isVisible,
				IsEnabled = isEnabled,
				CommandRight = AttachCommandActionAsync()
			});
		}
	}
}
