package O;

import W5.C1246k;
import android.app.Activity;
import android.content.Context;
import android.webkit.ClientCertRequest;
import android.webkit.WebView;
import androidx.camera.camera2.impl.C1322k;
import androidx.camera.core.CameraState;
import androidx.emoji2.text.EmojiCompatInitializer;
import androidx.fragment.app.C1467d;
import androidx.fragment.app.SpecialEffectsController;
import androidx.lifecycle.AbstractC1499w;
import com.appsflyer.internal.AFd1uSDK;
import io.flutter.plugins.firebase.analytics.FlutterFirebaseAnalyticsPlugin;
import io.flutter.plugins.firebase.core.FlutterFirebaseCorePlugin;
import io.flutter.plugins.webviewflutter.WebViewClientProxyApi;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadPoolExecutor;
import org.json.JSONObject;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: O.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0950a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5322b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5323c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f5324d;

    public /* synthetic */ RunnableC0950a(int i10, Object obj, Object obj2, Object obj3) {
        this.f5321a = i10;
        this.f5322b = obj;
        this.f5323c = obj2;
        this.f5324d = obj3;
    }

    public /* synthetic */ RunnableC0950a(AFd1uSDK aFd1uSDK, Throwable th, String str) {
        this.f5321a = 8;
        this.f5323c = aFd1uSDK;
        this.f5322b = th;
        this.f5324d = str;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC0969u interfaceC0969u;
        AbstractC1499w<CameraState> abstractC1499wQ;
        androidx.lifecycle.x.a<?> aVarC;
        P3.a aVarF;
        Object obj = null;
        switch (this.f5321a) {
            case 0:
                Throwable th = (Throwable) this.f5322b;
                AbstractC0951b.a aVar = (AbstractC0951b.a) this.f5323c;
                if (th != null) {
                    aVar.f5331b.onError(th);
                    return;
                } else {
                    aVar.f5331b.a((List) this.f5324d);
                    return;
                }
            case 1:
                ArrayList arrayList = (ArrayList) this.f5322b;
                androidx.lifecycle.A<? super CameraState> a10 = (androidx.lifecycle.A) this.f5323c;
                String str = (String) this.f5324d;
                int i10 = A.f5247p;
                try {
                    for (Object obj2 : arrayList) {
                        if (Intrinsics.a(((InterfaceC0969u) obj2).g(), str)) {
                            obj = obj2;
                            interfaceC0969u = (InterfaceC0969u) obj;
                            if (interfaceC0969u != null || (abstractC1499wQ = interfaceC0969u.q()) == null) {
                                return;
                            }
                            abstractC1499wQ.i(a10);
                            return;
                        }
                    }
                    interfaceC0969u = (InterfaceC0969u) obj;
                    if (interfaceC0969u != null) {
                        return;
                    } else {
                        return;
                    }
                } catch (IllegalArgumentException unused) {
                    return;
                }
            case 2:
                Q.n nVar = (Q.n) this.f5323c;
                AbstractC1499w<?> abstractC1499w = (AbstractC1499w) this.f5322b;
                if (abstractC1499w != null && (aVarC = nVar.f15346l.c(abstractC1499w)) != null) {
                    aVarC.f15347a.i(aVarC);
                }
                X x10 = new X(new D7.a(nVar, 3), 1);
                AbstractC1499w<?> abstractC1499w2 = (AbstractC1499w) this.f5324d;
                androidx.lifecycle.x.a aVar2 = new androidx.lifecycle.x.a(abstractC1499w2, x10);
                p285s.b<AbstractC1499w<?>, androidx.lifecycle.x.a<?>> bVar = nVar.f15346l;
                s.b.c<AbstractC1499w<?>, androidx.lifecycle.x.a<?>> cVarB = bVar.b(abstractC1499w2);
                if (cVarB != null) {
                    obj = cVarB.f35726b;
                } else {
                    s.b.c<K, V> cVar = new s.b.c<>(abstractC1499w2, aVar2);
                    bVar.f35724d++;
                    s.b.c<K, V> cVar2 = bVar.f35722b;
                    if (cVar2 == 0) {
                        bVar.f35721a = cVar;
                        bVar.f35722b = cVar;
                    } else {
                        cVar2.f35727c = cVar;
                        cVar.f35728d = cVar2;
                        bVar.f35722b = cVar;
                    }
                }
                androidx.lifecycle.x.a aVar3 = (androidx.lifecycle.x.a) obj;
                if (aVar3 != null && aVar3.f15348b != x10) {
                    throw new IllegalArgumentException("This source was already added with the different observer");
                }
                if (aVar3 == null && nVar.f15331c > 0) {
                    aVar2.f15347a.f(aVar2);
                    return;
                }
                return;
            case 3:
                EmojiCompatInitializer.b bVar2 = (EmojiCompatInitializer.b) this.f5322b;
                androidx.emoji2.text.d.i iVar = (androidx.emoji2.text.d.i) this.f5323c;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.f5324d;
                bVar2.getClass();
                try {
                    androidx.emoji2.text.g gVarA = androidx.emoji2.text.a.a(bVar2.f14839a);
                    if (gVarA == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    androidx.emoji2.text.g.b bVar3 = (androidx.emoji2.text.g.b) gVarA.f14858a;
                    synchronized (bVar3.f14885d) {
                        bVar3.f14887f = threadPoolExecutor;
                        break;
                    }
                    gVarA.f14858a.a(new androidx.emoji2.text.e(bVar2, iVar, threadPoolExecutor));
                    return;
                } catch (Throwable th2) {
                    iVar.a(th2);
                    threadPoolExecutor.shutdown();
                    return;
                }
            case 4:
                U2.b bVar4 = (U2.b) this.f5322b;
                C2.c<W2.b, C2.d> cVar3 = bVar4.f8282b;
                W2.b bVar5 = (W2.b) this.f5323c;
                cVar3.add(bVar5);
                bVar4.f8286f.c(bVar5, (p304t2.a) this.f5324d);
                bVar4.f8284d.run();
                return;
            case 5:
                ((W.v) this.f5322b).a((W.s) this.f5323c, (Map.Entry) this.f5324d);
                return;
            case 6:
                C1322k.a aVar4 = C1322k.f12233d;
                ((C1322k) this.f5323c).getClass();
                ((AbstractC0961l) this.f5322b).a(C1322k.d((E.L) this.f5324d));
                return;
            case 7:
                C1467d.g this$0 = (C1467d.g) this.f5324d;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                androidx.fragment.app.C.a(((SpecialEffectsController.Operation) this.f5322b).f14969c, ((SpecialEffectsController.Operation) this.f5323c).f14969c, this$0.f15034o, this$0.f15033n);
                return;
            case 8:
                AFd1uSDK.getMonetizationNetwork((AFd1uSDK) this.f5323c, (Throwable) this.f5322b, (String) this.f5324d);
                return;
            case 9:
                FlutterFirebaseAnalyticsPlugin.handleLogEvent$lambda$0((Map) this.f5322b, (FlutterFirebaseAnalyticsPlugin) this.f5323c, (C1246k) this.f5324d);
                return;
            case 10:
                FlutterFirebaseAnalyticsPlugin.handleSetUserId$lambda$0((FlutterFirebaseAnalyticsPlugin) this.f5322b, (String) this.f5323c, (C1246k) this.f5324d);
                return;
            case 11:
                FlutterFirebaseCorePlugin.initializeCore$lambda$0((Context) this.f5322b, (FlutterFirebaseCorePlugin) this.f5323c, (C1246k) this.f5324d);
                return;
            case 12:
                ((WebViewClientProxyApi.WebViewClientImpl) this.f5322b).lambda$onReceivedClientCertRequest$21((WebView) this.f5323c, (ClientCertRequest) this.f5324d);
                return;
            case 13:
                p162k3.a aVar5 = (p162k3.a) this.f5322b;
                p162k3.e eVar = aVar5.f31029a;
                if (eVar != null) {
                    eVar.unlock();
                }
                aVar5.f31031c.b(new K3.b(9, aVar5, (String) this.f5323c, (Exception) this.f5324d));
                return;
            case 14:
                ((p162k3.c) this.f5322b).f31041b.d((String) this.f5323c, (Z2.c) this.f5324d);
                return;
            default:
                int i11 = p193m3.j.f33243x1;
                JSONObject jSONObjectOptJSONObject = ((JSONObject) this.f5322b).optJSONObject("payload");
                p193m3.j jVar = (p193m3.j) this.f5323c;
                Activity activityA = jVar.h().a();
                String str2 = (String) this.f5324d;
                if (str2 == null || activityA == null || (aVarF = jVar.n().f()) == null) {
                    return;
                }
                aVarF.a(activityA, str2, jSONObjectOptJSONObject);
                return;
        }
    }
}
