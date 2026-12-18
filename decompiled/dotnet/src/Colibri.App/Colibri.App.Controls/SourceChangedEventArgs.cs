using System;
using Microsoft.Maui.Controls;

namespace Colibri.App.Controls;

public class SourceChangedEventArgs : EventArgs
{
	public WebViewSource Source { get; private set; }

	public SourceChangedEventArgs(WebViewSource source)
	{
		Source = source;
	}
}
