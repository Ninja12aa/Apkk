package u7;

import android.net.Uri;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import java.util.List;
import java.util.Objects;
import org.apache.tika.utils.StringUtils;
import r2.AbstractC1198l;
import x7.C1498g;

/* renamed from: u7.S, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1310S extends C1307O {

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f16617h = 0;

    /* renamed from: b, reason: collision with root package name */
    public final C1323m f16618b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f16619c = false;

    /* renamed from: d, reason: collision with root package name */
    public boolean f16620d = false;

    /* renamed from: e, reason: collision with root package name */
    public boolean f16621e = false;

    /* renamed from: f, reason: collision with root package name */
    public boolean f16622f = false;

    /* renamed from: g, reason: collision with root package name */
    public boolean f16623g = false;

    public C1310S(C1323m c1323m) {
        this.f16618b = c1323m;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onConsoleMessage(ConsoleMessage messageArg) {
        O7.k kVar = new O7.k(2);
        C1323m c1323m = this.f16618b;
        c1323m.getClass();
        kotlin.jvm.internal.k.f(messageArg, "messageArg");
        C4.k kVar2 = c1323m.f16684a;
        kVar2.getClass();
        if (((C1313c) kVar2.f1097b).d(this)) {
            new J5.B(kVar2.f1096a, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onConsoleMessage", (Object) kVar2.n(), (Object) null, 16).E(y7.h.K(this, messageArg), new C1336z(kVar, 12));
        } else {
            h.e.n("missing-instance-error", "Callback to `WebChromeClient.onConsoleMessage` failed because native instance was not in the instance manager.", StringUtils.EMPTY);
        }
        return this.f16620d;
    }

    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsHidePrompt() {
        O7.k kVar = new O7.k(2);
        C1323m c1323m = this.f16618b;
        c1323m.getClass();
        C4.k kVar2 = c1323m.f16684a;
        kVar2.getClass();
        if (!((C1313c) kVar2.f1097b).d(this)) {
            h.e.n("missing-instance-error", "Callback to `WebChromeClient.onGeolocationPermissionsHidePrompt` failed because native instance was not in the instance manager.", StringUtils.EMPTY);
        } else {
            new J5.B(kVar2.f1096a, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onGeolocationPermissionsHidePrompt", (Object) kVar2.n(), (Object) null, 16).E(AbstractC1198l.m(this), new C1336z(kVar, 14));
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsShowPrompt(String originArg, GeolocationPermissions.Callback callbackArg) {
        O7.k kVar = new O7.k(2);
        C1323m c1323m = this.f16618b;
        c1323m.getClass();
        kotlin.jvm.internal.k.f(originArg, "originArg");
        kotlin.jvm.internal.k.f(callbackArg, "callbackArg");
        C4.k kVar2 = c1323m.f16684a;
        kVar2.getClass();
        if (!((C1313c) kVar2.f1097b).d(this)) {
            h.e.n("missing-instance-error", "Callback to `WebChromeClient.onGeolocationPermissionsShowPrompt` failed because native instance was not in the instance manager.", StringUtils.EMPTY);
        } else {
            new J5.B(kVar2.f1096a, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onGeolocationPermissionsShowPrompt", (Object) kVar2.n(), (Object) null, 16).E(y7.h.K(this, originArg, callbackArg), new C1336z(kVar, 13));
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onHideCustomView() {
        O7.k kVar = new O7.k(2);
        C1323m c1323m = this.f16618b;
        c1323m.getClass();
        C4.k kVar2 = c1323m.f16684a;
        kVar2.getClass();
        if (!((C1313c) kVar2.f1097b).d(this)) {
            h.e.n("missing-instance-error", "Callback to `WebChromeClient.onHideCustomView` failed because native instance was not in the instance manager.", StringUtils.EMPTY);
        } else {
            new J5.B(kVar2.f1096a, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onHideCustomView", (Object) kVar2.n(), (Object) null, 16).E(AbstractC1198l.m(this), new C1336z(kVar, 8));
        }
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsAlert(WebView webViewArg, String urlArg, String messageArg, JsResult jsResult) {
        if (!this.f16621e) {
            return false;
        }
        C1308P c1308p = new C1308P(this, jsResult, 1);
        O7.j jVar = new O7.j(c1308p, 1);
        C1323m c1323m = this.f16618b;
        c1323m.getClass();
        kotlin.jvm.internal.k.f(webViewArg, "webViewArg");
        kotlin.jvm.internal.k.f(urlArg, "urlArg");
        kotlin.jvm.internal.k.f(messageArg, "messageArg");
        C4.k kVar = c1323m.f16684a;
        kVar.getClass();
        if (((C1313c) kVar.f1097b).d(this)) {
            new J5.B(kVar.f1096a, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onJsAlert", (Object) kVar.n(), (Object) null, 16).E(y7.h.K(this, webViewArg, urlArg, messageArg), new C1298F(jVar, 1));
            return true;
        }
        Throwable a2 = C1498g.a(p8.a.e(new C1311a("missing-instance-error", "Callback to `WebChromeClient.onJsAlert` failed because native instance was not in the instance manager.", StringUtils.EMPTY)));
        C4.k kVar2 = c1308p.f16612b.f16618b.f16684a;
        Objects.requireNonNull(a2);
        kVar2.getClass();
        C4.k.r(a2);
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsConfirm(WebView webViewArg, String urlArg, String messageArg, JsResult jsResult) {
        if (!this.f16622f) {
            return false;
        }
        C1308P c1308p = new C1308P(this, jsResult, 0);
        O7.j jVar = new O7.j(c1308p, 1);
        C1323m c1323m = this.f16618b;
        c1323m.getClass();
        kotlin.jvm.internal.k.f(webViewArg, "webViewArg");
        kotlin.jvm.internal.k.f(urlArg, "urlArg");
        kotlin.jvm.internal.k.f(messageArg, "messageArg");
        C4.k kVar = c1323m.f16684a;
        kVar.getClass();
        if (((C1313c) kVar.f1097b).d(this)) {
            new J5.B(kVar.f1096a, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onJsConfirm", (Object) kVar.n(), (Object) null, 16).E(y7.h.K(this, webViewArg, urlArg, messageArg), new C1298F(jVar, 3));
            return true;
        }
        Throwable a2 = C1498g.a(p8.a.e(new C1311a("missing-instance-error", "Callback to `WebChromeClient.onJsConfirm` failed because native instance was not in the instance manager.", StringUtils.EMPTY)));
        C4.k kVar2 = c1308p.f16612b.f16618b.f16684a;
        Objects.requireNonNull(a2);
        kVar2.getClass();
        C4.k.r(a2);
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsPrompt(WebView webViewArg, String urlArg, String messageArg, String defaultValueArg, JsPromptResult jsPromptResult) {
        if (!this.f16623g) {
            return false;
        }
        F6.c cVar = new F6.c(2, this, jsPromptResult);
        O7.j jVar = new O7.j(cVar, 1);
        C1323m c1323m = this.f16618b;
        c1323m.getClass();
        kotlin.jvm.internal.k.f(webViewArg, "webViewArg");
        kotlin.jvm.internal.k.f(urlArg, "urlArg");
        kotlin.jvm.internal.k.f(messageArg, "messageArg");
        kotlin.jvm.internal.k.f(defaultValueArg, "defaultValueArg");
        C4.k kVar = c1323m.f16684a;
        kVar.getClass();
        if (((C1313c) kVar.f1097b).d(this)) {
            new J5.B(kVar.f1096a, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onJsPrompt", (Object) kVar.n(), (Object) null, 16).E(y7.h.K(this, webViewArg, urlArg, messageArg, defaultValueArg), new C1298F(jVar, 0));
            return true;
        }
        Throwable a2 = C1498g.a(p8.a.e(new C1311a("missing-instance-error", "Callback to `WebChromeClient.onJsPrompt` failed because native instance was not in the instance manager.", StringUtils.EMPTY)));
        C4.k kVar2 = ((C1310S) cVar.f2253b).f16618b.f16684a;
        Objects.requireNonNull(a2);
        kVar2.getClass();
        C4.k.r(a2);
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final void onPermissionRequest(PermissionRequest requestArg) {
        O7.k kVar = new O7.k(2);
        C1323m c1323m = this.f16618b;
        c1323m.getClass();
        kotlin.jvm.internal.k.f(requestArg, "requestArg");
        C4.k kVar2 = c1323m.f16684a;
        kVar2.getClass();
        if (!((C1313c) kVar2.f1097b).d(this)) {
            h.e.n("missing-instance-error", "Callback to `WebChromeClient.onPermissionRequest` failed because native instance was not in the instance manager.", StringUtils.EMPTY);
        } else {
            new J5.B(kVar2.f1096a, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onPermissionRequest", (Object) kVar2.n(), (Object) null, 16).E(y7.h.K(this, requestArg), new C1336z(kVar, 10));
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView webViewArg, int i9) {
        long j9 = i9;
        O7.k kVar = new O7.k(2);
        C1323m c1323m = this.f16618b;
        c1323m.getClass();
        kotlin.jvm.internal.k.f(webViewArg, "webViewArg");
        C4.k kVar2 = c1323m.f16684a;
        kVar2.getClass();
        if (!((C1313c) kVar2.f1097b).d(this)) {
            h.e.n("missing-instance-error", "Callback to `WebChromeClient.onProgressChanged` failed because native instance was not in the instance manager.", StringUtils.EMPTY);
        } else {
            new J5.B(kVar2.f1096a, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onProgressChanged", (Object) kVar2.n(), (Object) null, 16).E(y7.h.K(this, webViewArg, Long.valueOf(j9)), new C1336z(kVar, 9));
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onShowCustomView(View viewArg, WebChromeClient.CustomViewCallback callbackArg) {
        O7.k kVar = new O7.k(2);
        C1323m c1323m = this.f16618b;
        c1323m.getClass();
        kotlin.jvm.internal.k.f(viewArg, "viewArg");
        kotlin.jvm.internal.k.f(callbackArg, "callbackArg");
        C4.k kVar2 = c1323m.f16684a;
        kVar2.getClass();
        if (!((C1313c) kVar2.f1097b).d(this)) {
            h.e.n("missing-instance-error", "Callback to `WebChromeClient.onShowCustomView` failed because native instance was not in the instance manager.", StringUtils.EMPTY);
        } else {
            new J5.B(kVar2.f1096a, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onShowCustomView", (Object) kVar2.n(), (Object) null, 16).E(y7.h.K(this, viewArg, callbackArg), new C1336z(kVar, 11));
        }
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onShowFileChooser(WebView webViewArg, final ValueCallback valueCallback, WebChromeClient.FileChooserParams paramsArg) {
        final boolean z8 = this.f16619c;
        I7.l lVar = new I7.l() { // from class: u7.Q
            @Override // I7.l
            public final Object invoke(Object obj) {
                C1304L c1304l = (C1304L) obj;
                C1310S c1310s = C1310S.this;
                if (c1304l.f16597d) {
                    C4.k kVar = c1310s.f16618b.f16684a;
                    Throwable th = c1304l.f16596c;
                    Objects.requireNonNull(th);
                    kVar.getClass();
                    C4.k.r(th);
                    return null;
                }
                List list = (List) c1304l.f16595b;
                Objects.requireNonNull(list);
                if (!z8) {
                    return null;
                }
                Uri[] uriArr = new Uri[list.size()];
                for (int i9 = 0; i9 < list.size(); i9++) {
                    uriArr[i9] = Uri.parse((String) list.get(i9));
                }
                valueCallback.onReceiveValue(uriArr);
                return null;
            }
        };
        O7.j jVar = new O7.j(lVar, 1);
        C1323m c1323m = this.f16618b;
        c1323m.getClass();
        kotlin.jvm.internal.k.f(webViewArg, "webViewArg");
        kotlin.jvm.internal.k.f(paramsArg, "paramsArg");
        C4.k kVar = c1323m.f16684a;
        kVar.getClass();
        if (!((C1313c) kVar.f1097b).d(this)) {
            lVar.invoke(new C1304L(p8.a.e(new C1311a("missing-instance-error", "Callback to `WebChromeClient.onShowFileChooser` failed because native instance was not in the instance manager.", StringUtils.EMPTY))));
            return z8;
        }
        new J5.B(kVar.f1096a, "dev.flutter.pigeon.webview_flutter_android.WebChromeClient.onShowFileChooser", (Object) kVar.n(), (Object) null, 16).E(y7.h.K(this, webViewArg, paramsArg), new C1298F(jVar, 2));
        return z8;
    }
}
