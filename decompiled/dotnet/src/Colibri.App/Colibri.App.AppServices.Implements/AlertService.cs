using System;
using System.Linq;
using System.Threading;
using System.Threading.Tasks;
using Colibri.App.AppServices.Contracts;
using Colibri.App.Controls.Alert;
using Colibri.App.Models.Popups;
using CommunityToolkit.Maui.Alerts;
using CommunityToolkit.Maui.Core;
using CommunityToolkit.Maui.Extensions;
using Microsoft.Maui.ApplicationModel;
using Microsoft.Maui.Controls;

namespace Colibri.App.AppServices.Implements;

public class AlertService(ILoadingService loadingService, ILogService logService) : IAlertService
{
	private readonly ILoadingService _loadingService = loadingService;

	private readonly ILogService _logService = logService;

	public async Task ShowAlertAsync(string message, string actionText = null, string icon = null)
	{
		await ShowAlertInternalAsync(null, message, actionText, null, icon);
	}

	public async Task ShowAlertAsync(string title, string message, string actionText = null, string icon = null)
	{
		await ShowAlertInternalAsync(title, message, actionText, null, icon);
	}

	public async Task<bool> ShowConfirmAsync(string message, string confirmText = "Sí, continuar", string cancelText = "No, cancelar", string icon = null)
	{
		return await ShowConfirmInternalAsync(null, message, confirmText, cancelText, icon);
	}

	public async Task<bool> ShowConfirmAsync(string title, string message, string confirmText = "Sí, continuar", string cancelText = "No, cancelar", string icon = null)
	{
		return await ShowConfirmInternalAsync(title, message, confirmText, cancelText, icon);
	}

	public async Task ShowToastAsync(string message, ToastDuration duration = ToastDuration.Short, double fontSize = 14.0)
	{
		CancellationTokenSource cts = new CancellationTokenSource();
		IToast toast = Toast.Make(message, duration, fontSize);
		try
		{
			if (MainThread.IsMainThread)
			{
				await toast.Show(cts.Token);
				return;
			}
			await MainThread.InvokeOnMainThreadAsync(async () =>
			{
				await toast.Show(cts.Token);
			});
		}
		catch (Exception exception)
		{
			_logService.LogError("ShowToastAsync", exception);
		}
		finally
		{
			cts.Dispose();
		}
	}

	private async Task ShowAlertInternalAsync(string title, string message, string actionText, string cancelText, string icon)
	{
		try
		{
			_loadingService?.HideLoading();
			await MainThread.InvokeOnMainThreadAsync(async () =>
			{
				AlertPopupConfig config = new AlertPopupConfig
				{
					Title = title,
					Message = message,
					ActionText = actionText,
					CancelText = cancelText,
					Icon = icon,
					IsConfirmation = false
				};
				AlertPopup alertPopup = new AlertPopup(config);
				Page currentPage = GetCurrentPage();
				if (currentPage != null)
				{
					await currentPage.ShowPopupAsync(alertPopup);
				}
				else
				{
					_logService?.LogError("ShowAlertInternalAsync", new Exception("No page available to show popup"));
				}
			});
		}
		catch (Exception exception)
		{
			_logService?.LogError("ShowAlertInternalAsync", exception);
		}
	}

	private async Task<bool> ShowConfirmInternalAsync(string title, string message, string confirmText, string cancelText, string icon)
	{
		try
		{
			_loadingService?.HideLoading();
			return await MainThread.InvokeOnMainThreadAsync(async () =>
			{
				AlertPopupConfig config = new AlertPopupConfig
				{
					Title = title,
					Message = message,
					ActionText = confirmText,
					CancelText = cancelText,
					Icon = icon,
					IsConfirmation = true
				};
				AlertPopup alertPopup = new AlertPopup(config);
				Page currentPage = GetCurrentPage();
				if (currentPage != null)
				{
					if (await currentPage.ShowPopupAsync(alertPopup) is IPopupResult<bool> popupResult)
					{
						if (popupResult.WasDismissedByTappingOutsideOfPopup)
						{
							return false;
						}
						return popupResult.Result;
					}
					return false;
				}
				_logService?.LogError("ShowConfirmInternalAsync", new Exception("No page available to show popup"));
				return false;
			});
		}
		catch (Exception exception)
		{
			_logService?.LogError("ShowConfirmInternalAsync", exception);
			return false;
		}
	}

	private static Page GetCurrentPage()
	{
		try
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
		catch (Exception)
		{
			return null;
		}
	}
}
