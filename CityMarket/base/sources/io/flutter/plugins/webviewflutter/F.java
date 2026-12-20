package io.flutter.plugins.webviewflutter;

import android.webkit.JsResult;
import p174kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class F implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WebChromeClientProxyApi.WebChromeClientImpl f29091b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ JsResult f29092c;

    public /* synthetic */ F(WebChromeClientProxyApi.WebChromeClientImpl webChromeClientImpl, JsResult jsResult, int i10) {
        this.f29090a = i10;
        this.f29091b = webChromeClientImpl;
        this.f29092c = jsResult;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ResultCompat resultCompat = (ResultCompat) obj;
        switch (this.f29090a) {
            case 0:
                return this.f29091b.lambda$onJsConfirm$9(this.f29092c, resultCompat);
            default:
                return this.f29091b.lambda$onJsAlert$8(this.f29092c, resultCompat);
        }
    }
}
