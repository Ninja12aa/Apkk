package A3;

import E.L;
import N.J;
import N.S;
import O.K;
import O.Y;
import O.c0;
import Q.q;
import V1.k;
import W.l;
import W.m;
import W.s;
import W.w;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCaptureSession;
import android.os.Process;
import android.os.StrictMode;
import android.util.Log;
import android.util.Range;
import android.util.Size;
import android.view.Surface;
import androidx.camera.camera2.impl.C1322k;
import androidx.camera.camera2.impl.m1;
import androidx.camera.camera2.pipe.t;
import androidx.camera.core.C1424k;
import androidx.camera.core.C1425l;
import androidx.camera.core.CameraX;
import androidx.camera.core.InterfaceC1414b0;
import androidx.camera.core.V;
import androidx.camera.core.g0;
import androidx.camera.core.h0;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.l0;
import androidx.camera.core.m0;
import androidx.camera.core.processing.util.GLUtils;
import androidx.camera.core.r;
import androidx.camera.core.w0;
import androidx.camera.core.y0;
import androidx.fragment.app.C1467d;
import androidx.fragment.app.SpecialEffectsController;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import com.google.common.collect.AbstractC2394s;
import com.google.common.util.concurrent.AggregateFuture;
import com.google.firebase.concurrent.j;
import com.huawei.hms.api.ConnectionResult;
import io.flutter.Build;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.embedding.engine.dart.DartExecutor;
import io.flutter.plugin.common.MethodChannel;
import java.io.IOException;
import java.lang.reflect.Proxy;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.logging.Logger;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.I;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.G;
import p316te.H;
import p364x.n;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f98a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f99b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f100c;

    public /* synthetic */ c(int i10, Object obj, Object obj2) {
        this.f98a = i10;
        this.f99b = obj;
        this.f100c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() throws Exception {
        C1425l c1425l;
        boolean z10 = false;
        int i10 = 1;
        switch (this.f98a) {
            case 0:
                Throwable th = (Throwable) this.f100c;
                ((MethodChannel.Result) this.f99b).error("EMARSYS_SDK_ERROR", th.getMessage(), th);
                return;
            case 1:
                int i11 = h.f112e;
                h hVar = (h) this.f99b;
                FlutterEngine flutterEngine = new FlutterEngine(hVar.f113a);
                hVar.f114b = flutterEngine;
                DartExecutor dartExecutor = flutterEngine.getDartExecutor();
                Intrinsics.checkNotNullExpressionValue(dartExecutor, "getDartExecutor(...)");
                hVar.f116d = dartExecutor;
                if (dartExecutor == null) {
                    Intrinsics.l("executor");
                    throw null;
                }
                MethodChannel methodChannel = new MethodChannel(dartExecutor, "com.emarsys.background");
                g gVar = new g(hVar, z10 ? 1 : 0);
                D3.b.f1138a.getClass();
                methodChannel.setMethodCallHandler(new e(hVar.f113a, gVar, D3.b.a()));
                DartExecutor dartExecutor2 = hVar.f116d;
                if (dartExecutor2 != null) {
                    ((Function1) this.f100c).invoke(dartExecutor2);
                    return;
                } else {
                    Intrinsics.l("executor");
                    throw null;
                }
            case 2:
                H.b((G) ((I) this.f99b).f31220a);
                H.b((G) ((I) this.f100c).f31220a);
                return;
            case 3:
                K3.d.a((K3.d) this.f99b, (p163k4.a) this.f100c);
                return;
            case 4:
                N.H h10 = (N.H) this.f99b;
                N.H.b bVar = (N.H.b) this.f100c;
                N.I iB = bVar.b();
                try {
                    m mVar = (m) h10.f4721f.a(bVar);
                    int iE = mVar.e();
                    D0.f.a("Postview only supports to convert YUV, JPEG and JPEG_R format image to the postview output bitmap. Image format: " + iE, iE == 35 || iE == 256 || iE == 4101);
                    androidx.camera.core.impl.utils.executor.a.d().execute(new c(5, iB, (Bitmap) h10.f4728m.a(mVar)));
                    return;
                } catch (Exception e10) {
                    bVar.a().close();
                    h0.c("ProcessingNode", "process postview input packet failed.", e10);
                    return;
                }
            case 5:
                StringBuilder sb2 = new StringBuilder("onPostviewBitmapAvailable: request ID = ");
                N.I i12 = (N.I) this.f99b;
                sb2.append(i12.f4732a);
                h0.d("ProcessingRequest", sb2.toString());
                J j10 = (J) i12.f4740i;
                j10.getClass();
                q.a();
                if (j10.f4751g) {
                    return;
                }
                S s10 = j10.f4745a;
                s10.a().execute(new C6.h(s10, (Bitmap) this.f100c));
                return;
            case 6:
                StringBuilder sb3 = new StringBuilder("onProcessFailure: request ID = ");
                N.I i13 = (N.I) this.f99b;
                sb3.append(i13.f4732a);
                String string = sb3.toString();
                V v10 = (V) this.f100c;
                h0.g("ProcessingRequest", string, v10);
                J j11 = (J) i13.f4740i;
                j11.getClass();
                q.a();
                if (j11.f4751g) {
                    return;
                }
                D0.f.g("onImageCaptured() must be called before onFinalResult()", j11.f4747c.f28629b.isDone());
                j11.a();
                q.a();
                S s11 = j11.f4745a;
                s11.a().execute(new F6.m(6, s11, v10));
                return;
            case 7:
                Objects.requireNonNull(((S) this.f99b).d());
                Objects.requireNonNull((InterfaceC1414b0) this.f100c);
                return;
            case 8:
                String str = N1.q.f4941m;
                ((N1.q) this.f99b).b((k) this.f100c, false);
                return;
            case 9:
                K k10 = (K) this.f99b;
                String str2 = (String) this.f100c;
                Size size = K.f5290k;
                k10.getClass();
                try {
                    k10.f5298e.get();
                    k10.e(K.f5293n.decrementAndGet(), K.f5292m.get(), "Surface terminated");
                    return;
                } catch (Exception e11) {
                    h0.b("DeferrableSurface", "Unexpected surface termination for " + k10 + "\nStack Trace:\n" + str2);
                    synchronized (k10.f5294a) {
                        try {
                            throw new IllegalArgumentException(String.format("DeferrableSurface %s [closed: %b, use_count: %s] terminated with unexpected exception.", k10, Boolean.valueOf(k10.f5296c), Integer.valueOf(k10.f5295b)), e11);
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
            case 10:
                Y.a aVar = (Y.a) ((Y) this.f99b).f5315a.d();
                if (aVar == null) {
                    return;
                }
                Throwable th3 = aVar.f5319b;
                Object[] objArr = th3 == null ? 1 : 0;
                c0.a aVar2 = (c0.a) this.f100c;
                if (objArr == 0) {
                    th3.getClass();
                    aVar2.onError(th3);
                    return;
                } else {
                    if (th3 != null) {
                        throw new IllegalStateException("Result contains an error. Does not contain a value.");
                    }
                    aVar2.a(aVar.f5318a);
                    return;
                }
            case 11:
                List listenersList = (List) this.f99b;
                Intrinsics.checkNotNullParameter(listenersList, "$listenersList");
                T1.g this$0 = (T1.g) this.f100c;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Iterator it = listenersList.iterator();
                while (it.hasNext()) {
                    ((R1.a) it.next()).a(this$0.f7932e);
                }
                return;
            case 12:
                V3.a aVar3 = (V3.a) this.f99b;
                if (aVar3.f8494b.get() == null || !Intrinsics.a(aVar3.f8494b.get(), aVar3.f8495c.b())) {
                    T3.a aVar4 = aVar3.f8493a;
                    Object objNewProxyInstance = Proxy.newProxyInstance(aVar4.getClass().getClassLoader(), aVar4.getClass().getInterfaces(), new p256q2.d(aVar4));
                    if (objNewProxyInstance == null) {
                        throw new NullPointerException("null cannot be cast to non-null type com.emarsys.mobileengage.client.ClientServiceInternal");
                    }
                    T3.a aVar5 = (T3.a) objNewProxyInstance;
                    Object objNewProxyInstance2 = Proxy.newProxyInstance(aVar5.getClass().getClassLoader(), aVar5.getClass().getInterfaces(), new p256q2.b(aVar5, (J2.a) this.f100c, 5L));
                    if (objNewProxyInstance2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type com.emarsys.mobileengage.client.ClientServiceInternal");
                    }
                    ((T3.a) objNewProxyInstance2).a(null);
                    return;
                }
                return;
            case 13:
                final W.h hVar2 = (W.h) this.f99b;
                final y0 y0Var = (y0) this.f100c;
                hVar2.f8647i++;
                l lVar = hVar2.f8639a;
                GLUtils.d(lVar.f8655a, true);
                GLUtils.c(lVar.f8657c);
                final SurfaceTexture surfaceTexture = new SurfaceTexture(lVar.f8667m);
                surfaceTexture.setDefaultBufferSize(y0Var.f13979b.getWidth(), y0Var.f13979b.getHeight());
                final Surface surface = new Surface(surfaceTexture);
                androidx.camera.core.impl.utils.executor.c cVar = hVar2.f8641c;
                D.e eVar = new D.e(i10, hVar2, y0Var);
                synchronized (y0Var.f13978a) {
                    y0Var.f13990m = eVar;
                    y0Var.f13991n = cVar;
                    c1425l = y0Var.f13989l;
                    break;
                }
                if (c1425l != null) {
                    cVar.execute(new f(20, eVar, c1425l));
                }
                y0Var.a(surface, hVar2.f8641c, new D0.a() { // from class: W.g
                    @Override // D0.a
                    public final void accept(Object obj) {
                        h hVar3 = hVar2;
                        hVar3.getClass();
                        y0 y0Var2 = y0Var;
                        synchronized (y0Var2.f13978a) {
                            y0Var2.f13990m = null;
                            y0Var2.f13991n = null;
                        }
                        SurfaceTexture surfaceTexture2 = surfaceTexture;
                        surfaceTexture2.setOnFrameAvailableListener(null);
                        surfaceTexture2.release();
                        surface.release();
                        hVar3.f8647i--;
                        hVar3.d();
                    }
                });
                surfaceTexture.setOnFrameAvailableListener(hVar2, hVar2.f8642d);
                return;
            case 14:
                y0 y0Var2 = (y0) this.f100c;
                w wVar = (w) this.f99b;
                wVar.getClass();
                try {
                    wVar.f8717a.a(y0Var2);
                    return;
                } catch (m0 e12) {
                    h0.c("SurfaceProcessor", "Failed to setup SurfaceProcessor input.", e12);
                    wVar.f8719c.accept(e12);
                    return;
                }
            case 15:
                final X.h hVar3 = (X.h) this.f99b;
                androidx.camera.core.impl.utils.executor.c cVar2 = hVar3.f9225c;
                final w0 w0Var = (w0) this.f100c;
                Surface surfaceJ = w0Var.J(cVar2, new D0.a() { // from class: X.f
                    @Override // D0.a
                    public final void accept(Object obj) throws IOException {
                        h hVar4 = hVar3;
                        hVar4.getClass();
                        w0 w0Var2 = w0Var;
                        w0Var2.close();
                        Surface surface2 = (Surface) hVar4.f9230h.remove(w0Var2);
                        if (surface2 != null) {
                            c cVar3 = hVar4.f9223a;
                            GLUtils.d(cVar3.f8655a, true);
                            GLUtils.c(cVar3.f8657c);
                            cVar3.j(surface2, true);
                        }
                    }
                });
                hVar3.f9223a.g(surfaceJ);
                hVar3.f9230h.put(w0Var, surfaceJ);
                return;
            case 16:
                FragmentStrictMode fragmentStrictMode = FragmentStrictMode.f15128a;
                Z0.k violation = (Z0.k) this.f100c;
                Intrinsics.checkNotNullParameter(violation, "$violation");
                Log.e("FragmentStrictMode", "Policy violation with PENALTY_DEATH in " + ((String) this.f99b), violation);
                throw violation;
            case 17:
                C1322k.a aVar6 = C1322k.f12233d;
                ((n.a) this.f99b).f37259a.onCaptureSequenceAborted((CameraCaptureSession) this.f100c, -1);
                return;
            case 18:
                ((t.a) this.f99b).L((L) this.f100c);
                return;
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                Runnable runnable = (Runnable) this.f100c;
                ThreadLocal<Boolean> threadLocal = ((m1) this.f99b).f12273d;
                threadLocal.set(Boolean.TRUE);
                try {
                    runnable.run();
                    return;
                } finally {
                    threadLocal.remove();
                }
            case 20:
                CameraX cameraX = (CameraX) this.f99b;
                h0.b.a aVar7 = (h0.b.a) this.f100c;
                cameraX.f13443g.shutdown();
                if (cameraX.f13442f != null) {
                    Executor executor = cameraX.f13440d;
                    if (executor instanceof r) {
                        r rVar = (r) executor;
                        synchronized (rVar.f13937a) {
                            try {
                                if (!rVar.f13938b.isShutdown()) {
                                    rVar.f13938b.shutdown();
                                }
                            } catch (Throwable th4) {
                                throw th4;
                            }
                        }
                    }
                    cameraX.f13442f.quit();
                    break;
                }
                aVar7.a(null);
                return;
            case 21:
                l0 l0Var = (l0) this.f99b;
                s sVar = l0Var.f13884v;
                q.a();
                if (((CameraInternal) this.f100c) == l0Var.d()) {
                    sVar.e();
                    return;
                }
                return;
            case Build.API_LEVELS.API_22 /* 22 */:
                Range<Integer> range = y0.f13977o;
                ((D.e) this.f99b).b((C1425l) this.f100c);
                return;
            case Build.API_LEVELS.API_23 /* 23 */:
                Range<Integer> range2 = y0.f13977o;
                ((D0.a) this.f99b).accept(new C1424k(2, (Surface) this.f100c));
                return;
            case 24:
                SpecialEffectsController.Operation operation = (SpecialEffectsController.Operation) this.f99b;
                Intrinsics.checkNotNullParameter(operation, "$operation");
                C1467d.g this$1 = (C1467d.g) this.f100c;
                Intrinsics.checkNotNullParameter(this$1, "this$0");
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "Transition for operation " + operation + " has completed");
                }
                operation.c(this$1);
                return;
            case 25:
                HashSet hashSet = new HashSet();
                K.a aVar8 = (K.a) this.f99b;
                if (aVar8 != null) {
                    hashSet.addAll(aVar8.f4103a);
                }
                ((g0) this.f100c).f13955h.getClass();
                return;
            case 26:
                Logger logger = AggregateFuture.f20976o;
                ((com.google.common.util.concurrent.l) this.f99b).r((AbstractC2394s) this.f100c);
                return;
            case 27:
                com.google.firebase.concurrent.a aVar9 = (com.google.firebase.concurrent.a) this.f99b;
                Process.setThreadPriority(aVar9.f21431c);
                StrictMode.ThreadPolicy threadPolicy = aVar9.f21432d;
                if (threadPolicy != null) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
                ((Runnable) this.f100c).run();
                return;
            case 28:
                try {
                    ((Runnable) this.f99b).run();
                    return;
                } catch (Exception e13) {
                    j.a aVar10 = (j.a) this.f100c;
                    int i14 = j.f21463i;
                    j.this.r(e13);
                    return;
                }
            default:
                Callable callable = (Callable) this.f99b;
                j jVar = j.this;
                try {
                    Object objCall = callable.call();
                    int i15 = j.f21463i;
                    jVar.q(objCall);
                    return;
                } catch (Exception e14) {
                    int i16 = j.f21463i;
                    jVar.r(e14);
                    return;
                }
        }
    }
}
