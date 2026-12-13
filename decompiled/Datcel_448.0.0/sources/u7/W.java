package u7;

import android.content.Context;
import java.util.HashMap;
import l0.AbstractActivityC0918A;
import o4.AbstractC1032b;
import p7.C1073K;
import q.C1124m;
import q.f1;
import r2.AbstractC1192f;
import r2.AbstractC1195i;
import r2.AbstractC1198l;
import s7.C1244b;
import u1.C1279b;
import w0.AbstractC1404c;
import x7.C1499h;

/* loaded from: classes.dex */
public class W implements V6.b, W6.a {

    /* renamed from: a, reason: collision with root package name */
    public V6.a f16635a;

    /* renamed from: b, reason: collision with root package name */
    public C4.k f16636b;

    @Override // W6.a
    public final void onAttachedToActivity(W6.b bVar) {
        C4.k kVar = this.f16636b;
        if (kVar != null) {
            kVar.f1099d = (AbstractActivityC0918A) ((f1) bVar).f15288a;
        }
    }

    @Override // V6.b
    public final void onAttachedToEngine(V6.a aVar) {
        this.f16635a = aVar;
        Z6.f binaryMessenger = aVar.f7108c;
        Context context = aVar.f7106a;
        C1328r c1328r = new C1328r(context.getAssets(), aVar.f7111f);
        kotlin.jvm.internal.k.f(binaryMessenger, "binaryMessenger");
        C4.k kVar = new C4.k();
        kVar.f1096a = binaryMessenger;
        kVar.f1097b = new C1313c(new C1279b(new C1315e(binaryMessenger)));
        kVar.f1099d = context;
        kVar.f1100e = c1328r;
        this.f16636b = kVar;
        C1244b c1244b = new C1244b((C1313c) kVar.f1097b);
        HashMap hashMap = (HashMap) aVar.f7110e.f12802b;
        if (!hashMap.containsKey("plugins.flutter.io/webview")) {
            hashMap.put("plugins.flutter.io/webview", c1244b);
        }
        C4.k kVar2 = this.f16636b;
        kVar2.getClass();
        C1499h c1499h = C1315e.f16665b;
        C1313c c1313c = (C1313c) kVar2.f1097b;
        Z6.f fVar = (Z6.f) kVar2.f1096a;
        AbstractC1032b.T(fVar, c1313c);
        AbstractC1195i.s(fVar, new C1323m(kVar2, 0));
        D3.c.W(fVar, new C1326p(kVar2, 4));
        D2.e.H(fVar, new C1326p(kVar2, 3));
        new J5.B((Object) fVar, "dev.flutter.pigeon.webview_flutter_android.JavaScriptChannel.pigeon_defaultConstructor", (Object) kVar2.n(), (Object) null, 16).F(new e3.g(new C1326p(kVar2, 1), 20));
        C1323m c1323m = new C1323m(kVar2, 4);
        Z6.n n2 = kVar2.n();
        new J5.B((Object) fVar, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.pigeon_defaultConstructor", (Object) n2, (Object) null, 16).F(new C1300H(c1323m, 7));
        new J5.B((Object) fVar, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.setSynchronousReturnValueForShouldOverrideUrlLoading", (Object) n2, (Object) null, 16).F(new C1303K(c1323m, 2));
        new J5.B((Object) fVar, "dev.flutter.pigeon.webview_flutter_android.DownloadListener.pigeon_defaultConstructor", (Object) kVar2.n(), (Object) null, 16).F(new e3.g(new C1326p(kVar2, 0), 15));
        B2.x.v(fVar, new C1323m(kVar2, 3));
        AbstractC1198l.z(fVar, new C1319i(kVar2, 1));
        C1319i c1319i = new C1319i(kVar2, 4);
        Z6.n n5 = kVar2.n();
        new J5.B((Object) fVar, "dev.flutter.pigeon.webview_flutter_android.WebStorage.instance", (Object) n5, (Object) null, 16).F(new C1300H(c1319i, 4));
        new J5.B((Object) fVar, "dev.flutter.pigeon.webview_flutter_android.WebStorage.deleteAllData", (Object) n5, (Object) null, 16).F(new C1336z(c1319i, 16));
        C1124m c1124m = new C1124m();
        Z6.n n9 = kVar2.n();
        new J5.B((Object) fVar, "dev.flutter.pigeon.webview_flutter_android.PermissionRequest.grant", (Object) n9, (Object) null, 16).F(new C1336z(c1124m, 3));
        new J5.B((Object) fVar, "dev.flutter.pigeon.webview_flutter_android.PermissionRequest.deny", (Object) n9, (Object) null, 16).F(new C1336z(c1124m, 4));
        new J5.B((Object) fVar, "dev.flutter.pigeon.webview_flutter_android.CustomViewCallback.onCustomViewHidden", (Object) kVar2.n(), (Object) null, 16).F(new q2.r(new C1124m(), 29));
        AbstractC1404c.v(fVar, new C1319i(kVar2, 3));
        new J5.B((Object) fVar, "dev.flutter.pigeon.webview_flutter_android.GeolocationPermissionsCallback.invoke", (Object) kVar2.n(), (Object) null, 16).F(new C1336z(new C1124m(), 1));
        s8.k.u(fVar, new C1323m(kVar2, 1));
        new J5.B((Object) fVar, "dev.flutter.pigeon.webview_flutter_android.AndroidMessage.sendToTarget", (Object) kVar2.n(), (Object) null, 16).F(new q2.r(new C1073K(), 27));
        AbstractC1192f.r(fVar, new C1319i(kVar2, 0));
        C1073K c1073k = new C1073K();
        Z6.n n10 = kVar2.n();
        new J5.B((Object) fVar, "dev.flutter.pigeon.webview_flutter_android.SslErrorHandler.cancel", (Object) n10, (Object) null, 16).F(new C1336z(c1073k, 6));
        new J5.B((Object) fVar, "dev.flutter.pigeon.webview_flutter_android.SslErrorHandler.proceed", (Object) n10, (Object) null, 16).F(new C1336z(c1073k, 7));
        C1326p c1326p = new C1326p(kVar2, 2);
        Z6.n n11 = kVar2.n();
        new J5.B((Object) fVar, "dev.flutter.pigeon.webview_flutter_android.SslError.getPrimaryError", (Object) n11, (Object) null, 16).F(new C1336z(c1326p, 5));
        new J5.B((Object) fVar, "dev.flutter.pigeon.webview_flutter_android.SslError.hasError", (Object) n11, (Object) null, 16).F(new e3.g(c1326p, 26));
        u2.i.C(fVar, new C1319i(kVar2, 2));
        t2.c.C(fVar, new C1323m(kVar2, 2));
        new J5.B((Object) fVar, "dev.flutter.pigeon.webview_flutter_android.Certificate.getEncoded", (Object) kVar2.n(), (Object) null, 16).F(new q2.r(new C1124m(), 28));
        new J5.B((Object) fVar, "dev.flutter.pigeon.webview_flutter_android.WebSettingsCompat.setPaymentRequestEnabled", (Object) kVar2.n(), (Object) null, 16).F(new C1336z(new C1073K(), 15));
        new J5.B((Object) fVar, "dev.flutter.pigeon.webview_flutter_android.WebViewFeature.isFeatureSupported", (Object) kVar2.n(), (Object) null, 16).F(new C1303K(new C1124m(), 3));
    }

    @Override // W6.a
    public final void onDetachedFromActivity() {
        this.f16636b.f1099d = this.f16635a.f7106a;
    }

    @Override // W6.a
    public final void onDetachedFromActivityForConfigChanges() {
        this.f16636b.f1099d = this.f16635a.f7106a;
    }

    @Override // V6.b
    public final void onDetachedFromEngine(V6.a aVar) {
        C4.k kVar = this.f16636b;
        if (kVar != null) {
            C1499h c1499h = C1315e.f16665b;
            Z6.f fVar = (Z6.f) kVar.f1096a;
            AbstractC1032b.T(fVar, null);
            AbstractC1195i.s(fVar, null);
            D3.c.W(fVar, null);
            D2.e.H(fVar, null);
            new J5.B((Object) fVar, "dev.flutter.pigeon.webview_flutter_android.JavaScriptChannel.pigeon_defaultConstructor", (Object) new defpackage.f(2), (Object) null, 16).F(null);
            defpackage.f fVar2 = new defpackage.f(2);
            new J5.B((Object) fVar, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.pigeon_defaultConstructor", (Object) fVar2, (Object) null, 16).F(null);
            new J5.B((Object) fVar, "dev.flutter.pigeon.webview_flutter_android.WebViewClient.setSynchronousReturnValueForShouldOverrideUrlLoading", (Object) fVar2, (Object) null, 16).F(null);
            new J5.B((Object) fVar, "dev.flutter.pigeon.webview_flutter_android.DownloadListener.pigeon_defaultConstructor", (Object) new defpackage.f(2), (Object) null, 16).F(null);
            B2.x.v(fVar, null);
            AbstractC1198l.z(fVar, null);
            defpackage.f fVar3 = new defpackage.f(2);
            new J5.B((Object) fVar, "dev.flutter.pigeon.webview_flutter_android.WebStorage.instance", (Object) fVar3, (Object) null, 16).F(null);
            new J5.B((Object) fVar, "dev.flutter.pigeon.webview_flutter_android.WebStorage.deleteAllData", (Object) fVar3, (Object) null, 16).F(null);
            defpackage.f fVar4 = new defpackage.f(2);
            new J5.B((Object) fVar, "dev.flutter.pigeon.webview_flutter_android.PermissionRequest.grant", (Object) fVar4, (Object) null, 16).F(null);
            new J5.B((Object) fVar, "dev.flutter.pigeon.webview_flutter_android.PermissionRequest.deny", (Object) fVar4, (Object) null, 16).F(null);
            new J5.B((Object) fVar, "dev.flutter.pigeon.webview_flutter_android.CustomViewCallback.onCustomViewHidden", (Object) new defpackage.f(2), (Object) null, 16).F(null);
            AbstractC1404c.v(fVar, null);
            new J5.B((Object) fVar, "dev.flutter.pigeon.webview_flutter_android.GeolocationPermissionsCallback.invoke", (Object) new defpackage.f(2), (Object) null, 16).F(null);
            s8.k.u(fVar, null);
            new J5.B((Object) fVar, "dev.flutter.pigeon.webview_flutter_android.AndroidMessage.sendToTarget", (Object) new defpackage.f(2), (Object) null, 16).F(null);
            AbstractC1192f.r(fVar, null);
            defpackage.f fVar5 = new defpackage.f(2);
            new J5.B((Object) fVar, "dev.flutter.pigeon.webview_flutter_android.SslErrorHandler.cancel", (Object) fVar5, (Object) null, 16).F(null);
            new J5.B((Object) fVar, "dev.flutter.pigeon.webview_flutter_android.SslErrorHandler.proceed", (Object) fVar5, (Object) null, 16).F(null);
            defpackage.f fVar6 = new defpackage.f(2);
            new J5.B((Object) fVar, "dev.flutter.pigeon.webview_flutter_android.SslError.getPrimaryError", (Object) fVar6, (Object) null, 16).F(null);
            new J5.B((Object) fVar, "dev.flutter.pigeon.webview_flutter_android.SslError.hasError", (Object) fVar6, (Object) null, 16).F(null);
            u2.i.C(fVar, null);
            t2.c.C(fVar, null);
            new J5.B((Object) fVar, "dev.flutter.pigeon.webview_flutter_android.Certificate.getEncoded", (Object) new defpackage.f(2), (Object) null, 16).F(null);
            new J5.B((Object) fVar, "dev.flutter.pigeon.webview_flutter_android.WebSettingsCompat.setPaymentRequestEnabled", (Object) new defpackage.f(2), (Object) null, 16).F(null);
            new J5.B((Object) fVar, "dev.flutter.pigeon.webview_flutter_android.WebViewFeature.isFeatureSupported", (Object) new defpackage.f(2), (Object) null, 16).F(null);
            C1313c c1313c = (C1313c) this.f16636b.f1097b;
            c1313c.f16658g.removeCallbacks(c1313c.f16659h);
            c1313c.f16661j = true;
            this.f16636b = null;
        }
    }

    @Override // W6.a
    public final void onReattachedToActivityForConfigChanges(W6.b bVar) {
        this.f16636b.f1099d = (AbstractActivityC0918A) ((f1) bVar).f15288a;
    }
}
