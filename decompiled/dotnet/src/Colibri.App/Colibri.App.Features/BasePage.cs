using System;
using System.Threading.Tasks;
using Colibri.App.AppServices.Contracts;
using Colibri.App.Helpers;
using Colibri.App.ViewModels;
using Microsoft.Maui.ApplicationModel;
using Microsoft.Maui.Controls;

namespace Colibri.App.Features;

public class BasePage : ContentPage
{
	protected ILogService _logService = ServiceLocator.GetService<ILogService>();

	protected IAnalyticsService _analyticsService = ServiceLocator.GetService<IAnalyticsService>();

	private DateTime _lastScreenViewUtc = DateTime.MinValue;

	private string _lastScreenName = string.Empty;

	protected virtual bool EnableScreenViewTracking => true;

	protected virtual string AnalyticsScreenName => GetType().Name;

	protected virtual string AnalyticsScreenClass => GetType().Name;

	public BasePage()
	{
		BaseViewModel service = ServiceLocator.GetService<BaseViewModel>();
		service.Navigation = Navigation;
		BindingContext = service;
		SetGeneralProperties();
	}

	protected override void OnAppearing()
	{
		base.OnAppearing();
		TrackScreenViewIfNeeded();
	}

	public void HideNavBar()
	{
		NavigationPage.SetHasNavigationBar(this, value: false);
		Shell.SetNavBarIsVisible(this, value: false);
	}

	public void HideTabBar()
	{
		Shell.SetTabBarIsVisible(this, value: false);
	}

	private void SetGeneralProperties()
	{
		HideSoftInputOnTapped = true;
		HideNavBar();
	}

	private void TrackScreenViewIfNeeded()
	{
		if (!EnableScreenViewTracking)
		{
			return;
		}
		string screenName = AnalyticsScreenName;
		if (string.IsNullOrWhiteSpace(screenName))
		{
			screenName = GetType().Name;
		}
		DateTime utcNow = DateTime.UtcNow;
		if (string.Equals(_lastScreenName, screenName, StringComparison.Ordinal) && utcNow - _lastScreenViewUtc < TimeSpan.FromSeconds(1L))
		{
			return;
		}
		_lastScreenViewUtc = utcNow;
		_lastScreenName = screenName;
		if (!MainActivity.IsInForeground)
		{
			MainThread.InvokeOnMainThreadAsync(async () =>
			{
				await Task.Delay(300);
				if (MainActivity.IsInForeground)
				{
					_analyticsService?.TrackScreen(screenName, AnalyticsScreenClass);
				}
			});
		}
		else
		{
			_analyticsService?.TrackScreen(screenName, AnalyticsScreenClass);
		}
	}
}
