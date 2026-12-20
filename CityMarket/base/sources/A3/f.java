package A3;

import E.L;
import H1.m;
import N.H;
import N.I;
import N.J;
import N.S;
import N1.G;
import O.A;
import O.D;
import Q.q;
import W.j;
import W.k;
import W.t;
import W1.u;
import X4.p;
import X4.r;
import android.app.job.JobParameters;
import android.content.ClipData;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.AssetManager;
import android.util.Range;
import android.view.Surface;
import androidx.camera.core.C1415c;
import androidx.camera.core.C1423j;
import androidx.camera.core.C1424k;
import androidx.camera.core.C1425l;
import androidx.camera.core.U;
import androidx.camera.core.V;
import androidx.camera.core.h0;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.m0;
import androidx.camera.core.y0;
import androidx.fragment.app.SpecialEffectsController;
import com.appsflyer.internal.AFj1sSDK;
import com.emarsys.mobileengage.iam.jsbridge.JSCommandFactory;
import com.google.android.datatransport.Priority;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.common.util.concurrent.AggregateFuture;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.l;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.huawei.hms.api.ConnectionResult;
import io.flutter.Build;
import io.flutter.FlutterInjector;
import io.flutter.embedding.engine.dart.DartExecutor;
import io.flutter.view.FlutterCallbackInformation;
import java.lang.reflect.Proxy;
import java.util.HashMap;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Logger;
import org.json.JSONException;
import org.json.JSONObject;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f108b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f109c;

    public /* synthetic */ f(int i10, Object obj, Object obj2) {
        this.f107a = i10;
        this.f108b = obj;
        this.f109c = obj2;
    }

    public /* synthetic */ f(k kVar, j jVar, h0.b.a aVar) {
        this.f107a = 13;
        this.f108b = kVar;
        this.f109c = aVar;
    }

    public /* synthetic */ f(l lVar, ListenableFuture listenableFuture, int i10) {
        this.f107a = 25;
        this.f108b = lVar;
        this.f109c = listenableFuture;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        int i10 = 6;
        int i11 = 1;
        String str = null;
        Object[] objArr = 0;
        switch (this.f107a) {
            case 0:
                int i12 = h.f112e;
                String strFindAppBundlePath = FlutterInjector.instance().flutterLoader().findAppBundlePath();
                Intrinsics.checkNotNullExpressionValue(strFindAppBundlePath, "findAppBundlePath(...)");
                h hVar = (h) this.f108b;
                AssetManager assets = hVar.f113a.getAssets();
                Intrinsics.checkNotNullExpressionValue(assets, "getAssets(...)");
                long j10 = ((SharedPreferences) this.f109c).getLong("callback_handle", 0L);
                if (j10 != 0) {
                    DartExecutor.DartCallback dartCallback = new DartExecutor.DartCallback(assets, strFindAppBundlePath, FlutterCallbackInformation.lookupCallbackInformation(j10));
                    D3.b.f1138a.getClass();
                    D3.b.a().post(new f(i11, hVar, dartCallback));
                    return;
                } else {
                    f3.d.a aVar = p083f3.d.f27256h;
                    p098g3.b bVar = new p098g3.b(new RuntimeException("callbackHandle was 0 in FlutterBackgroundExecutor"), str, 2, objArr == true ? 1 : 0);
                    aVar.getClass();
                    f3.d.a.b(bVar);
                    return;
                }
            case 1:
                DartExecutor dartExecutor = ((h) this.f108b).f116d;
                if (dartExecutor != null) {
                    dartExecutor.executeDartCallback((DartExecutor.DartCallback) this.f109c);
                    return;
                } else {
                    Intrinsics.l("executor");
                    throw null;
                }
            case 2:
                B7.c cVar = (B7.c) this.f108b;
                cVar.getClass();
                try {
                    U4.i<CrashlyticsReport> iVar = cVar.f500h;
                    Priority priority = Priority.HIGHEST;
                    if (iVar instanceof p) {
                        r.a().f9423d.a(((p) iVar).f9414a.e(priority), 1);
                    } else {
                        p021b5.a.d("ForcedSender", "Expected instance of `TransportImpl`, got `%s`.", iVar);
                    }
                    break;
                } catch (Exception unused) {
                }
                ((CountDownLatch) this.f109c).countDown();
                return;
            case 3:
                int i13 = I4.b.f2915a;
                HashMap mapA = ((K8.d) this.f109c).a();
                Intrinsics.checkNotNullExpressionValue(mapA, "getDataOfMap(...)");
                p290s4.f.a((Context) this.f108b, mapA, ((p193m3.j) W3.b.a()).i(), ((p193m3.j) W3.b.a()).l(), ((p193m3.j) W3.b.a()).K(), ((p193m3.j) W3.b.a()).F());
                return;
            case 4:
                ((J2.a) this.f108b).f3391a.a((Runnable) this.f109c);
                return;
            case 5:
                androidx.window.layout.adapter.sidecar.b.c this$0 = (androidx.window.layout.adapter.sidecar.b.c) this.f108b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                m newLayoutInfo = (m) this.f109c;
                Intrinsics.checkNotNullParameter(newLayoutInfo, "$newLayoutInfo");
                this$0.f16014c.accept(newLayoutInfo);
                return;
            case 6:
                H h10 = (H) this.f108b;
                H.b bVar2 = (H.b) this.f109c;
                I iB = bVar2.b();
                try {
                    if (h10.f4720e.f4796d.size() <= 1) {
                        i11 = 0;
                    }
                    I iB2 = bVar2.b();
                    if (iB2.f4734c == null && iB2.f4735d == null) {
                        androidx.camera.core.impl.utils.executor.a.d().execute(new d(i10, iB, h10.b(bVar2)));
                    } else {
                        U.i iVarC = h10.c(bVar2);
                        if (i11 == 0 || iB.f4733b.l()) {
                            androidx.camera.core.impl.utils.executor.a.d().execute(new f(7, iB, iVarC));
                        }
                    }
                    return;
                } catch (V e10) {
                    androidx.camera.core.impl.utils.executor.a.d().execute(new c(i10, iB, e10));
                    return;
                } catch (OutOfMemoryError e11) {
                    androidx.camera.core.impl.utils.executor.a.d().execute(new c(i10, iB, new V(0, "Processing failed due to low memory.", e11)));
                    return;
                } catch (RuntimeException e12) {
                    androidx.camera.core.impl.utils.executor.a.d().execute(new c(i10, iB, new V(0, "Processing failed.", e12)));
                    return;
                }
            case 7:
                StringBuilder sb2 = new StringBuilder("onFinalResult(OutputFileResults): request ID = ");
                I i14 = (I) this.f108b;
                sb2.append(i14.f4732a);
                h0.d("ProcessingRequest", sb2.toString());
                J j11 = (J) i14.f4740i;
                j11.getClass();
                q.a();
                if (j11.f4751g) {
                    return;
                }
                D0.f.g("onImageCaptured() must be called before onFinalResult()", j11.f4747c.f28629b.isDone());
                j11.a();
                S s10 = j11.f4745a;
                s10.a().execute(new d(8, s10, (U.i) this.f109c));
                return;
            case 8:
                G g10 = (G) this.f108b;
                androidx.work.impl.utils.futures.b bVar3 = (androidx.work.impl.utils.futures.b) this.f109c;
                if (g10.f4913q.f16131a instanceof androidx.work.impl.utils.futures.a.c) {
                    bVar3.cancel(true);
                    return;
                }
                return;
            case 9:
                int i15 = A.f5247p;
                ((A.b) this.f108b).f5263a.b((Set) this.f109c);
                return;
            case 10:
                D d10 = (D) this.f108b;
                CameraInternal cameraInternal = (CameraInternal) this.f109c;
                synchronized (d10.f5272a) {
                    try {
                        d10.f5274c.remove(cameraInternal);
                        if (d10.f5274c.isEmpty()) {
                            d10.f5276e.getClass();
                            d10.f5276e.a(null);
                            d10.f5276e = null;
                            d10.f5275d = null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
            case 11:
                ((U2.b) this.f108b).f8283c.add((p019b3.a) this.f109c);
                return;
            case 12:
                ((W.h) this.f108b).f8649k.add((W.a) this.f109c);
                return;
            case 13:
                h0.b.a aVar2 = (h0.b.a) this.f109c;
                k kVar = (k) this.f108b;
                kVar.getClass();
                try {
                    aVar2.a(kVar.f8653b.a());
                    return;
                } catch (m0 e13) {
                    kVar.f8654c.accept(e13);
                    aVar2.c(e13);
                    return;
                }
            case 14:
                t tVar = (t) this.f108b;
                tVar.getClass();
                ((D0.a) ((AtomicReference) this.f109c).get()).accept(new C1423j(0, tVar));
                return;
            case 15:
                u uVar = (u) this.f108b;
                androidx.work.impl.utils.futures.b bVar4 = (androidx.work.impl.utils.futures.b) this.f109c;
                if (uVar.f8780a.f16131a instanceof androidx.work.impl.utils.futures.a.c) {
                    bVar4.cancel(true);
                    return;
                } else {
                    bVar4.m(uVar.f8783d.getForegroundInfoAsync());
                    return;
                }
            case 16:
                ((X8.b.a) this.f108b).f9612a.success(this.f109c);
                return;
            case 17:
                ((androidx.camera.camera2.pipe.t.a) this.f108b).j((L) this.f109c);
                return;
            case 18:
                ((androidx.camera.camera2.pipe.t.a) this.f108b).M((androidx.camera.camera2.pipe.t) this.f109c);
                return;
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                C1415c c1415c = (C1415c) this.f108b;
                c1415c.getClass();
                ((O.S.a) this.f109c).d(c1415c);
                return;
            case 20:
                Range<Integer> range = y0.f13977o;
                ((D.e) this.f108b).b((C1425l) this.f109c);
                return;
            case 21:
                Range<Integer> range2 = y0.f13977o;
                ((D0.a) this.f108b).accept(new C1424k(4, (Surface) this.f109c));
                return;
            case Build.API_LEVELS.API_22 /* 22 */:
                SpecialEffectsController.a aVar3 = SpecialEffectsController.f14960g;
                SpecialEffectsController this$1 = (SpecialEffectsController) this.f108b;
                Intrinsics.checkNotNullParameter(this$1, "this$0");
                SpecialEffectsController.c operation = (SpecialEffectsController.c) this.f109c;
                Intrinsics.checkNotNullParameter(operation, "$operation");
                this$1.f14962b.remove(operation);
                this$1.f14963c.remove(operation);
                return;
            case Build.API_LEVELS.API_23 /* 23 */:
                p020b4.a aVar4 = (p020b4.a) this.f108b;
                if (aVar4.f16230b.get() != null) {
                    Y3.c cVar2 = aVar4.f16229a;
                    Object objNewProxyInstance = Proxy.newProxyInstance(cVar2.getClass().getClassLoader(), cVar2.getClass().getInterfaces(), new p256q2.d(cVar2));
                    if (objNewProxyInstance == null) {
                        throw new NullPointerException("null cannot be cast to non-null type com.emarsys.mobileengage.event.EventServiceInternal");
                    }
                    Y3.c cVar3 = (Y3.c) objNewProxyInstance;
                    Object objNewProxyInstance2 = Proxy.newProxyInstance(cVar3.getClass().getClassLoader(), cVar3.getClass().getInterfaces(), new p256q2.b(cVar3, (J2.a) this.f109c, 5L));
                    if (objNewProxyInstance2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type com.emarsys.mobileengage.event.EventServiceInternal");
                    }
                    ((Y3.c) objNewProxyInstance2).g("app:start", null, null);
                }
                f3.d.a.c(p083f3.d.f27256h, new p098g3.a("app:start", null));
                return;
            case 24:
                AFj1sSDK.getMediationNetwork((AFj1sSDK) this.f108b, (Context) this.f109c);
                return;
            case 25:
                ListenableFuture listenableFuture = (ListenableFuture) this.f109c;
                Logger logger = AggregateFuture.f20976o;
                l lVar = (l) this.f108b;
                try {
                    if (!listenableFuture.isCancelled()) {
                        try {
                            com.google.common.util.concurrent.t.b(listenableFuture);
                        } catch (ExecutionException e14) {
                            lVar.t(e14.getCause());
                        } catch (Throwable th2) {
                            lVar.t(th2);
                        }
                        break;
                    } else {
                        lVar.f20977l = null;
                        lVar.cancel(false);
                    }
                    lVar.r(null);
                    return;
                } catch (Throwable th3) {
                    lVar.r(null);
                    throw th3;
                }
            case 26:
                p052d4.b bVar5 = (p052d4.b) this.f109c;
                bVar5.f26451c.getClass();
                bVar5.f26450b.add(new p115h4.a((String) this.f108b, System.currentTimeMillis()));
                return;
            case 27:
                int i16 = JobInfoSchedulerService.f17091a;
                ((JobInfoSchedulerService) this.f108b).jobFinished((JobParameters) this.f109c, false);
                return;
            case 28:
                String strA = p051d3.h.a("text", (JSONObject) this.f108b);
                if (strA != null) {
                    ((JSCommandFactory) this.f109c).f17015h.setPrimaryClip(ClipData.newPlainText("copiedFromInapp", strA));
                    return;
                }
                return;
            default:
                p076ec.i iVar2 = (p076ec.i) this.f108b;
                iVar2.getClass();
                p076ec.h hVar2 = (p076ec.h) this.f109c;
                hVar2.f26939b.run();
                iVar2.f26945f = hVar2;
                iVar2.f26944e.run();
                return;
        }
    }
}
