package io.flutter.plugins.webviewflutter;

import android.webkit.WebView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class J implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WebViewClientProxyApi.WebViewClientImpl f29102b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ WebView f29103c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f29104d;

    public /* synthetic */ J(WebViewClientProxyApi.WebViewClientImpl webViewClientImpl, WebView webView, String str, int i10) {
        this.f29101a = i10;
        this.f29102b = webViewClientImpl;
        this.f29103c = webView;
        this.f29104d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f29101a) {
            case 0:
                this.f29102b.lambda$onPageCommitVisible$19(this.f29103c, this.f29104d);
                break;
            default:
                this.f29102b.lambda$onPageStarted$1(this.f29103c, this.f29104d);
                break;
        }
    }
}
