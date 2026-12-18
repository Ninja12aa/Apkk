using System;
using System.Collections.Generic;
using System.Threading.Tasks;
using Android.App;
using Android.Content;
using Android.Net;
using Android.Webkit;
using Microsoft.Maui.ApplicationModel;

namespace Colibri.App.Platforms.Android.Handlers;

internal sealed class LoggingWebChromeClient : WebChromeClient
{
	private IValueCallback? _filePathCallback;

	public override void OnPermissionRequest(PermissionRequest? request)
	{
		if (request == null)
		{
			base.OnPermissionRequest(request);
			return;
		}
		MainThread.BeginInvokeOnMainThread(async () =>
		{
			string[] array = request.GetResources() ?? Array.Empty<string>();
			List<string> grantedResources = new List<string>();
			string[] array2 = array;
			foreach (string resource in array2)
			{
				string text = resource;
				if (!(text == "android.webkit.resource.AUDIO_CAPTURE"))
				{
					if (text == "android.webkit.resource.VIDEO_CAPTURE")
					{
						if (await EnsurePermissionGrantedAsync<Permissions.Camera>())
						{
							grantedResources.Add(resource);
						}
					}
					else
					{
						grantedResources.Add(resource);
					}
				}
				else if (await EnsurePermissionGrantedAsync<Permissions.Microphone>())
				{
					grantedResources.Add(resource);
				}
			}
			if (grantedResources.Count > 0)
			{
				request.Grant(grantedResources.ToArray());
			}
			else
			{
				request.Deny();
			}
		});
	}

	public override bool OnShowFileChooser(WebView? webView, IValueCallback? filePathCallback, FileChooserParams? fileChooserParams)
	{
		_filePathCallback?.OnReceiveValue(null);
		_filePathCallback = filePathCallback;
		Intent intent;
		try
		{
			intent = fileChooserParams?.CreateIntent() ?? new Intent("android.intent.action.GET_CONTENT");
		}
		catch (Exception)
		{
			CompleteFileSelection(null);
			return false;
		}
		intent.AddCategory("android.intent.category.OPENABLE");
		if (string.IsNullOrWhiteSpace(intent.Type))
		{
			intent.SetType("*/*");
		}
		intent.PutExtra("android.intent.extra.ALLOW_MULTIPLE", true);
		Intent intent2 = Intent.CreateChooser(intent, "Selecciona un archivo");
		MainActivity.WebViewFilePickerResultReceived -= OnWebViewFilePickerResultReceived;
		MainActivity.WebViewFilePickerResultReceived += OnWebViewFilePickerResultReceived;
		if (MainActivity.TryStartWebViewFilePicker(intent2))
		{
			return true;
		}
		MainActivity.WebViewFilePickerResultReceived -= OnWebViewFilePickerResultReceived;
		CompleteFileSelection(null);
		return false;
	}

	private void OnWebViewFilePickerResultReceived(Result resultCode, Intent? data)
	{
		MainActivity.WebViewFilePickerResultReceived -= OnWebViewFilePickerResultReceived;
		global::Android.Net.Uri[] results = FileChooserParams.ParseResult((int)resultCode, data);
		CompleteFileSelection(results);
	}

	private void CompleteFileSelection(global::Android.Net.Uri[]? results)
	{
		IValueCallback? filePathCallback = _filePathCallback;
		if (filePathCallback != null)
		{
			filePathCallback.OnReceiveValue(results);
		}
		_filePathCallback = null;
	}

	private static async Task<bool> EnsurePermissionGrantedAsync<TPermission>() where TPermission : Permissions.BasePermission, new()
	{
		if (await Permissions.CheckStatusAsync<TPermission>() == PermissionStatus.Granted)
		{
			return true;
		}
		return await Permissions.RequestAsync<TPermission>() == PermissionStatus.Granted;
	}
}
