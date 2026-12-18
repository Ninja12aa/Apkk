using System.CodeDom.Compiler;
using System.Collections.Generic;
using System.Diagnostics.CodeAnalysis;
using System.Threading.Tasks;
using Colibri.App.AppServices.Managers;
using Colibri.App.Data;
using Colibri.App.Helpers;
using Colibri.Models.Enums;
using CommunityToolkit.Mvvm.ComponentModel;
using CommunityToolkit.Mvvm.ComponentModel.__Internals;
using CommunityToolkit.Mvvm.Input;
using Microsoft.Maui.Storage;

namespace Colibri.App.ViewModels.Home.Menu;

public class MyProfilePageViewModel : BaseViewModel
{
	[ObservableProperty]
	private string userName;

	[ObservableProperty]
	private string email;

	[ObservableProperty]
	private string emailMasked;

	[ObservableProperty]
	private string phone;

	[ObservableProperty]
	private string phoneMasked;

	private bool _activeUpdatePhoneIcon;

	private bool _activeUpdateEmailIcon;

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.RelayCommandGenerator", "8.4.0.0")]
	private AsyncRelayCommand? closeSessionCommand;

	public bool ActiveUpdatePhoneIcon
	{
		get
		{
			return _activeUpdatePhoneIcon;
		}
		set
		{
			_activeUpdatePhoneIcon = value;
			OnPropertyChanged("ActiveUpdatePhoneIcon");
		}
	}

	public bool ActiveUpdateEmailIcon
	{
		get
		{
			return _activeUpdateEmailIcon;
		}
		set
		{
			_activeUpdateEmailIcon = value;
			OnPropertyChanged("ActiveUpdateEmailIcon");
		}
	}

	public IAsyncRelayCommand UpdateEmailCommand => new AsyncRelayCommand(async () =>
	{
		ChangeCanExecuteCommand(canExecute: false, UpdateEmailCommand);
		if (ActiveUpdateEmailIcon)
		{
			await RedirectPortalWebAsync();
		}
		ChangeCanExecuteCommand(canExecute: true, UpdateEmailCommand);
	}, () => CanExecuteCommand);

	public IAsyncRelayCommand UpdatePhoneCommand => new AsyncRelayCommand(async () =>
	{
		ChangeCanExecuteCommand(canExecute: false, UpdatePhoneCommand);
		if (ActiveUpdatePhoneIcon)
		{
			await RedirectPortalWebAsync();
		}
		ChangeCanExecuteCommand(canExecute: true, UpdatePhoneCommand);
	}, () => CanExecuteCommand);

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public string UserName
	{
		get
		{
			return userName;
		}
		[MemberNotNull("userName")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(userName, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.UserName);
				userName = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.UserName);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public string Email
	{
		get
		{
			return email;
		}
		[MemberNotNull("email")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(email, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.Email);
				email = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.Email);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public string EmailMasked
	{
		get
		{
			return emailMasked;
		}
		[MemberNotNull("emailMasked")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(emailMasked, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.EmailMasked);
				emailMasked = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.EmailMasked);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public string Phone
	{
		get
		{
			return phone;
		}
		[MemberNotNull("phone")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(phone, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.Phone);
				phone = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.Phone);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public string PhoneMasked
	{
		get
		{
			return phoneMasked;
		}
		[MemberNotNull("phoneMasked")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(phoneMasked, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.PhoneMasked);
				phoneMasked = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.PhoneMasked);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.RelayCommandGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public IAsyncRelayCommand CloseSessionCommand => closeSessionCommand ?? (closeSessionCommand = new AsyncRelayCommand(CloseSessionAsync));

	public MyProfilePageViewModel(LocalDbService localDB)
	{
		_localDB = localDB;
		LoadInitialDataAsync();
	}

	private async Task LoadInitialDataAsync()
	{
		UserName = await SecureStorage.Default.GetAsync("UserNameKey");
		Email = await SecureStorage.Default.GetAsync("EmailKey");
		EmailMasked = EmailValidator.MaskEmail(Email);
		Phone = await SecureStorage.Default.GetAsync("PhoneNumberKey");
		PhoneMasked = PhoneFormatter.MaskPhone(Phone);
		string settingApp = _localDB.GetSettingApp(GetAppSettings.FFUpdateEmailOn.ToString());
		bool.TryParse(settingApp, out var result);
		string settingApp2 = _localDB.GetSettingApp(GetAppSettings.FFUpdatePhoneOn.ToString());
		bool.TryParse(settingApp2, out var result2);
		ActiveUpdateEmailIcon = result;
		ActiveUpdatePhoneIcon = result2;
		OnPropertyChanged("UserName");
		OnPropertyChanged("EmailMasked");
		OnPropertyChanged("PhoneMasked");
	}

	[RelayCommand]
	private async Task CloseSessionAsync()
	{
		await SessionManager.Instance.LogOutSessionAsync();
	}

	private async Task RedirectPortalWebAsync()
	{
		string urlWebPortal = _localDB.GetSettingApp(GetAppSettings.WebPortalUrl.ToString());
		if (!string.IsNullOrEmpty(urlWebPortal) && await _alertService.ShowConfirmAsync(TextResourceProvider.GetCopy("MGTCSWS"), TextResourceProvider.GetCopy("MGTGP"), TextResourceProvider.GetCopy("BNTCL"), null))
		{
			await _browserService.OpenUrlInExternalBrowserAsync(urlWebPortal);
			await SessionManager.Instance.LogOutSessionAsync();
		}
	}
}
