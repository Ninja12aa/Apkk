package io.flutter.plugins.webviewflutter;

import android.webkit.WebView;
import io.flutter.plugins.webviewflutter.WebViewClientProxyApi;

/* loaded from: classes.dex */
public final /* synthetic */ class F implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f10187S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ WebViewClientProxyApi.WebViewClientImpl f10188T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ WebView f10189U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ String f10190V;

    public /* synthetic */ F(WebViewClientProxyApi.WebViewClientImpl webViewClientImpl, WebView webView, String str, int i5) {
        this.f10187S = i5;
        this.f10188T = webViewClientImpl;
        this.f10189U = webView;
        this.f10190V = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10187S) {
            case 0:
                this.f10188T.lambda$onPageFinished$3(this.f10189U, this.f10190V);
                break;
            case 1:
                this.f10188T.lambda$onPageCommitVisible$19(this.f10189U, this.f10190V);
                break;
            case 2:
                this.f10188T.lambda$onPageStarted$1(this.f10189U, this.f10190V);
                break;
            default:
                this.f10188T.lambda$onLoadResource$17(this.f10189U, this.f10190V);
                break;
        }
    }
}
