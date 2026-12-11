package io.flutter.plugins.webviewflutter;

import android.webkit.JsResult;
import io.flutter.plugins.webviewflutter.WebChromeClientProxyApi;

/* loaded from: classes.dex */
public final /* synthetic */ class D implements R4.l {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f10180S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ WebChromeClientProxyApi.WebChromeClientImpl f10181T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ JsResult f10182U;

    public /* synthetic */ D(WebChromeClientProxyApi.WebChromeClientImpl webChromeClientImpl, JsResult jsResult, int i5) {
        this.f10180S = i5;
        this.f10181T = webChromeClientImpl;
        this.f10182U = jsResult;
    }

    @Override // R4.l
    public final Object invoke(Object obj) {
        F4.p lambda$onJsConfirm$9;
        F4.p lambda$onJsAlert$8;
        ResultCompat resultCompat = (ResultCompat) obj;
        switch (this.f10180S) {
            case 0:
                lambda$onJsConfirm$9 = this.f10181T.lambda$onJsConfirm$9(this.f10182U, resultCompat);
                return lambda$onJsConfirm$9;
            default:
                lambda$onJsAlert$8 = this.f10181T.lambda$onJsAlert$8(this.f10182U, resultCompat);
                return lambda$onJsAlert$8;
        }
    }
}
