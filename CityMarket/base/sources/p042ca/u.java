package p042ca;

import com.onesignal.inAppMessages.internal.display.impl.WebViewManager;
import p174kotlin.Metadata;
import p174kotlin.Unit;

/* JADX INFO: compiled from: WebViewManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lca/u;", "", "com.onesignal.inAppMessages"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WebViewManager f16630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WebViewManager f16631b;

    public u(WebViewManager webViewManager, WebViewManager webViewManager2) {
        this.f16630a = webViewManager;
        this.f16631b = webViewManager2;
    }

    public final void a() {
        WebViewManager webViewManager = this.f16630a;
        synchronized (webViewManager.f25831l) {
            webViewManager.f25832m = true;
            webViewManager.f25835p = true;
            Unit unit = Unit.f31176a;
        }
        this.f16630a.f();
    }

    public final void b() {
        WebViewManager webViewManager = this.f16631b;
        webViewManager.f25823d.o(webViewManager.f25820a);
    }
}
