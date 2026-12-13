package u7;

import android.webkit.WebView;
import org.apache.tika.utils.StringUtils;

/* loaded from: classes.dex */
public final /* synthetic */ class T implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16624a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ V f16625b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ WebView f16626c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f16627d;

    public /* synthetic */ T(V v9, WebView webView, String str, int i9) {
        this.f16624a = i9;
        this.f16625b = v9;
        this.f16626c = webView;
        this.f16627d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f16624a) {
            case 0:
                O7.k kVar = new O7.k(3);
                V v9 = this.f16625b;
                C1323m c1323m = v9.f16633a;
                c1323m.getClass();
                WebView webViewArg = this.f16626c;
                kotlin.jvm.internal.k.f(webViewArg, "webViewArg");
                String urlArg = this.f16627d;
                kotlin.jvm.internal.k.f(urlArg, "urlArg");
                C4.k kVar2 = c1323m.f16684a;
                kVar2.getClass();
                if (!((C1313c) kVar2.f1097b).d(v9)) {
                    h.e.n("missing-instance-error", "Callback to `WebViewClient.onPageStarted` failed because native instance was not in the instance manager.", StringUtils.EMPTY);
                    break;
                } else {
                    new J5.B(kVar2.f1096a, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onPageStarted", (Object) kVar2.n(), (Object) null, 16).E(y7.h.K(v9, webViewArg, urlArg), new C1336z(kVar, 21));
                    break;
                }
            case 1:
                O7.k kVar3 = new O7.k(3);
                V v10 = this.f16625b;
                C1323m c1323m2 = v10.f16633a;
                c1323m2.getClass();
                WebView viewArg = this.f16626c;
                kotlin.jvm.internal.k.f(viewArg, "viewArg");
                String urlArg2 = this.f16627d;
                kotlin.jvm.internal.k.f(urlArg2, "urlArg");
                C4.k kVar4 = c1323m2.f16684a;
                kVar4.getClass();
                if (!((C1313c) kVar4.f1097b).d(v10)) {
                    h.e.n("missing-instance-error", "Callback to `WebViewClient.onLoadResource` failed because native instance was not in the instance manager.", StringUtils.EMPTY);
                    break;
                } else {
                    new J5.B(kVar4.f1096a, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onLoadResource", (Object) kVar4.n(), (Object) null, 16).E(y7.h.K(v10, viewArg, urlArg2), new C1336z(kVar3, 19));
                    break;
                }
            case 2:
                O7.k kVar5 = new O7.k(3);
                V v11 = this.f16625b;
                C1323m c1323m3 = v11.f16633a;
                c1323m3.getClass();
                WebView webViewArg2 = this.f16626c;
                kotlin.jvm.internal.k.f(webViewArg2, "webViewArg");
                String urlArg3 = this.f16627d;
                kotlin.jvm.internal.k.f(urlArg3, "urlArg");
                C4.k kVar6 = c1323m3.f16684a;
                kVar6.getClass();
                if (!((C1313c) kVar6.f1097b).d(v11)) {
                    h.e.n("missing-instance-error", "Callback to `WebViewClient.onPageFinished` failed because native instance was not in the instance manager.", StringUtils.EMPTY);
                    break;
                } else {
                    new J5.B(kVar6.f1096a, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onPageFinished", (Object) kVar6.n(), (Object) null, 16).E(y7.h.K(v11, webViewArg2, urlArg3), new C1336z(kVar5, 26));
                    break;
                }
            default:
                O7.k kVar7 = new O7.k(3);
                V v12 = this.f16625b;
                C1323m c1323m4 = v12.f16633a;
                c1323m4.getClass();
                WebView viewArg2 = this.f16626c;
                kotlin.jvm.internal.k.f(viewArg2, "viewArg");
                String urlArg4 = this.f16627d;
                kotlin.jvm.internal.k.f(urlArg4, "urlArg");
                C4.k kVar8 = c1323m4.f16684a;
                kVar8.getClass();
                if (!((C1313c) kVar8.f1097b).d(v12)) {
                    h.e.n("missing-instance-error", "Callback to `WebViewClient.onPageCommitVisible` failed because native instance was not in the instance manager.", StringUtils.EMPTY);
                    break;
                } else {
                    new J5.B(kVar8.f1096a, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onPageCommitVisible", (Object) kVar8.n(), (Object) null, 16).E(y7.h.K(v12, viewArg2, urlArg4), new C1336z(kVar7, 24));
                    break;
                }
        }
    }
}
