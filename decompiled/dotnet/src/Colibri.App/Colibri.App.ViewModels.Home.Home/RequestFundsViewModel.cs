using System;
using System.CodeDom.Compiler;
using System.Collections.Generic;
using System.Diagnostics.CodeAnalysis;
using System.Threading.Tasks;
using Colibri.App.Helpers;
using Colibri.App.Models.ColibriClient;
using Colibri.App.Models.Home;
using Colibri.App.Services.Contracts;
using Colibri.Models.Responses;
using CommunityToolkit.Mvvm.ComponentModel;
using CommunityToolkit.Mvvm.ComponentModel.__Internals;
using CommunityToolkit.Mvvm.Input;

namespace Colibri.App.ViewModels.Home.Home;

public class RequestFundsViewModel : BaseViewModel
{
	private readonly IRequestFundsService _requestFundsService;

	[ObservableProperty]
	private string reason;

	[ObservableProperty]
	private decimal amount;

	private Account _account;

	public IAsyncRelayCommand ContinueCommand => new AsyncRelayCommand(async () =>
	{
		ChangeCanExecuteCommand(canExecute: false, ContinueCommand);
		await ContinueAsync();
		ChangeCanExecuteCommand(canExecute: true, ContinueCommand);
	}, () => CanExecuteCommand);

	public IAsyncRelayCommand CancelCommand => new AsyncRelayCommand(async () =>
	{
		ChangeCanExecuteCommand(canExecute: false, CancelCommand);
		await BaseViewModel.OnBackPagePressedCommandAsync();
		ChangeCanExecuteCommand(canExecute: true, CancelCommand);
	}, () => CanExecuteCommand);

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public string Reason
	{
		get
		{
			return reason;
		}
		[MemberNotNull("reason")]
		set
		{
			if (!EqualityComparer<string>.Default.Equals(reason, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.Reason);
				reason = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.Reason);
			}
		}
	}

	[GeneratedCode("CommunityToolkit.Mvvm.SourceGenerators.ObservablePropertyGenerator", "8.4.0.0")]
	[ExcludeFromCodeCoverage]
	public decimal Amount
	{
		get
		{
			return amount;
		}
		set
		{
			if (!EqualityComparer<decimal>.Default.Equals(amount, value))
			{
				OnPropertyChanging(__KnownINotifyPropertyChangingArgs.Amount);
				amount = value;
				OnPropertyChanged(__KnownINotifyPropertyChangedArgs.Amount);
			}
		}
	}

	public RequestFundsViewModel(IRequestFundsService requestFundsService)
	{
		_requestFundsService = requestFundsService;
		Navigation = NavigationProvider.GetNavigation();
	}

	public void LoadInitialData(Account account)
	{
		_account = account;
	}

	private async Task<bool> ValidateAsync()
	{
		string title = "Error";
		string actionText = "Aceptar";
		if (Amount <= 0m)
		{
			await _alertService.ShowAlertAsync(title, TextResourceProvider.GetCopy("MGTVA"), actionText, null);
			return false;
		}
		if (Amount > 0m && string.IsNullOrEmpty(Reason))
		{
			await _alertService.ShowAlertAsync(title, TextResourceProvider.GetCopy("MGTER"), actionText, null);
			return false;
		}
		return true;
	}

	private async Task ContinueAsync()
	{
		_logService.LogInformation("ContinueAsync", string.Empty);
		try
		{
			_loadingService.ShowLoading();
			if (await ValidateAsync())
			{
				DataColibri<FolioDispersionResponse> dataColibri = await _requestFundsService.GetFundsAsync(Amount, Reason, _account);
				if (dataColibri?.Data != null)
				{
					string message = ((!string.IsNullOrEmpty(dataColibri.Data.Message)) ? dataColibri.Data.Message : "No disponible.");
					await _alertService.ShowAlertAsync(message);
				}
				await Navigation.PopToRootAsync();
			}
		}
		catch (Exception exception)
		{
			await _alertService.ShowAlertAsync(TextResourceProvider.GetCopy("MGTNA"));
			_logService.LogError("ContinueAsync", exception);
			ChangeCanExecuteCommand(canExecute: true, ContinueCommand);
		}
		finally
		{
			_loadingService.HideLoading();
		}
	}
}
