package androidx.camera.camera2.impl;

import E0.C0584e;
import E0.C0585f;
import O.AbstractC0961l;
import O.RunnableC0950a;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import android.view.Surface;
import androidx.camera.camera2.pipe.compat.C1386n;
import androidx.camera.camera2.pipe.compat.C1388o;
import androidx.camera.core.impl.CameraCaptureFailure;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.SynchronizedLazyImpl;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.camera.camera2.impl.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraCallbackMap.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Landroidx/camera/camera2/impl/k;", "Landroidx/camera/camera2/pipe/t$a;", "<init>", "()V", "a", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1322k implements androidx.camera.camera2.pipe.t.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final a f12233d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f12234a = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f12235b = kotlin.m.b(new Je.k(2));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public volatile Map<AbstractC0961l, ? extends Executor> f12236c = p174kotlin.collections.I.f();

    /* JADX INFO: renamed from: androidx.camera.camera2.impl.k$a */
    /* JADX INFO: compiled from: CameraCallbackMap.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/camera/camera2/impl/k$a;", "", "<init>", "()V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static int d(E.L l9) {
        O.q0 q0Var = (O.q0) l9.a(O0.f11862a);
        Object obj = q0Var != null ? q0Var.f5405a.get("CAPTURE_CONFIG_ID_KEY") : null;
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    @Override // androidx.camera.camera2.pipe.t.a
    public final void D(@NotNull E.L requestMetadata, long j10, @NotNull C1386n result) {
        Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
        Intrinsics.checkNotNullParameter(result, "result");
        for (Map.Entry<AbstractC0961l, ? extends Executor> entry : this.f12236c.entrySet()) {
            AbstractC0961l key = entry.getKey();
            Executor value = entry.getValue();
            if (key instanceof x.n.a) {
                CameraCaptureSession cameraCaptureSessionC = c(requestMetadata);
                p174kotlin.jvm.internal.K k10 = p174kotlin.jvm.internal.J.f31221a;
                CaptureRequest captureRequest = (CaptureRequest) requestMetadata.l(k10.b(CaptureRequest.class));
                TotalCaptureResult totalCaptureResult = (TotalCaptureResult) result.l(k10.b(TotalCaptureResult.class));
                if (cameraCaptureSessionC != null && captureRequest != null && totalCaptureResult != null) {
                    value.execute(new U2.d((x.n.a) key, cameraCaptureSessionC, captureRequest, totalCaptureResult, 2));
                }
            } else {
                value.execute(new Cc.i(key, this, requestMetadata, new p364x.q(requestMetadata, j10, result, null), 1));
            }
        }
    }

    @Override // androidx.camera.camera2.pipe.t.a
    public final void M(@NotNull androidx.camera.camera2.pipe.t request) {
        Intrinsics.checkNotNullParameter(request, "request");
        for (Map.Entry<AbstractC0961l, ? extends Executor> entry : this.f12236c.entrySet()) {
            AbstractC0961l key = entry.getKey();
            Executor value = entry.getValue();
            Object obj = request.f13404c.get(O0.f11862a);
            O.q0 q0Var = obj instanceof O.q0 ? (O.q0) obj : null;
            Object obj2 = q0Var != null ? q0Var.f5405a.get("CAPTURE_CONFIG_ID_KEY") : null;
            Integer num = obj2 instanceof Integer ? (Integer) obj2 : null;
            value.execute(new RunnableC1314g(key, num != null ? num.intValue() : -1, 0));
        }
    }

    @Override // androidx.camera.camera2.pipe.t.a
    public final void S(@NotNull E.L requestMetadata, final long j10, final long j11) {
        Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
        for (Map.Entry<AbstractC0961l, ? extends Executor> entry : this.f12236c.entrySet()) {
            AbstractC0961l key = entry.getKey();
            Executor value = entry.getValue();
            if (key instanceof x.n.a) {
                final CameraCaptureSession cameraCaptureSessionC = c(requestMetadata);
                final CaptureRequest captureRequest = (CaptureRequest) requestMetadata.l(p174kotlin.jvm.internal.J.f31221a.b(CaptureRequest.class));
                if (cameraCaptureSessionC != null && captureRequest != null) {
                    final x.n.a aVar = (x.n.a) key;
                    value.execute(new Runnable() { // from class: androidx.camera.camera2.impl.d
                        @Override // java.lang.Runnable
                        public final void run() {
                            C1322k.a aVar2 = C1322k.f12233d;
                            aVar.f37259a.onCaptureStarted(cameraCaptureSessionC, captureRequest, j11, j10);
                        }
                    });
                }
            } else {
                value.execute(new K3.b(3, key, this, requestMetadata));
            }
        }
    }

    public final void a(@NotNull AbstractC0961l callback, @NotNull l1 executor) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(executor, "executor");
        if (this.f12236c.containsKey(callback)) {
            throw new IllegalStateException((callback + " was already registered!").toString());
        }
        synchronized (this.f12234a) {
            this.f12234a.put(callback, executor);
            this.f12236c = p174kotlin.collections.I.o(this.f12234a);
            Unit unit = Unit.f31176a;
        }
    }

    public final CameraCaptureSession c(E.L l9) {
        p174kotlin.jvm.internal.K k10 = p174kotlin.jvm.internal.J.f31221a;
        CameraCaptureSession cameraCaptureSession = (CameraCaptureSession) l9.l(k10.b(CameraCaptureSession.class));
        if (cameraCaptureSession != null) {
            return cameraCaptureSession;
        }
        if (Build.VERSION.SDK_INT < 31 || C0585f.g(l9.l(k10.b(C0584e.i()))) == null) {
            return null;
        }
        return (CameraCaptureSession) this.f12235b.getValue();
    }

    @Override // androidx.camera.camera2.pipe.t.a
    public final void e(@NotNull E.L requestMetadata, long j10, @NotNull E.K requestFailure) {
        Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
        Intrinsics.checkNotNullParameter(requestFailure, "requestFailure");
        for (Map.Entry<AbstractC0961l, ? extends Executor> entry : this.f12236c.entrySet()) {
            AbstractC0961l key = entry.getKey();
            Executor value = entry.getValue();
            if (key instanceof x.n.a) {
                CameraCaptureSession cameraCaptureSessionC = c(requestMetadata);
                p174kotlin.jvm.internal.K k10 = p174kotlin.jvm.internal.J.f31221a;
                CaptureRequest captureRequest = (CaptureRequest) requestMetadata.l(k10.b(CaptureRequest.class));
                CaptureFailure captureFailure = (CaptureFailure) requestFailure.l(k10.b(CaptureFailure.class));
                if (cameraCaptureSessionC != null && captureRequest != null && captureFailure != null) {
                    value.execute(new Cc.i((x.n.a) key, cameraCaptureSessionC, captureRequest, captureFailure, 2));
                }
            } else {
                value.execute(new Cc.e(key, this, requestMetadata, new CameraCaptureFailure(CameraCaptureFailure.Reason.ERROR), 5));
            }
        }
    }

    @Override // androidx.camera.camera2.pipe.t.a
    public final void j(@NotNull E.L requestMetadata) {
        Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
        for (Map.Entry<AbstractC0961l, ? extends Executor> entry : this.f12236c.entrySet()) {
            AbstractC0961l key = entry.getKey();
            Executor value = entry.getValue();
            if (key instanceof x.n.a) {
                p174kotlin.jvm.internal.K k10 = p174kotlin.jvm.internal.J.f31221a;
                CameraCaptureSession cameraCaptureSession = (CameraCaptureSession) requestMetadata.l(k10.b(CameraCaptureSession.class));
                CaptureRequest captureRequest = (CaptureRequest) requestMetadata.l(k10.b(CaptureRequest.class));
                if (cameraCaptureSession != null && captureRequest != null) {
                    value.execute(new A3.c(17, (x.n.a) key, cameraCaptureSession));
                }
            } else {
                value.execute(new RunnableC0950a(6, key, this, requestMetadata));
            }
        }
    }

    @Override // androidx.camera.camera2.pipe.t.a
    public final void l(@NotNull E.L requestMetadata, long j10, @NotNull C1388o captureResult) {
        Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
        Intrinsics.checkNotNullParameter(captureResult, "captureResult");
        for (Map.Entry<AbstractC0961l, ? extends Executor> entry : this.f12236c.entrySet()) {
            AbstractC0961l key = entry.getKey();
            Executor value = entry.getValue();
            if (key instanceof x.n.a) {
                p174kotlin.jvm.internal.K k10 = p174kotlin.jvm.internal.J.f31221a;
                CameraCaptureSession cameraCaptureSession = (CameraCaptureSession) requestMetadata.l(k10.b(CameraCaptureSession.class));
                CaptureRequest captureRequest = (CaptureRequest) requestMetadata.l(k10.b(CaptureRequest.class));
                CaptureResult captureResult2 = (CaptureResult) captureResult.l(k10.b(CaptureResult.class));
                if (cameraCaptureSession != null && captureRequest != null && captureResult2 != null) {
                    value.execute(new RunnableC1310e((x.n.a) key, cameraCaptureSession, captureRequest, captureResult2, 1));
                }
            }
        }
    }

    @Override // androidx.camera.camera2.pipe.t.a
    public final void m(@NotNull E.L requestMetadata, final long j10, int i10, int i11) {
        Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
        for (Map.Entry<AbstractC0961l, ? extends Executor> entry : this.f12236c.entrySet()) {
            AbstractC0961l key = entry.getKey();
            Executor value = entry.getValue();
            if (key instanceof x.n.a) {
                p174kotlin.jvm.internal.K k10 = p174kotlin.jvm.internal.J.f31221a;
                final CameraCaptureSession cameraCaptureSession = (CameraCaptureSession) requestMetadata.l(k10.b(CameraCaptureSession.class));
                final CaptureRequest captureRequest = (CaptureRequest) requestMetadata.l(k10.b(CaptureRequest.class));
                final Surface surface = requestMetadata.f().get(E.Q.a(i10));
                if (cameraCaptureSession != null && captureRequest != null && surface != null) {
                    final x.n.a aVar = (x.n.a) key;
                    value.execute(new Runnable() { // from class: androidx.camera.camera2.impl.i
                        @Override // java.lang.Runnable
                        public final void run() {
                            C1322k.a aVar2 = C1322k.f12233d;
                            CameraCaptureSession.CaptureCallback callback = aVar.f37259a;
                            int i12 = p380y.b.f37594a;
                            Intrinsics.checkNotNullParameter(callback, "callback");
                            CameraCaptureSession session = cameraCaptureSession;
                            Intrinsics.checkNotNullParameter(session, "session");
                            CaptureRequest request = captureRequest;
                            Intrinsics.checkNotNullParameter(request, "request");
                            Surface surface2 = surface;
                            Intrinsics.checkNotNullParameter(surface2, "surface");
                            callback.onCaptureBufferLost(session, request, surface2, j10);
                        }
                    });
                }
            }
        }
    }

    @Override // androidx.camera.camera2.pipe.t.a
    public final void o(@NotNull E.L requestMetadata, long j10) {
        Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
        for (Map.Entry<AbstractC0961l, ? extends Executor> entry : this.f12236c.entrySet()) {
            AbstractC0961l key = entry.getKey();
            Executor value = entry.getValue();
            if (key instanceof x.n.a) {
                CameraCaptureSession cameraCaptureSessionC = c(requestMetadata);
                CaptureRequest captureRequest = (CaptureRequest) requestMetadata.l(p174kotlin.jvm.internal.J.f31221a.b(CaptureRequest.class));
                if (cameraCaptureSessionC != null && captureRequest != null) {
                    value.execute(new RunnableC1320j((x.n.a) key, cameraCaptureSessionC, j10));
                }
            }
        }
    }

    @Override // androidx.camera.camera2.pipe.t.a
    public final void r(@NotNull E.L requestMetadata, int i10) {
        Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
        for (Map.Entry<AbstractC0961l, ? extends Executor> entry : this.f12236c.entrySet()) {
            AbstractC0961l key = entry.getKey();
            Executor value = entry.getValue();
            if (key instanceof x.n.a) {
                p174kotlin.jvm.internal.K k10 = p174kotlin.jvm.internal.J.f31221a;
                CameraCaptureSession cameraCaptureSession = (CameraCaptureSession) requestMetadata.l(k10.b(CameraCaptureSession.class));
                CaptureRequest captureRequest = (CaptureRequest) requestMetadata.l(k10.b(CaptureRequest.class));
                CaptureResult captureResult = (CaptureResult) requestMetadata.l(k10.b(CaptureResult.class));
                if (cameraCaptureSession != null && captureRequest != null && captureResult != null) {
                    value.execute(new RunnableC1310e((x.n.a) key, cameraCaptureSession, captureRequest, captureResult, 0));
                }
            } else {
                value.execute(new RunnableC1312f(key, this, requestMetadata, i10));
            }
        }
    }

    @Override // androidx.camera.camera2.pipe.t.a
    public final void w(@NotNull E.L requestMetadata, final long j10, final long j11) {
        Intrinsics.checkNotNullParameter(requestMetadata, "requestMetadata");
        if (Build.VERSION.SDK_INT < 34) {
            return;
        }
        for (Map.Entry<AbstractC0961l, ? extends Executor> entry : this.f12236c.entrySet()) {
            AbstractC0961l key = entry.getKey();
            Executor value = entry.getValue();
            if (key instanceof x.n.a) {
                p174kotlin.jvm.internal.K k10 = p174kotlin.jvm.internal.J.f31221a;
                final CameraCaptureSession cameraCaptureSession = (CameraCaptureSession) requestMetadata.l(k10.b(CameraCaptureSession.class));
                final CaptureRequest captureRequest = (CaptureRequest) requestMetadata.l(k10.b(CaptureRequest.class));
                if (cameraCaptureSession != null && captureRequest != null) {
                    final x.n.a aVar = (x.n.a) key;
                    value.execute(new Runnable() { // from class: androidx.camera.camera2.impl.h
                        @Override // java.lang.Runnable
                        public final void run() {
                            C1322k.a aVar2 = C1322k.f12233d;
                            CameraCaptureSession.CaptureCallback callback = aVar.f37259a;
                            int i10 = p380y.c.f37595a;
                            Intrinsics.checkNotNullParameter(callback, "callback");
                            CameraCaptureSession session = cameraCaptureSession;
                            Intrinsics.checkNotNullParameter(session, "session");
                            CaptureRequest request = captureRequest;
                            Intrinsics.checkNotNullParameter(request, "request");
                            callback.onReadoutStarted(session, request, j11, j10);
                        }
                    });
                }
            }
        }
    }
}
