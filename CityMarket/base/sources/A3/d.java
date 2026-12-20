package A3;

import E.L;
import F.E;
import N.H;
import N.J;
import N.Q;
import N.S;
import N3.k;
import O.A;
import O.C0972x;
import O.InterfaceC0969u;
import O.Y;
import O.c0;
import Q.q;
import W.w;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Trace;
import android.util.Range;
import android.util.Size;
import android.view.Surface;
import androidx.camera.camera2.pipe.t;
import androidx.camera.core.C;
import androidx.camera.core.C1424k;
import androidx.camera.core.InterfaceC1414b0;
import androidx.camera.core.U;
import androidx.camera.core.h0;
import androidx.camera.core.i0;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.l0;
import androidx.camera.core.m0;
import androidx.camera.core.processing.util.GLUtils;
import androidx.camera.core.r0;
import androidx.camera.core.w0;
import androidx.camera.core.y0;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import com.appsflyer.internal.AFi1aSDK;
import com.appsflyer.internal.AFj1ySDK;
import com.emarsys.common.feature.InnerFeature;
import com.emarsys.core.request.model.RequestMethod;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.crashlytics.internal.common.B;
import com.google.firebase.crashlytics.internal.common.C2449q;
import com.google.firebase.messaging.y;
import com.huawei.hms.api.ConnectionResult;
import com.medallia.digital.mobilesdk.W0;
import io.flutter.Build;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugins.firebase.crashlytics.FlutterFirebaseCrashlyticsPlugin;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import p174kotlin.Pair;
import p174kotlin.Unit;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.I;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p193m3.j;
import p357w7.o;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f102b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f103c;

    public /* synthetic */ d(int i10, Object obj, Object obj2) {
        this.f101a = i10;
        this.f102b = obj;
        this.f103c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() throws Exception {
        boolean zEquals = false;
        Object[] objArr = 0;
        switch (this.f101a) {
            case 0:
                ((MethodChannel.Result) this.f102b).success(this.f103c);
                return;
            case 1:
                FlutterFirebaseCrashlyticsPlugin.sendUnsentReports$lambda$0((Function1) this.f102b, (FlutterFirebaseCrashlyticsPlugin) this.f103c);
                return;
            case 2:
                ((EventChannel.EventSink) this.f102b).success((String) this.f103c);
                return;
            case 3:
                int i10 = I4.a.f2914a;
                HashMap mapT = ((y) this.f103c).t();
                Intrinsics.checkNotNullExpressionValue(mapT, "getData(...)");
                p290s4.f.a((Context) this.f102b, mapT, ((j) W3.b.a()).i(), ((j) W3.b.a()).l(), ((j) W3.b.a()).K(), ((j) W3.b.a()).F());
                return;
            case 4:
                K3.d dVar = (K3.d) this.f102b;
                String viewId = (String) this.f103c;
                dVar.f4161b = viewId;
                if (dVar.f4160a == null) {
                    p304t2.a aVar = dVar.f4164e;
                    if (aVar != null) {
                        aVar.a(new IllegalArgumentException("WebView can not be created, please try again later!"));
                        return;
                    }
                    return;
                }
                K3.a aVar2 = new K3.a(dVar, objArr == true ? 1 : 0);
                p242p4.a aVar3 = dVar.f4168i;
                aVar3.getClass();
                Intrinsics.checkNotNullParameter(viewId, "viewId");
                String applicationCode = aVar3.f();
                k kVar = aVar3.f34399a;
                W2.b.a aVar4 = new W2.b.a(kVar.f4997e, kVar.f4998f);
                aVar4.c(RequestMethod.POST);
                ArrayList clicks = aVar3.f34403e.c(new D2.a());
                p338v4.b bVar = p338v4.b.f36629a;
                Intrinsics.checkNotNullParameter(viewId, "viewId");
                Intrinsics.checkNotNullParameter(clicks, "clicks");
                Map<String, ? extends Object> payload = I.h(new Pair("viewIds", C2979o.c(viewId)), new Pair("clicks", p084f4.a.a(clicks)));
                Intrinsics.checkNotNullParameter(payload, "payload");
                aVar4.f8821c = payload;
                String strA = aVar3.f34401c.a();
                X3.a.f9333a.getClass();
                Intrinsics.checkNotNullParameter(applicationCode, "applicationCode");
                aVar4.e(strA + androidx.camera.camera2.pipe.internal.j.n(W0.f24417c, I2.a.c(InnerFeature.EVENT_SERVICE_V4) ? "v4" : "v3", "/apps/", applicationCode, "/inline-messages"));
                dVar.f4167h.c(aVar4.a(), new K3.c(dVar, aVar2));
                return;
            case 5:
                f block = new f(6, (H) this.f102b, (H.b) this.f103c);
                int i11 = C.f13434a;
                Intrinsics.checkNotNullParameter("processInputPacket", "label");
                Intrinsics.checkNotNullParameter(block, "block");
                p366x1.a.a("CX:processInputPacket");
                try {
                    block.run();
                    Unit unit = Unit.f31176a;
                    return;
                } finally {
                    Trace.endSection();
                }
            case 6:
                StringBuilder sb2 = new StringBuilder("onFinalResult(ImageProxy): request ID = ");
                N.I i12 = (N.I) this.f102b;
                sb2.append(i12.f4732a);
                h0.d("ProcessingRequest", sb2.toString());
                J j10 = (J) i12.f4740i;
                j10.getClass();
                q.a();
                boolean z10 = j10.f4751g;
                InterfaceC1414b0 interfaceC1414b0 = (InterfaceC1414b0) this.f103c;
                if (z10) {
                    interfaceC1414b0.close();
                    return;
                }
                D0.f.g("onImageCaptured() must be called before onFinalResult()", j10.f4747c.f28629b.isDone());
                j10.a();
                S s10 = j10.f4745a;
                s10.a().execute(new c(7, s10, interfaceC1414b0));
                return;
            case 7:
                ((Q) this.f102b).f4770e.remove((J) this.f103c);
                return;
            case 8:
                ((S) this.f102b).f();
                U.g gVar = null;
                Objects.requireNonNull(null);
                Objects.requireNonNull((U.i) this.f103c);
                gVar.b();
                return;
            case 9:
                int i13 = A.f5247p;
                ((A.b) this.f102b).f5263a.a((Set) this.f103c);
                return;
            case 10:
                int i14 = A.f5247p;
                ((CameraInternal) this.f102b).p().q().i((androidx.lifecycle.A) this.f103c);
                return;
            case 11:
                int i15 = A.f5247p;
                ((InterfaceC0969u) this.f102b).q().f((C0972x) this.f103c);
                return;
            case 12:
                Y.a aVar5 = (Y.a) ((Y) this.f102b).f5315a.d();
                h0.b.a aVar6 = (h0.b.a) this.f103c;
                if (aVar5 == null) {
                    aVar6.c(new IllegalStateException("Observable has not yet been initialized with a value."));
                    return;
                }
                Throwable th = aVar5.f5319b;
                if (th != null) {
                    th.getClass();
                    aVar6.c(th);
                    return;
                } else {
                    if (th != null) {
                        throw new IllegalStateException("Result contains an error. Does not contain a value.");
                    }
                    aVar6.a(aVar5.f5318a);
                    return;
                }
            case 13:
                c0.a aVar7 = (c0.a) ((Map.Entry) this.f102b).getKey();
                Y.a aVar8 = (Y.a) this.f103c;
                Throwable th2 = aVar8.f5319b;
                if (th2 != null) {
                    th2.getClass();
                    aVar7.onError(th2);
                    return;
                } else {
                    if (th2 != null) {
                        throw new IllegalStateException("Result contains an error. Does not contain a value.");
                    }
                    aVar7.a(aVar8.f5318a);
                    return;
                }
            case 14:
                E e10 = (E) this.f102b;
                CountDownLatch countDownLatch = (CountDownLatch) this.f103c;
                try {
                    e10.run();
                    return;
                } finally {
                    countDownLatch.countDown();
                }
            case 15:
                final W.h hVar = (W.h) this.f102b;
                androidx.camera.core.impl.utils.executor.c cVar = hVar.f8641c;
                final w0 w0Var = (w0) this.f103c;
                Surface surfaceJ = w0Var.J(cVar, new D0.a() { // from class: W.f
                    @Override // D0.a
                    public final void accept(Object obj) throws IOException {
                        h hVar2 = hVar;
                        hVar2.getClass();
                        w0 w0Var2 = w0Var;
                        w0Var2.close();
                        Surface surface = (Surface) hVar2.f8646h.remove(w0Var2);
                        if (surface != null) {
                            l lVar = hVar2.f8639a;
                            GLUtils.d(lVar.f8655a, true);
                            GLUtils.c(lVar.f8657c);
                            lVar.j(surface, true);
                        }
                    }
                });
                hVar.f8639a.g(surfaceJ);
                hVar.f8646h.put(w0Var, surfaceJ);
                return;
            case 16:
                w0 w0Var2 = (w0) this.f103c;
                w wVar = (w) this.f102b;
                wVar.getClass();
                try {
                    wVar.f8717a.b(w0Var2);
                    return;
                } catch (m0 e11) {
                    h0.c("SurfaceProcessor", "Failed to setup SurfaceProcessor output.", e11);
                    wVar.f8719c.accept(e11);
                    return;
                }
            case 17:
                final X.h hVar2 = (X.h) this.f102b;
                hVar2.f9227e++;
                y0 y0Var = (y0) this.f103c;
                X.c cVar2 = hVar2.f9223a;
                GLUtils.d(cVar2.f8655a, true);
                GLUtils.c(cVar2.f8657c);
                boolean z11 = y0Var.f13982e;
                final SurfaceTexture surfaceTexture = new SurfaceTexture(z11 ? cVar2.f9211n : cVar2.f9212o);
                Size size = y0Var.f13979b;
                surfaceTexture.setDefaultBufferSize(size.getWidth(), size.getHeight());
                final Surface surface = new Surface(surfaceTexture);
                y0Var.a(surface, hVar2.f9225c, new D0.a() { // from class: X.g
                    @Override // D0.a
                    public final void accept(Object obj) throws IOException {
                        h hVar3 = hVar2;
                        hVar3.getClass();
                        SurfaceTexture surfaceTexture2 = surfaceTexture;
                        surfaceTexture2.setOnFrameAvailableListener(null);
                        surfaceTexture2.release();
                        surface.release();
                        hVar3.f9227e--;
                        hVar3.d();
                    }
                });
                if (z11) {
                    hVar2.f9231i = surfaceTexture;
                    return;
                } else {
                    hVar2.f9232j = surfaceTexture;
                    surfaceTexture.setOnFrameAvailableListener(hVar2, hVar2.f9226d);
                    return;
                }
            case 18:
                ConstraintTrackingWorker this$0 = (ConstraintTrackingWorker) this.f102b;
                ListenableFuture<? extends androidx.work.k.a> innerFuture = (ListenableFuture) this.f103c;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(innerFuture, "$innerFuture");
                synchronized (this$0.f16155g) {
                    try {
                        if (this$0.f16156h) {
                            androidx.work.impl.utils.futures.b<androidx.work.k.a> future = this$0.f16157i;
                            Intrinsics.checkNotNullExpressionValue(future, "future");
                            String str = Y1.a.f9875a;
                            future.k(new androidx.work.k.a.b());
                        } else {
                            this$0.f16157i.m(innerFuture);
                        }
                        Unit unit2 = Unit.f31176a;
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                return;
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                ((p009a9.h) this.f102b).f10646a.success(this.f103c);
                return;
            case 20:
                ((t.a) this.f102b).k((L) this.f103c);
                return;
            case 21:
                ((Surface) this.f102b).release();
                ((SurfaceTexture) this.f103c).release();
                return;
            case Build.API_LEVELS.API_22 /* 22 */:
                androidx.camera.core.L.d dVar2 = androidx.camera.core.L.f13489A;
                ((r0) this.f102b).a();
                r0 r0Var = (r0) this.f103c;
                if (r0Var != null) {
                    r0Var.a();
                    return;
                }
                return;
            case Build.API_LEVELS.API_23 /* 23 */:
                i0 i0Var = (i0) this.f102b;
                i0Var.getClass();
                ((O.S.a) this.f103c).d(i0Var);
                return;
            case 24:
                l0.b bVar2 = l0.f13879z;
                ((l0.c) this.f102b).e((y0) this.f103c);
                return;
            case 25:
                Range<Integer> range = y0.f13977o;
                ((D0.a) this.f102b).accept(new C1424k(3, (Surface) this.f103c));
                return;
            case 26:
                ((AFi1aSDK) this.f102b).getRevenue((Context) this.f103c);
                return;
            case 27:
                AFj1ySDK.getCurrencyIso4217Code((AFj1ySDK) this.f102b, (Context) this.f103c);
                return;
            case 28:
                A7.c cVar3 = C2449q.f21596t;
                ((C2449q) this.f102b).e((String) this.f103c, Boolean.FALSE);
                return;
            default:
                B b10 = (B) this.f102b;
                String str2 = (String) this.f103c;
                o oVar = b10.f21483h.f21601d;
                oVar.getClass();
                String strA2 = p357w7.e.a(1024, str2);
                synchronized (oVar.f36864g) {
                    try {
                        String reference = oVar.f36864g.getReference();
                        if (strA2 != null) {
                            zEquals = strA2.equals(reference);
                        } else if (reference == null) {
                            zEquals = true;
                        }
                        if (zEquals) {
                            return;
                        }
                        oVar.f36864g.set(strA2, true);
                        oVar.f36859b.f36691b.a(new p163k4.b(oVar, 12));
                        return;
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
        }
    }
}
