using System;
using System.Collections.Generic;
using System.Collections.Specialized;
using System.Linq;
using System.Threading.Tasks;
using System.Web;
using Colibri.App.AppServices.Contracts;
using Colibri.App.Data;
using Colibri.App.Features.Home;
using Colibri.App.Features.Home.Home;
using Colibri.App.Features.Home.Menu;
using Colibri.App.Features.Home.Transfer;
using Colibri.App.Features.Movements;
using Colibri.App.Features.Movements.Clarifications;
using Colibri.App.Features.PopUp;
using Colibri.App.Helpers;
using Colibri.App.Models.Clarifications;
using Colibri.App.Models.Enums.Analytics;
using Colibri.App.Models.Home;
using Colibri.App.Services.Contracts;
using Colibri.App.ViewModels.Home;
using Colibri.App.ViewModels.Home.Home;
using Colibri.App.ViewModels.Home.Transfer;
using Colibri.App.ViewModels.Popups;
using Colibri.Models.Enums;
using CommunityToolkit.Maui.Extensions;
using Microsoft.Maui.Controls;

namespace Colibri.App.AppServices.Implements;

internal class ActionsService(LocalDbService localDb, ILogService logService, ILoadingService loadingService, IAlertService alertService, IBrowserService browserService, IAnalyticsService analyticsService, IClarificationService clarificationService, ICardLogicService cardLogicService) : IActionsService
{
	private readonly LocalDbService _localDb = localDb;

	private readonly ILogService _logService = logService;

	private readonly ILoadingService _loadingService = loadingService;

	private readonly IAlertService _alertService = alertService;

	private readonly IBrowserService _browserService = browserService;

	private readonly IAnalyticsService _analyticsService = analyticsService;

	public INavigation Navigation;

	private readonly IClarificationService _clarificationService = clarificationService;

	private readonly ICardLogicService _cardLogicService = cardLogicService;

	public async Task GoToMovementsAsync(Account account)
	{
		_analyticsService?.LogAction(AnalyticsAction.Movements);
		if ((!account.LastPayingDate.HasValue || account.LastPayingDate == new DateTime(1, 1, 1, 0, 0, 0, DateTimeKind.Utc)) && !account.CanRequestServices)
		{
			await _alertService.ShowAlertAsync(TextResourceProvider.GetCopy("MGTW"), TextResourceProvider.GetCopy("MGTNMA"));
			return;
		}
		Navigation = Application.Current.Windows[0].Page.Navigation;
		MovementsPage page = ServiceLocator.GetService<MovementsPage>();
		await page.LoadInitialDataAsync(account);
		await Navigation.PushAsync(page);
	}

	public async Task GoToChangeNIPAsync(Account account)
	{
		Navigation = NavigationProvider.GetNavigation();
		try
		{
			_loadingService.ShowLoading();
			ChangeNipPageViewModel vm = ServiceLocator.GetService<ChangeNipPageViewModel>();
			await vm.LoadInitialDataAsync(account);
			if (string.IsNullOrWhiteSpace(vm.ComponentUrl) || !vm.ComponentUrl.Contains(_localDb.GetSettingApp(GetAppSettings.SecureComponents.ToString())))
			{
				await _alertService.ShowAlertAsync(TextResourceProvider.GetCopy("MGTW"), TextResourceProvider.GetCopy("MGTNAFM"));
			}
			else
			{
				await Navigation.PushAsync(new ChangeNIPPage(vm));
			}
		}
		catch (Exception exception)
		{
			_loadingService.HideLoading();
			_logService.LogError("GoToChangeNIPAsync", exception);
		}
		finally
		{
			_loadingService.HideLoading();
		}
	}

	public async Task GoToTransferC2CAsync(Account account)
	{
		_analyticsService?.LogAction(AnalyticsAction.TransferC2C);
		bool? flag = await _cardLogicService.GetAndNotifyCardStatusLoadedAsync(account.Token);
		if (flag.HasValue && !flag.Value)
		{
			return;
		}
		Navigation = NavigationProvider.GetNavigation();
		try
		{
			_loadingService.ShowLoading();
			TransferC2cViewModel vm = ServiceLocator.GetService<TransferC2cViewModel>();
			await vm.LoadInitialData(account);
			await Navigation.PushAsync(new TransferC2C(vm));
		}
		catch (Exception exception)
		{
			_logService.LogError("GoToTransferC2CAsync", exception);
		}
		finally
		{
			_loadingService.HideLoading();
		}
	}

	public async Task GoToRegisterCardAsync()
	{
		_analyticsService?.LogAction(AnalyticsAction.RegisterCard);
		Navigation = NavigationProvider.GetNavigation();
		try
		{
			_loadingService.ShowLoading();
			AddCardsPageViewModel vm = ServiceLocator.GetService<AddCardsPageViewModel>();
			await vm.LoadInitialDataAsync();
			if (string.IsNullOrWhiteSpace(vm.ComponentUrl) || !vm.ComponentUrl.Contains(_localDb.GetSettingApp(GetAppSettings.SecureComponents.ToString())))
			{
				await _alertService.ShowAlertAsync(TextResourceProvider.GetCopy("MGTW"), TextResourceProvider.GetCopy("MGTNAFM"));
			}
			else
			{
				await Navigation.PushAsync(new AddCardsPage(vm));
			}
		}
		catch (Exception exception)
		{
			_loadingService.HideLoading();
			_logService.LogError("GoToRegisterCardAsync", exception);
		}
		finally
		{
			_loadingService.HideLoading();
		}
	}

	public async Task GoToPersonalDataAsync()
	{
		_analyticsService?.LogAction(AnalyticsAction.PersonalData);
		Navigation = NavigationProvider.GetNavigation();
		MyProfilePage service = ServiceLocator.GetService<MyProfilePage>();
		await Navigation.PushAsync(service);
	}

	public async Task GoToTyCAsync()
	{
		_analyticsService?.LogAction(AnalyticsAction.TermsConditions);
		string settingApp = _localDb.GetSettingApp(GetAppSettings.TyC.ToString());
		if (!string.IsNullOrEmpty(settingApp))
		{
			await _browserService.OpenUrlInExternalBrowserAsync(settingApp);
		}
	}

	public async Task GoToHelpAsync()
	{
		_analyticsService?.LogAction(AnalyticsAction.Help);
		string settingApp = _localDb.GetSettingApp(GetAppSettings.Help.ToString());
		if (!string.IsNullOrEmpty(settingApp))
		{
			await _browserService.OpenUrlInExternalBrowserAsync(settingApp);
		}
	}

	public async Task GoToChatAsync()
	{
		_analyticsService?.LogAction(AnalyticsAction.Chat);
		Navigation = NavigationProvider.GetNavigation();
		ChatIntercomPage service = ServiceLocator.GetService<ChatIntercomPage>();
		await Navigation.PushAsync(service);
	}

	public async Task GoReplacementDueToTheftOrLossAsync(Account account)
	{
		_analyticsService?.LogAction(AnalyticsAction.ReplacementTheftLoss);
		Navigation = NavigationProvider.GetNavigation();
		try
		{
			_loadingService.ShowLoading();
			var (flag, clarification, flag2) = await _clarificationService.ValidateExistingClarificationAsync(account.AccountNumber, null, null, null, TypeOfClarification.ReplacementDueToTheftOrLoss);
			if (flag && !string.IsNullOrEmpty(clarification?.Folio))
			{
				_analyticsService?.LogEvent("clarification_resume", ("clarification_type", "replacement_theft_loss"));
				ClarificationResult page = ServiceLocator.GetService<ClarificationResult>();
				await page.LoadInitialDataAsync(new Clarification
				{
					ClarificationType = (TypeOfClarification)clarification.OpsTypeId.Value,
					Folio = clarification.Folio,
					Account = account
				}, success: true, backBntIsAllowed: true);
				await Navigation.PushAsync(page);
			}
			else if (flag2)
			{
				_analyticsService?.LogEvent("clarification_start", ("clarification_type", "replacement_theft_loss"));
				ReplacementDueToTheftOrLoss page2 = ServiceLocator.GetService<ReplacementDueToTheftOrLoss>();
				await page2.LoadInitialDataAsync(account);
				await Navigation.PushAsync(page2);
			}
			else
			{
				await _alertService.ShowAlertAsync(TextResourceProvider.GetCopy("FTTNA"));
			}
		}
		catch (Exception exception)
		{
			_loadingService.HideLoading();
			_logService.LogError("GoReplacementDueToTheftOrLossAsync", exception);
		}
		finally
		{
			_loadingService.HideLoading();
		}
	}

	public async Task GoRequestFundsAsync(Account account)
	{
		_analyticsService?.LogAction(AnalyticsAction.RequestFunds);
		Navigation = NavigationProvider.GetNavigation();
		try
		{
			_loadingService.ShowLoading();
			RequestFundsViewModel service = ServiceLocator.GetService<RequestFundsViewModel>();
			service.LoadInitialData(account);
			await Navigation.PushAsync(new RequestFundsPage(service));
		}
		catch (Exception exception)
		{
			_loadingService.HideLoading();
			_logService.LogError("GoRequestFundsAsync", exception);
		}
		finally
		{
			_loadingService.HideLoading();
		}
	}

	public async Task GoToControlsAsync(Account account)
	{
		_analyticsService?.LogAction(AnalyticsAction.CardControls);
		bool? flag = await _cardLogicService.GetAndNotifyCardStatusLoadedAsync(account.Token);
		if (flag.HasValue && !flag.Value)
		{
			return;
		}
		Navigation = NavigationProvider.GetNavigation();
		try
		{
			_loadingService.ShowLoading();
			ControlsViewModel vm = ServiceLocator.GetService<ControlsViewModel>();
			await vm.LoadInitialDataAsync(account);
			await Navigation.PushAsync(new ControlsPage(vm));
		}
		catch (Exception exception)
		{
			_logService.LogError("GoToControlsAsync", exception);
		}
		finally
		{
			_loadingService.HideLoading();
		}
	}

	public async Task GoToAffiliatedBusinessesAsync(Account account)
	{
		_analyticsService?.LogAction(AnalyticsAction.AffiliatedBusinesses);
		string settingApp = _localDb.GetSettingApp(GetAppSettings.AffiliatedBusinesses.ToString());
		if (string.IsNullOrEmpty(settingApp))
		{
			await _alertService.ShowToastAsync(TextResourceProvider.GetCopy("MGTETL"));
			return;
		}
		string value = BuildUrlWithAccountParameters(settingApp, account);
		Dictionary<string, object> parameters = new Dictionary<string, object> { { "Url", value } };
		await Shell.Current.GoToAsync("GenericWebViewPage", parameters);
	}

	public async Task GoToFaqsAsync(Account account)
	{
		_analyticsService?.LogAction(AnalyticsAction.Faqs);
		string settingApp = _localDb.GetSettingApp(GetAppSettings.Faqs.ToString());
		if (string.IsNullOrEmpty(settingApp))
		{
			await _alertService.ShowToastAsync(TextResourceProvider.GetCopy("MGTETL"));
			return;
		}
		string value = BuildUrlWithAccountParameters(settingApp, account);
		Dictionary<string, object> parameters = new Dictionary<string, object> { { "Url", value } };
		await Shell.Current.GoToAsync("GenericWebViewPage", parameters);
	}

	public async Task GoToShowPinOfflineAsync(Account account)
	{
		Navigation = NavigationProvider.GetNavigation();
		try
		{
			_loadingService.ShowLoading();
			ShowPinOfflineViewModel vm = ServiceLocator.GetService<ShowPinOfflineViewModel>();
			await vm.LoadInitialDataAsync(account);
			if (string.IsNullOrWhiteSpace(vm.ComponentUrl) || !vm.ComponentUrl.Contains(_localDb.GetSettingApp(GetAppSettings.SecureComponents.ToString())))
			{
				await _alertService.ShowAlertAsync(TextResourceProvider.GetCopy("MGTW"), TextResourceProvider.GetCopy("MGTNAFM"), TextResourceProvider.GetCopy("BNTA"));
			}
			else
			{
				await Navigation.PushAsync(new ShowPinOfflinePage(vm));
			}
		}
		catch (Exception exception)
		{
			_loadingService.HideLoading();
			_logService.LogError("GoToShowPinOfflineAsync", exception);
		}
		finally
		{
			_loadingService.HideLoading();
		}
	}

	public async Task GoToSecurityPageAsync()
	{
		await Shell.Current.GoToAsync("SecurityPage");
	}

	public async Task GoToAccountStatementAsync(Account account)
	{
		if (account == null || string.IsNullOrWhiteSpace(account.AccountNumber))
		{
			await _alertService.ShowToastAsync(TextResourceProvider.GetCopy("MGTETL"));
			return;
		}
		Page currentPage = GetCurrentPage();
		if (currentPage == null)
		{
			_logService.LogError("GoToAccountStatementAsync", new Exception("No page available to show popup"));
			return;
		}
		AccountStatementMonthPopupViewModel popupViewModel = ServiceLocator.GetService<AccountStatementMonthPopupViewModel>();
		await popupViewModel.LoadInitialDataAsync(account);
		AccountStatementMonthPopup accountStatementMonthPopup = new AccountStatementMonthPopup(popupViewModel);
		await currentPage.ShowPopupAsync(accountStatementMonthPopup);
	}

	private static string BuildUrlWithAccountParameters(string baseUrl, Account account)
	{
		UriBuilder uriBuilder = new UriBuilder(baseUrl);
		NameValueCollection nameValueCollection = HttpUtility.ParseQueryString(uriBuilder.Query);
		if (!string.IsNullOrEmpty(account?.Product))
		{
			nameValueCollection["p"] = account?.Product ?? string.Empty;
		}
		if (!string.IsNullOrEmpty(account?.AccountNumber))
		{
			nameValueCollection["cc"] = account?.CustomerKey ?? string.Empty;
		}
		if (!string.IsNullOrEmpty(account?.AffinityCode))
		{
			nameValueCollection["ga"] = account.AffinityCode;
		}
		uriBuilder.Query = nameValueCollection.ToString();
		return uriBuilder.ToString();
	}

	private static Page GetCurrentPage()
	{
		if (Application.Current == null)
		{
			return null;
		}
		Page page = Shell.Current?.CurrentPage;
		if (page != null)
		{
			return page;
		}
		if (Application.Current.Windows != null && Application.Current.Windows.Count > 0)
		{
			Window window = Application.Current.Windows.FirstOrDefault();
			if (window?.Page != null)
			{
				return window.Page;
			}
		}
		return null;
	}
}
