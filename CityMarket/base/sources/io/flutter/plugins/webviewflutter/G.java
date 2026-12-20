package io.flutter.plugins.webviewflutter;

import kotlin.Result;
import p174kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class G implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29093a;

    public /* synthetic */ G(int i10) {
        this.f29093a = i10;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Result result = (Result) obj;
        switch (this.f29093a) {
            case 0:
                return WebChromeClientProxyApi.WebChromeClientImpl.lambda$onConsoleMessage$7(result);
            case 1:
                return WebViewClientProxyApi.WebViewClientImpl.lambda$doUpdateVisitedHistory$10(result);
            default:
                return WebViewClientProxyApi.WebViewClientImpl.lambda$onReceivedHttpError$4(result);
        }
    }
}
