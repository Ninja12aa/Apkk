using System.Threading;
using Android.OS;
using Android.Views;
using Android.Webkit;
using Colibri.App.Controls;
using Microsoft.Maui;
using Microsoft.Maui.Controls;
using Microsoft.Maui.Handlers;

namespace Colibri.App.Platforms.Android.Handlers;

public class HybridWebViewHandler : ViewHandler<Colibri.App.Controls.IHybridWebView, global::Android.Webkit.WebView>
{
	private static readonly PropertyMapper<Colibri.App.Controls.IHybridWebView, HybridWebViewHandler> HybridWebViewMapper = new PropertyMapper<Colibri.App.Controls.IHybridWebView, HybridWebViewHandler>(ViewHandler.ViewMapper);

	private const string JavascriptFunction = "if (!window.invokeCSharpAction) { window.invokeCSharpAction = function(data){ jsBridge.invokeAction(data); }; }";

	private JSBridge _jsBridgeHandler;

	private static readonly SynchronizationContext _sync = SynchronizationContext.Current;

	public HybridWebViewHandler()
		: base((IPropertyMapper)HybridWebViewMapper, (CommandMapper?)null)
	{
	}

	private void VirtualView_SourceChanged(object sender, SourceChangedEventArgs e)
	{
		LoadSource(e.Source, PlatformView);
	}

	protected override global::Android.Webkit.WebView CreatePlatformView()
	{
		global::Android.Webkit.WebView webView = new global::Android.Webkit.WebView(Context);
		_jsBridgeHandler = new JSBridge(this);
		webView.Settings.JavaScriptEnabled = true;
		webView.Settings.DomStorageEnabled = true;
		webView.Settings.DatabaseEnabled = true;
		webView.Settings.JavaScriptCanOpenWindowsAutomatically = true;
		webView.Settings.AllowFileAccess = true;
		webView.Settings.AllowContentAccess = true;
		webView.Settings.MediaPlaybackRequiresUserGesture = false;
		webView.Settings.CacheMode = CacheModes.NoCache;
		webView.ClearCache(true);
		webView.ClearHistory();
		if (Build.VERSION.SdkInt >= BuildVersionCodes.Lollipop)
		{
			webView.Settings.MixedContentMode = MixedContentHandling.CompatibilityMode;
		}
		CookieManager instance = CookieManager.Instance;
		instance.SetAcceptCookie(true);
		instance.SetAcceptThirdPartyCookies(webView, true);
		webView.SetWebViewClient(new JavascriptWebViewClient("if (!window.invokeCSharpAction) { window.invokeCSharpAction = function(data){ jsBridge.invokeAction(data); }; }", (string url) =>
		{
			webView.EvaluateJavascript("window.location.href", new WebViewValueCallback("window.location.href"));
			webView.EvaluateJavascript("window.location.hash", new WebViewValueCallback("window.location.hash"));
		}));
		webView.SetWebChromeClient(new LoggingWebChromeClient());
		webView.AddJavascriptInterface(_jsBridgeHandler, "jsBridge");
		return webView;
	}

	protected override void ConnectHandler(global::Android.Webkit.WebView platformView)
	{
		base.ConnectHandler(platformView);
		platformView.SetLayerType(LayerType.Hardware, null);
		if (VirtualView.Source != null)
		{
			LoadSource(VirtualView.Source, PlatformView);
		}
		VirtualView.SourceChanged += VirtualView_SourceChanged;
		VirtualView.RequestEvaluateJavaScript += VirtualView_RequestEvaluateJavaScript;
	}

	private void VirtualView_RequestEvaluateJavaScript(object sender, EvaluateJavaScriptAsyncRequest e)
	{
		_sync.Post((object? o) =>
		{
			PlatformView.EvaluateJavascript(e.Script, null);
		}, null);
	}

	protected override void DisconnectHandler(global::Android.Webkit.WebView platformView)
	{
		base.DisconnectHandler(platformView);
		VirtualView.SourceChanged -= VirtualView_SourceChanged;
		VirtualView.Cleanup();
		_jsBridgeHandler?.Dispose();
		_jsBridgeHandler = null;
	}

	private static void LoadSource(WebViewSource source, global::Android.Webkit.WebView control)
	{
		if (source is HtmlWebViewSource htmlWebViewSource)
		{
			control.LoadDataWithBaseURL(htmlWebViewSource.BaseUrl, htmlWebViewSource.Html, null, "charset=UTF-8", null);
		}
		else if (source is UrlWebViewSource urlWebViewSource && !string.IsNullOrWhiteSpace(urlWebViewSource.Url))
		{
			control.LoadUrl(urlWebViewSource.Url.Trim());
		}
	}
}
