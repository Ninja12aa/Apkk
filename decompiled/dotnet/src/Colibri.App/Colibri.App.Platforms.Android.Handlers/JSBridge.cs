using System;
using Android.Runtime;
using Android.Webkit;
using Java.Interop;
using Java.Lang;

namespace Colibri.App.Platforms.Android.Handlers;

public class JSBridge : Java.Lang.Object
{
	private readonly WeakReference<HybridWebViewHandler> hybridWebViewHandler;

	internal JSBridge(HybridWebViewHandler hybridRenderer)
	{
		hybridWebViewHandler = new WeakReference<HybridWebViewHandler>(hybridRenderer);
	}

	public JSBridge(nint handle, JniHandleOwnership ownership)
		: base(handle, ownership)
	{
	}

	[JavascriptInterface]
	[Export("invokeAction")]
	public void InvokeAction(string data)
	{
		if (this.hybridWebViewHandler != null && this.hybridWebViewHandler.TryGetTarget(out var hybridWebViewHandler))
		{
			hybridWebViewHandler.VirtualView.InvokeAction(data);
		}
	}
}
