package u7;

import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/* renamed from: u7.N, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1306N extends WebViewClient {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WebView f16608a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1307O f16609b;

    public C1306N(C1307O c1307o, WebView webView) {
        this.f16609b = c1307o;
        this.f16608a = webView;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        WebViewClient webViewClient = this.f16609b.f16610a;
        WebView webView2 = this.f16608a;
        if (webViewClient.shouldOverrideUrlLoading(webView2, webResourceRequest)) {
            return true;
        }
        webView2.loadUrl(webResourceRequest.getUrl().toString());
        return true;
    }
}
