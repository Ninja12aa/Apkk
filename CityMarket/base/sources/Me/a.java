package Me;

import android.util.Log;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/* JADX INFO: compiled from: DeviceCollectorDefaultImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class a extends WebViewClient {
    public a(b bVar) {
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        Log.i("OpenpaySDK", "oc loaded");
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        Log.i("OpenpaySDK", "page error: " + webResourceError.toString());
    }
}
