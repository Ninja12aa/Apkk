package u7;

import android.os.Message;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/* renamed from: u7.O, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1307O extends WebChromeClient {

    /* renamed from: a, reason: collision with root package name */
    public WebViewClient f16610a;

    @Override // android.webkit.WebChromeClient
    public final boolean onCreateWindow(WebView webView, boolean z8, boolean z9, Message message) {
        WebView webView2 = new WebView(webView.getContext());
        if (this.f16610a == null) {
            return false;
        }
        webView2.setWebViewClient(new C1306N(this, webView));
        ((WebView.WebViewTransport) message.obj).setWebView(webView2);
        message.sendToTarget();
        return true;
    }
}
