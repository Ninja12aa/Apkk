package B2;

import C0.C0030x;
import C0.L;
import C0.c0;
import J5.AbstractServiceC0130h;
import J5.C0138p;
import O0.C0195f;
import O0.H;
import O0.InterfaceC0194e;
import R2.B;
import R2.C0248b;
import S0.J;
import S0.f0;
import X4.AbstractC0315o;
import X4.C0316p;
import Y4.C0329g;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.ClientCertRequest;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.messaging.FirebaseMessaging;
import d3.C0652a;
import e7.C0699k;
import e7.C0702n;
import e7.C0704p;
import g0.C0738k;
import g0.C0743p;
import g0.C0744q;
import g0.InterfaceC0735h;
import h2.C0779a;
import i7.C0822e;
import io.flutter.plugins.firebase.core.FlutterFirebasePluginRegistry;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.logging.Logger;
import l0.C0947f;
import l0.a0;
import o4.AbstractC1032b;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.parser.external.ExternalParser;
import org.apache.tika.utils.StringUtils;
import r2.AbstractC1198l;
import u7.C1313c;
import u7.C1323m;
import u7.C1336z;
import u7.V;
import v0.C1350M;
import x4.AbstractC1451L;
import x4.C1447H;
import x4.i0;

/* loaded from: classes.dex */
public final /* synthetic */ class j implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f331a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f332b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f333c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f334d;

    public /* synthetic */ j(C0652a c0652a, Y2.i iVar, f0 f0Var, Y2.h hVar) {
        this.f331a = 7;
        this.f334d = c0652a;
        this.f332b = iVar;
        this.f333c = hVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:151:0x03de A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Object obj;
        boolean z8;
        int i9 = 1;
        int i10 = 3;
        Object obj2 = null;
        switch (this.f331a) {
            case 0:
                o this$0 = (o) this.f334d;
                w wVar = (w) this.f332b;
                Runnable runnable = (Runnable) this.f333c;
                if (O2.a.b(o.class)) {
                    return;
                }
                try {
                    kotlin.jvm.internal.k.f(this$0, "this$0");
                    Class cls = this$0.f352f;
                    Object newProxyInstance = Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new l(this$0, wVar, runnable));
                    Class cls2 = this$0.f348b;
                    Method method = this$0.f356j;
                    if (!O2.a.b(this$0)) {
                        try {
                            obj2 = this$0.f347a;
                        } catch (Throwable th) {
                            O2.a.a(th, this$0);
                        }
                    }
                    x.p(cls2, method, obj2, wVar.f421a, newProxyInstance);
                    return;
                } catch (Throwable th2) {
                    O2.a.a(th2, o.class);
                    return;
                }
            case 1:
                p this$02 = (p) this.f334d;
                w wVar2 = (w) this.f332b;
                Runnable runnable2 = (Runnable) this.f333c;
                if (O2.a.b(p.class)) {
                    return;
                }
                try {
                    kotlin.jvm.internal.k.f(this$02, "this$0");
                    Class cls3 = this$02.f382o;
                    Object newProxyInstance2 = Proxy.newProxyInstance(cls3.getClassLoader(), new Class[]{cls3}, new n(this$02, new Object[]{wVar2, runnable2}, i9));
                    Class cls4 = this$02.f371b;
                    Method method2 = this$02.f384q;
                    if (!O2.a.b(this$02)) {
                        try {
                            obj = this$02.f370a;
                        } catch (Throwable th3) {
                            O2.a.a(th3, this$02);
                        }
                        Class cls5 = this$02.f380k;
                        if (!O2.a.b(this$02)) {
                            try {
                                obj2 = x.p(cls5, this$02.f386s, x.p(cls5, this$02.f387t, x.p(this$02.f378i, this$02.f385r, null, new Object[0]), wVar2.f421a), new Object[0]);
                            } catch (Throwable th4) {
                                O2.a.a(th4, this$02);
                            }
                        }
                        x.p(cls4, method2, obj, obj2, newProxyInstance2);
                        return;
                    }
                    obj = null;
                    Class cls52 = this$02.f380k;
                    if (!O2.a.b(this$02)) {
                    }
                    x.p(cls4, method2, obj, obj2, newProxyInstance2);
                    return;
                } catch (Throwable th5) {
                    O2.a.a(th5, p.class);
                    return;
                }
            case 2:
                c0 c0Var = (c0) this.f334d;
                c0Var.getClass();
                i0 f9 = ((C1447H) this.f332b).f();
                D0.f fVar = c0Var.f824c;
                L l = fVar.f1262t;
                l.getClass();
                com.google.crypto.tink.internal.r rVar = fVar.f1259d;
                rVar.getClass();
                rVar.f10777b = AbstractC1451L.D(f9);
                if (!f9.isEmpty()) {
                    rVar.f10780e = (J) f9.get(0);
                    J j9 = (J) this.f333c;
                    j9.getClass();
                    rVar.f10781f = j9;
                }
                if (((J) rVar.f10779d) == null) {
                    rVar.f10779d = com.google.crypto.tink.internal.r.h(l, (AbstractC1451L) rVar.f10777b, (J) rVar.f10780e, (C1350M) rVar.f10776a);
                }
                rVar.o(l.v());
                return;
            case 3:
                Intent intent = (Intent) this.f332b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f333c;
                AbstractServiceC0130h abstractServiceC0130h = (AbstractServiceC0130h) this.f334d;
                abstractServiceC0130h.getClass();
                try {
                    abstractServiceC0130h.b(intent);
                    return;
                } finally {
                    taskCompletionSource.setResult(null);
                }
            case 4:
                C0030x c0030x = ((C0195f) this.f334d).f4843c;
                String str = (String) this.f332b;
                O0.q qVar = (O0.q) c0030x.f1037b;
                qVar.f4916c = str;
                InterfaceC0194e interfaceC0194e = (InterfaceC0194e) this.f333c;
                H x8 = interfaceC0194e.x();
                O0.s sVar = qVar.f4917d;
                if (x8 != null) {
                    O0.n nVar = sVar.f4936d;
                    int f10 = interfaceC0194e.f();
                    nVar.f4906v.f4969c.put(Integer.valueOf(f10), x8);
                    sVar.f4932I = true;
                }
                sVar.g();
                return;
            case 5:
                C0248b this$03 = (C0248b) this.f334d;
                kotlin.jvm.internal.k.f(this$03, "this$0");
                R2.o oVar = (R2.o) this.f332b;
                Bundle bundle = (Bundle) this.f333c;
                try {
                    this$03.i(oVar, bundle);
                    this$03.q(oVar, bundle, null);
                    return;
                } catch (q2.m e9) {
                    this$03.q(oVar, null, e9);
                    return;
                }
            case 6:
                B this$04 = (B) this.f334d;
                kotlin.jvm.internal.k.f(this$04, "this$0");
                R2.o oVar2 = (R2.o) this.f332b;
                Bundle bundle2 = (Bundle) this.f333c;
                try {
                    this$04.i(oVar2, bundle2);
                    this$04.p(oVar2, bundle2);
                    return;
                } catch (q2.u e10) {
                    q2.p pVar = e10.f15582a;
                    this$04.o(oVar2, pVar.f15557d, pVar.a(), String.valueOf(pVar.f15555b));
                    return;
                } catch (q2.m e11) {
                    this$04.o(oVar2, null, e11.getMessage(), null);
                    return;
                }
            case 7:
                Y2.i iVar = (Y2.i) this.f332b;
                String str2 = iVar.f7864a;
                Y2.h hVar = (Y2.h) this.f333c;
                C0652a c0652a = (C0652a) this.f334d;
                c0652a.getClass();
                Logger logger = C0652a.f11434f;
                try {
                    Z2.g a2 = c0652a.f11437c.a(str2);
                    if (a2 == null) {
                        String str3 = "Transport backend '" + str2 + "' is not registered";
                        logger.warning(str3);
                        new IllegalArgumentException(str3);
                    } else {
                        ((f3.h) c0652a.f11439e).f(new C0138p(c0652a, iVar, ((W2.b) a2).a(hVar), i10));
                    }
                    return;
                } catch (Exception e12) {
                    logger.warning("Error scheduling event " + e12.getMessage());
                    return;
                }
            case 8:
                Boolean bool = (Boolean) this.f333c;
                AbstractC0315o a4 = C0699k.a((C0702n) this.f334d);
                C0704p c0704p = (C0704p) this.f332b;
                if (a4 == null) {
                    c0704p.a(AbstractC1198l.p());
                    return;
                }
                try {
                    c0704p.c(t2.c.y((C0316p) Tasks.await(FirebaseAuth.getInstance(Q4.i.g(((C0329g) a4).f7967c)).i(a4, bool.booleanValue()))));
                    return;
                } catch (Exception e13) {
                    c0704p.a(AbstractC1198l.v(e13));
                    return;
                }
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                Q4.i iVar2 = (Q4.i) this.f332b;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) this.f333c;
                HashMap hashMap = f7.d.f12017c;
                ((f7.d) this.f334d).getClass();
                try {
                    iVar2.b();
                    String str4 = iVar2.f5449b;
                    iVar2.b();
                    f7.f c3 = f7.d.c(iVar2.f5450c);
                    iVar2.b();
                    G5.a aVar = (G5.a) iVar2.f5454g.get();
                    synchronized (aVar) {
                        z8 = aVar.f2443d;
                    }
                    Boolean valueOf = Boolean.valueOf(z8);
                    Map map = (Map) Tasks.await(FlutterFirebasePluginRegistry.getPluginConstantsForFirebaseApp(iVar2));
                    f7.g gVar = new f7.g();
                    if (str4 == null) {
                        throw new IllegalStateException("Nonnull field \"name\" is null.");
                    }
                    gVar.f12034a = str4;
                    gVar.f12035b = c3;
                    gVar.f12036c = valueOf;
                    if (map == null) {
                        throw new IllegalStateException("Nonnull field \"pluginConstants\" is null.");
                    }
                    gVar.f12037d = map;
                    taskCompletionSource2.setResult(gVar);
                    return;
                } catch (Exception e14) {
                    taskCompletionSource2.setException(e14);
                    return;
                }
            case 10:
                u3.k kVar = (u3.k) this.f334d;
                AbstractC1032b abstractC1032b = (AbstractC1032b) this.f332b;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.f333c;
                kVar.getClass();
                try {
                    C0744q f11 = android.support.v4.media.session.b.f(kVar.f16552a);
                    if (f11 == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    C0743p c0743p = (C0743p) ((InterfaceC0735h) f11.f4690b);
                    synchronized (c0743p.f12075d) {
                        c0743p.f12077f = threadPoolExecutor;
                    }
                    ((InterfaceC0735h) f11.f4690b).a(new C0738k(abstractC1032b, threadPoolExecutor));
                    return;
                } catch (Throwable th6) {
                    abstractC1032b.I(th6);
                    threadPoolExecutor.shutdown();
                    return;
                }
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                Map map2 = (Map) this.f332b;
                TaskCompletionSource taskCompletionSource3 = (TaskCompletionSource) this.f333c;
                ((C0822e) this.f334d).getClass();
                try {
                    FirebaseMessaging c9 = FirebaseMessaging.c();
                    Object obj3 = map2.get("enabled");
                    Objects.requireNonNull(obj3);
                    c9.i(((Boolean) obj3).booleanValue());
                    C0779a c0779a = new C0779a();
                    c0779a.put("isAutoInitEnabled", Boolean.valueOf(c9.f10964e.b()));
                    taskCompletionSource3.setResult(c0779a);
                    return;
                } catch (Exception e15) {
                    taskCompletionSource3.setException(e15);
                    return;
                }
            case 12:
                ViewGroup container = (ViewGroup) this.f334d;
                kotlin.jvm.internal.k.f(container, "$container");
                C0947f this$05 = (C0947f) this.f333c;
                kotlin.jvm.internal.k.f(this$05, "this$0");
                container.endViewTransition((View) this.f332b);
                ((a0) this$05.f13906c.f10757a).c(this$05);
                return;
            case 13:
                ((ExternalParser) this.f334d).lambda$extractMetadata$2((InputStream) this.f332b, (Metadata) this.f333c);
                return;
            case 14:
                O7.k kVar2 = new O7.k(i10);
                V v9 = (V) this.f334d;
                C1323m c1323m = v9.f16633a;
                c1323m.getClass();
                WebView viewArg = (WebView) this.f332b;
                kotlin.jvm.internal.k.f(viewArg, "viewArg");
                ClientCertRequest requestArg = (ClientCertRequest) this.f333c;
                kotlin.jvm.internal.k.f(requestArg, "requestArg");
                C4.k kVar3 = c1323m.f16684a;
                kVar3.getClass();
                if (!((C1313c) kVar3.f1097b).d(v9)) {
                    h.e.n("missing-instance-error", "Callback to `WebViewClient.onReceivedClientCertRequest` failed because native instance was not in the instance manager.", StringUtils.EMPTY);
                    return;
                }
                new J5.B((Object) ((Z6.f) kVar3.f1096a), "dev.flutter.pigeon.webview_flutter_android.WebViewClient.onReceivedClientCertRequest", (Object) kVar3.n(), (Object) null, 16).E(y7.h.K(v9, viewArg, requestArg), new C1336z(kVar2, 22));
                return;
            default:
                O7.k kVar4 = new O7.k(i10);
                V v10 = (V) this.f334d;
                C1323m c1323m2 = v10.f16633a;
                c1323m2.getClass();
                WebView webViewArg = (WebView) this.f332b;
                kotlin.jvm.internal.k.f(webViewArg, "webViewArg");
                WebResourceRequest requestArg2 = (WebResourceRequest) this.f333c;
                kotlin.jvm.internal.k.f(requestArg2, "requestArg");
                C4.k kVar5 = c1323m2.f16684a;
                kVar5.getClass();
                if (!((C1313c) kVar5.f1097b).d(v10)) {
                    h.e.n("missing-instance-error", "Callback to `WebViewClient.requestLoading` failed because native instance was not in the instance manager.", StringUtils.EMPTY);
                    return;
                }
                new J5.B((Object) ((Z6.f) kVar5.f1096a), "dev.flutter.pigeon.webview_flutter_android.WebViewClient.requestLoading", (Object) kVar5.n(), (Object) null, 16).E(y7.h.K(v10, webViewArg, requestArg2), new C1336z(kVar4, 23));
                return;
        }
    }

    public /* synthetic */ j(Object obj, Object obj2, Object obj3, int i9) {
        this.f331a = i9;
        this.f334d = obj;
        this.f332b = obj2;
        this.f333c = obj3;
    }
}
