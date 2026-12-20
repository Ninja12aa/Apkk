package K3;

import B.q;
import E.L;
import O.AbstractC0961l;
import W.h;
import W5.C1246k;
import android.content.Context;
import android.content.Intent;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import androidx.camera.camera2.impl.C1322k;
import com.appsflyer.internal.AFa1uSDK;
import io.flutter.plugins.firebase.analytics.FlutterFirebaseAnalyticsPlugin;
import io.flutter.plugins.firebase.core.FlutterFirebaseCorePlugin;
import io.flutter.plugins.webviewflutter.WebViewClientProxyApi;
import java.util.Map;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.f;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4154b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f4155c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f4156d;

    public /* synthetic */ b(int i10, Object obj, Object obj2, Object obj3) {
        this.f4153a = i10;
        this.f4154b = obj;
        this.f4155c = obj2;
        this.f4156d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f4156d;
        Object obj2 = this.f4155c;
        Object obj3 = this.f4154b;
        switch (this.f4153a) {
            case 0:
                d dVar = (d) obj3;
                p163k4.a aVar = dVar.f4160a;
                Intrinsics.c(aVar);
                aVar.a((String) obj2, new p084f4.b((String) obj, null, null), new q(dVar, 4));
                break;
            case 1:
                if (!((h) obj3).f8648j) {
                    ((Runnable) obj).run();
                } else {
                    ((Runnable) obj2).run();
                }
                break;
            case 2:
                if (!((X.h) obj3).f9228f) {
                    ((Runnable) obj).run();
                } else {
                    ((Runnable) obj2).run();
                }
                break;
            case 3:
                C1322k.a aVar2 = C1322k.f12233d;
                ((C1322k) obj2).getClass();
                ((AbstractC0961l) obj3).e(C1322k.d((L) obj));
                break;
            case 4:
                ((AFa1uSDK) obj3).e_((Context) obj2, (Intent) obj);
                break;
            case 5:
                FlutterFirebaseAnalyticsPlugin.handleSetConsent$lambda$0((Map) obj3, (FlutterFirebaseAnalyticsPlugin) obj2, (C1246k) obj);
                break;
            case 6:
                FlutterFirebaseCorePlugin.firebaseAppToPigeon$lambda$0((f) obj3, (C1246k) obj2, (FlutterFirebaseCorePlugin) obj);
                break;
            case 7:
                FlutterFirebaseCorePlugin.optionsFromResource$lambda$0((Context) obj3, (C1246k) obj2, (FlutterFirebaseCorePlugin) obj);
                break;
            case 8:
                ((WebViewClientProxyApi.WebViewClientImpl) obj3).lambda$shouldOverrideUrlLoading$9((WebView) obj2, (WebResourceRequest) obj);
                break;
            case 9:
                p224o2.a aVar3 = ((p162k3.a) obj3).f31032d;
                if (aVar3 != null) {
                    aVar3.a((String) obj2, (Exception) obj);
                }
                break;
            case 10:
                p224o2.a aVar4 = ((p162k3.a) obj3).f31032d;
                if (aVar4 != null) {
                    String str = (String) obj2;
                    Intrinsics.c(str);
                    aVar4.d(str, (Z2.c) obj);
                }
                break;
            case 11:
                ((p162k3.c) obj3).f31041b.b((String) obj2, (Z2.c) obj);
                break;
            default:
                com.onesignal.core.internal.application.impl.a.C0298a c0298a = com.onesignal.core.internal.application.impl.a.f25769m;
                com.onesignal.core.internal.application.impl.a self = (com.onesignal.core.internal.application.impl.a) obj3;
                Intrinsics.checkNotNullParameter(self, "$self");
                Runnable runnable = (Runnable) obj2;
                Intrinsics.checkNotNullParameter(runnable, "$runnable");
                com.onesignal.core.internal.application.impl.a this$0 = (com.onesignal.core.internal.application.impl.a) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                self.j(new p231o9.a(self, runnable, this$0));
                break;
        }
    }
}
