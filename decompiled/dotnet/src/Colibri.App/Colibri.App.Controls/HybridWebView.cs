using System;
using System.Threading.Tasks;
using Microsoft.Maui;
using Microsoft.Maui.Controls;

namespace Colibri.App.Controls;

public class HybridWebView : View, IHybridWebView, IView, IElement, ITransform
{
	public static readonly BindableProperty SourceProperty = BindableProperty.Create("Source", typeof(WebViewSource), typeof(HybridWebView), new UrlWebViewSource
	{
		Url = "about:blank"
	}, BindingMode.OneWay, null, OnSourceChanged);

	public WebViewSource Source
	{
		get
		{
			return (WebViewSource)GetValue(SourceProperty);
		}
		set
		{
			SetValue(SourceProperty, value);
		}
	}

	public event EventHandler<SourceChangedEventArgs> SourceChanged;

	public event EventHandler<JavaScriptActionEventArgs> JavaScriptAction;

	public event EventHandler<EvaluateJavaScriptAsyncRequest> RequestEvaluateJavaScript;

	public async Task EvaluateJavaScriptAsync(EvaluateJavaScriptAsyncRequest request)
	{
		await Task.Run(() =>
		{
			RequestEvaluateJavaScript?.Invoke(this, request);
		});
	}

	public void Refresh()
	{
		if (Source != null)
		{
			WebViewSource source = Source;
			Source = null;
			Source = source;
		}
	}

	private static void OnSourceChanged(BindableObject bindable, object oldValue, object newValue)
	{
		HybridWebView view = bindable as HybridWebView;
		bindable.Dispatcher.Dispatch(() =>
		{
			view.SourceChanged?.Invoke(view, new SourceChangedEventArgs(newValue as WebViewSource));
		});
	}

	public void Cleanup()
	{
		JavaScriptAction = null;
	}

	public void InvokeAction(string data)
	{
		JavaScriptAction?.Invoke(this, new JavaScriptActionEventArgs(data));
	}
}
