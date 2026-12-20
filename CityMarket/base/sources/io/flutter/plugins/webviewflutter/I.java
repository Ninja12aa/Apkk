package io.flutter.plugins.webviewflutter;

import android.webkit.WebView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class I implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WebViewClientProxyApi.WebViewClientImpl f29098b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ WebView f29099c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f29100d;

    public /* synthetic */ I(WebViewClientProxyApi.WebViewClientImpl webViewClientImpl, WebView webView, String str, int i10) {
        this.f29097a = i10;
        this.f29098b = webViewClientImpl;
        this.f29099c = webView;
        this.f29100d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f29097a) {
            case 0:
                this.f29098b.lambda$onPageFinished$3(this.f29099c, this.f29100d);
                break;
            default:
                this.f29098b.lambda$onLoadResource$17(this.f29099c, this.f29100d);
                break;
        }
    }
}
