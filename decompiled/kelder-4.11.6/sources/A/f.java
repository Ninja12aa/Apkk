package A;

import B.A0;
import B.B0;
import B.C0009c0;
import B.C0026n;
import B.C0036y;
import B.D0;
import B.E;
import B.E0;
import B.G;
import B.J;
import B.RunnableC0008c;
import B.RunnableC0035x;
import B.u0;
import C0.O;
import D.C0103r0;
import D.InterfaceC0086i0;
import D.InterfaceC0088j0;
import D.J0;
import D.M0;
import D.RunnableC0092l0;
import D.W;
import D.X;
import E2.p;
import H.n;
import H1.RunnableC0146c;
import M.h;
import N1.C0178t;
import O.i;
import V.K;
import X2.AbstractC0329u;
import X2.K3;
import android.content.Context;
import android.os.SystemClock;
import androidx.concurrent.futures.k;
import androidx.concurrent.futures.l;
import com.facebook.appevents.codeless.CodelessManager;
import com.facebook.appevents.codeless.ViewIndexingTrigger;
import com.facebook.appevents.internal.FileDownloadTask;
import com.facebook.appevents.ml.Model;
import com.facebook.appevents.ml.ModelManager;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.remoteconfig.internal.ConfigFetchHandler;
import com.google.firebase.remoteconfig.internal.ConfigRealtimeHttpClient;
import io.flutter.Build;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import k3.AbstractC1497j;
import k3.InterfaceC1489b;
import p2.EnumC1677c;
import t2.C1748h;
import t2.InterfaceC1746f;
import u.Q;
import u.e0;
import u.l0;
import u.w0;
import u2.InterfaceC1789b;

/* loaded from: classes.dex */
public final /* synthetic */ class f implements l, InterfaceC0086i0, FileDownloadTask.Callback, D0, H.a, ViewIndexingTrigger.OnShakeListener, InterfaceC1489b, InterfaceC1789b, InterfaceC1746f {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f17S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Object f18T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ Object f19U;

    public /* synthetic */ f(int i5, Object obj, Object obj2) {
        this.f17S = i5;
        this.f18T = obj;
        this.f19U = obj2;
    }

    @Override // u2.InterfaceC1789b
    public Object a() {
        switch (this.f17S) {
            case 17:
                C1748h c1748h = (C1748h) ((s2.g) this.f18T).f11735c;
                c1748h.getClass();
                Iterable iterable = (Iterable) this.f19U;
                if (iterable.iterator().hasNext()) {
                    c1748h.a().compileStatement("DELETE FROM events WHERE _id in " + C1748h.m(iterable)).execute();
                    break;
                }
                break;
            default:
                s2.g gVar = (s2.g) this.f18T;
                gVar.getClass();
                Iterator it = ((HashMap) this.f19U).entrySet().iterator();
                while (it.hasNext()) {
                    ((C1748h) gVar.f11741i).i(((Integer) r2.getValue()).intValue(), EnumC1677c.INVALID_PAYLOD, (String) ((Map.Entry) it.next()).getKey());
                }
                break;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0091 A[Catch: all -> 0x0119, TryCatch #0 {all -> 0x0119, blocks: (B:25:0x008b, B:27:0x0091, B:29:0x00a1, B:31:0x00ad), top: B:24:0x008b }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00cc  */
    @Override // t2.InterfaceC1746f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object apply(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 362
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: A.f.apply(java.lang.Object):java.lang.Object");
    }

    @Override // D.InterfaceC0086i0
    public void b(InterfaceC0088j0 interfaceC0088j0) {
        switch (this.f17S) {
            case 2:
                u0 u0Var = (u0) this.f18T;
                u0Var.getClass();
                ((InterfaceC0086i0) this.f19U).b(u0Var);
                break;
            default:
                C0009c0 c0009c0 = (C0009c0) this.f18T;
                c0009c0.getClass();
                ((InterfaceC0086i0) this.f19U).b(c0009c0);
                break;
        }
    }

    @Override // B.D0
    public void c(C0026n c0026n) {
        M.f fVar = (M.f) this.f18T;
        fVar.getClass();
        O.f fVar2 = O.f.f2783T;
        if (((E0) this.f19U).f82c.a() && c0026n.f237d) {
            fVar2 = O.f.f2784U;
        }
        h hVar = fVar.f2387S;
        i.d((AtomicBoolean) hVar.f2403d, true);
        i.c((Thread) hVar.f2405f);
        if (((O.f) hVar.f2412n) != fVar2) {
            hVar.f2412n = fVar2;
            hVar.m(hVar.f2402c);
        }
    }

    @Override // k3.InterfaceC1489b
    public Object g(AbstractC1497j abstractC1497j) {
        AbstractC1497j lambda$fetchIfCacheExpiredAndNotThrottled$3;
        AbstractC1497j lambda$fetchNowWithTypeAndAttemptNumber$1;
        AbstractC1497j lambda$beginRealtimeHttpStream$1;
        switch (this.f17S) {
            case 14:
                lambda$fetchIfCacheExpiredAndNotThrottled$3 = ((ConfigFetchHandler) this.f18T).lambda$fetchIfCacheExpiredAndNotThrottled$3((Date) this.f19U, abstractC1497j);
                return lambda$fetchIfCacheExpiredAndNotThrottled$3;
            case 15:
                lambda$fetchNowWithTypeAndAttemptNumber$1 = ((ConfigFetchHandler) this.f18T).lambda$fetchNowWithTypeAndAttemptNumber$1((HashMap) this.f19U, abstractC1497j);
                return lambda$fetchNowWithTypeAndAttemptNumber$1;
            default:
                lambda$beginRealtimeHttpStream$1 = ((ConfigRealtimeHttpClient) this.f18T).lambda$beginRealtimeHttpStream$1((AbstractC1497j) this.f19U, abstractC1497j);
                return lambda$beginRealtimeHttpStream$1;
        }
    }

    @Override // com.facebook.appevents.internal.FileDownloadTask.Callback
    public void onComplete(File file) {
        ModelManager.TaskHandler.Companion.execute$lambda$1$lambda$0((ModelManager.TaskHandler) this.f18T, (Model) this.f19U, file);
    }

    @Override // com.facebook.appevents.codeless.ViewIndexingTrigger.OnShakeListener
    public void onShake() {
        CodelessManager.onActivityResumed$lambda$0((C0178t) this.f18T, (String) this.f19U);
    }

    @Override // androidx.concurrent.futures.l
    public Object s(k kVar) {
        switch (this.f17S) {
            case 1:
                C0036y c0036y = (C0036y) this.f18T;
                c0036y.getClass();
                long elapsedRealtime = SystemClock.elapsedRealtime();
                Context context = (Context) this.f19U;
                Executor executor = c0036y.f312d;
                executor.execute(new RunnableC0035x(c0036y, context, executor, 1, kVar, elapsedRealtime));
                return "CameraX initInternal";
            case 3:
                E0 e02 = (E0) this.f18T;
                e02.getClass();
                ((AtomicReference) this.f19U).set(kVar);
                return "SurfaceRequest-surface-recreation(" + e02.hashCode() + ")";
            case 6:
                M.f fVar = (M.f) this.f18T;
                fVar.getClass();
                Map map = Collections.EMPTY_MAP;
                fVar.b(new RunnableC0092l0(fVar, (E) this.f19U, kVar), new RunnableC0146c(25));
                return "Init GlRenderer";
            case 8:
                N.e eVar = (N.e) this.f18T;
                eVar.getClass();
                Map map2 = Collections.EMPTY_MAP;
                eVar.b(new RunnableC0092l0(eVar, (E) this.f19U, kVar), new RunnableC0146c(25));
                return "Init GlRenderer";
            case 10:
                U.h this$0 = (U.h) this.f18T;
                C0036y c0036y2 = (C0036y) this.f19U;
                kotlin.jvm.internal.l.f(this$0, "this$0");
                synchronized (this$0.f3124a) {
                    H.d a3 = H.d.a(n.f1756U);
                    J j = new J(14, new O(2, c0036y2));
                    G.b a6 = AbstractC0329u.a();
                    a3.getClass();
                    H.l.a(H.l.j(a3, j, a6), new U.g(0, kVar, c0036y2), AbstractC0329u.a());
                }
                return "ProcessCameraProvider-initializeCameraX";
            case 11:
                ((V.O) this.f18T).getClass();
                Integer valueOf = Integer.valueOf(kVar.hashCode());
                M0 m0 = (M0) this.f19U;
                ((C0103r0) m0.f932b.f946g).f1006a.put("androidx.camera.video.VideoCapture.streamUpdate", valueOf);
                AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                K k6 = new K(atomicBoolean, kVar, m0);
                kVar.a(new RunnableC0092l0(atomicBoolean, m0, k6, 9), AbstractC0329u.a());
                m0.f932b.b(k6);
                return String.format("%s[0x%x]", "androidx.camera.video.VideoCapture.streamUpdate", Integer.valueOf(kVar.hashCode()));
            case Build.API_LEVELS.API_22 /* 22 */:
                Q q2 = (Q) this.f18T;
                q2.getClass();
                AbstractC0329u.d().execute(new io.flutter.plugins.firebase.crashlytics.c(q2, (AtomicReference) this.f19U, kVar, 7));
                return "OnScreenFlashStart";
            case 24:
                l0 l0Var = (l0) this.f18T;
                l0Var.getClass();
                l0Var.f12027b.execute(new io.flutter.plugins.firebase.crashlytics.c(l0Var, kVar, (G) this.f19U, 8));
                return "startFocusAndMetering";
            default:
                p pVar = (p) this.f18T;
                pVar.getClass();
                ((G.k) pVar.f1381c).execute(new io.flutter.plugins.firebase.crashlytics.c(pVar, kVar, (I.b) this.f19U, 9));
                return "setLinearZoom";
        }
    }

    public /* synthetic */ f(M.f fVar, E e6) {
        this.f17S = 6;
        Map map = Collections.EMPTY_MAP;
        this.f18T = fVar;
        this.f19U = e6;
    }

    public /* synthetic */ f(N.e eVar, E e6) {
        this.f17S = 8;
        Map map = Collections.EMPTY_MAP;
        this.f18T = eVar;
        this.f19U = e6;
    }

    @Override // H.a, t2.InterfaceC1746f
    public ListenableFuture apply(Object obj) {
        switch (this.f17S) {
            case 9:
                J0 j02 = (J0) this.f18T;
                j02.getClass();
                ArrayList arrayList = (ArrayList) this.f19U;
                Object obj2 = 100;
                try {
                    obj2 = ((D.O) arrayList.get(0)).f953b.f(D.O.j);
                } catch (IllegalArgumentException unused) {
                }
                Integer num = (Integer) obj2;
                Objects.requireNonNull(num);
                final int intValue = num.intValue();
                Object obj3 = 0;
                try {
                    obj3 = ((D.O) arrayList.get(0)).f953b.f(D.O.f950i);
                } catch (IllegalArgumentException unused2) {
                }
                Integer num2 = (Integer) obj3;
                Objects.requireNonNull(num2);
                final int intValue2 = num2.intValue();
                B0 b02 = ((Q.d) ((J) j02.f921d).f118T).f2901s;
                if (b02 != null) {
                    final M.f fVar = (M.f) b02.f63T;
                    return H.l.f(K3.a(new l() { // from class: M.e
                        @Override // androidx.concurrent.futures.l
                        public final Object s(androidx.concurrent.futures.k kVar) {
                            f fVar2 = f.this;
                            fVar2.getClass();
                            fVar2.b(new RunnableC0008c(20, fVar2, new a(intValue, intValue2, kVar)), new H.i(1, kVar));
                            return "DefaultSurfaceProcessor#snapshot";
                        }
                    }));
                }
                return new n(1, new Exception("Failed to take picture: pipeline is not ready."));
            case Build.API_LEVELS.API_21 /* 21 */:
                e0 e0Var = (e0) this.f18T;
                e0Var.a();
                ((A0) this.f19U).a();
                return e0Var.m();
            case Build.API_LEVELS.API_23 /* 23 */:
                Q q2 = (Q) this.f18T;
                q2.getClass();
                return K3.a(new H.e((androidx.concurrent.futures.n) this.f19U, q2.f11906c, TimeUnit.SECONDS.toMillis(3L), 1));
            default:
                List list = (List) obj;
                w0 w0Var = (w0) this.f18T;
                w0Var.getClass();
                B5.a.b("SyncCaptureSessionBase", "[" + w0Var + "] getSurface done with results: " + list);
                if (list.isEmpty()) {
                    return new n(1, new IllegalArgumentException("Unable to open capture session without surfaces"));
                }
                if (list.contains(null)) {
                    return new n(1, new W("Surface closed", (X) ((ArrayList) this.f19U).get(list.indexOf(null))));
                }
                return H.l.e(list);
        }
    }
}
