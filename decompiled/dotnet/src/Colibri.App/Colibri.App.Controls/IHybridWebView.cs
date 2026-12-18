using System;
using System.Threading.Tasks;
using Microsoft.Maui;
using Microsoft.Maui.Controls;

namespace Colibri.App.Controls;

public interface IHybridWebView : IView, IElement, ITransform
{
	WebViewSource Source { get; set; }

	event EventHandler<SourceChangedEventArgs> SourceChanged;

	event EventHandler<JavaScriptActionEventArgs> JavaScriptAction;

	event EventHandler<EvaluateJavaScriptAsyncRequest> RequestEvaluateJavaScript;

	void Refresh();

	Task EvaluateJavaScriptAsync(EvaluateJavaScriptAsyncRequest request);

	void Cleanup();

	void InvokeAction(string data);
}
