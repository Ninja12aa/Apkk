using System;
using Android.Runtime;
using Android.Webkit;
using Java.Interop;
using Java.Lang;

namespace Colibri.App.Platforms.Android.Handlers;

internal sealed class WebViewValueCallback : Java.Lang.Object, IValueCallback, IJavaObject, IDisposable, IJavaPeerable
{
	private readonly string _label;

	public WebViewValueCallback(string label)
	{
		_label = label;
	}

	public void OnReceiveValue(Java.Lang.Object value)
	{
	}

	void IJavaPeerable.UnregisterFromRuntime()
	{
		UnregisterFromRuntime();
	}
}
