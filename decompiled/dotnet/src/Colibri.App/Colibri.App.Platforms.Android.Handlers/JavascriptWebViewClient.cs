using System;
using Android.Webkit;

namespace Colibri.App.Platforms.Android.Handlers;

public class JavascriptWebViewClient : WebViewClient
{
	private readonly string _javascript;

	private readonly Action<string> _onPageFinished;

	public JavascriptWebViewClient(string javascript, Action<string> onPageFinished = null)
	{
		_javascript = javascript;
		_onPageFinished = onPageFinished;
	}

	public override void OnPageFinished(WebView view, string url)
	{
		base.OnPageFinished(view, url);
		view.EvaluateJavascript(_javascript, null);
		_onPageFinished?.Invoke(url ?? string.Empty);
	}
}
