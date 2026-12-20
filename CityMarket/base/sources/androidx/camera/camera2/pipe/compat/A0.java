package androidx.camera.camera2.pipe.compat;

import E0.C0584e;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.os.Build;
import android.view.Surface;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Camera2CaptureSequenceProcessor.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0087\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\u0002\b\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006\u0012\u0012\u0010\t\u001a\u000e\u0012\u0002\b\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006\u0012\u0012\u0010\n\u001a\u000e\u0012\u0002\b\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\u0006\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Landroidx/camera/camera2/pipe/compat/A0;", "LE/L;", "Landroidx/camera/camera2/pipe/compat/C0;", "cameraCaptureSessionWrapper", "Landroid/hardware/camera2/CaptureRequest;", "captureRequest", "", "", "defaultParameters", "graphParameters", "requiredParameters", "LE/Q;", "Landroid/view/Surface;", "streams", "LE/N;", "template", "", "repeating", "Landroidx/camera/camera2/pipe/t;", "request", "LE/M;", "requestNumber", "<init>", "(Landroidx/camera/camera2/pipe/compat/C0;Landroid/hardware/camera2/CaptureRequest;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;IZLandroidx/camera/camera2/pipe/t;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class A0 implements E.L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final C0 f12483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final CaptureRequest f12484b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Map<?, Object> f12485c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Map<?, Object> f12486d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Map<?, Object> f12487e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final Map<E.Q, Surface> f12488f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f12489g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final androidx.camera.camera2.pipe.t f12490h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f12491i;

    /* JADX WARN: Multi-variable type inference failed */
    private A0(C0 cameraCaptureSessionWrapper, CaptureRequest captureRequest, Map<?, ? extends Object> defaultParameters, Map<?, ? extends Object> graphParameters, Map<?, ? extends Object> requiredParameters, Map<E.Q, ? extends Surface> streams, int i10, boolean z10, androidx.camera.camera2.pipe.t request, long j10) {
        Intrinsics.checkNotNullParameter(cameraCaptureSessionWrapper, "cameraCaptureSessionWrapper");
        Intrinsics.checkNotNullParameter(captureRequest, "captureRequest");
        Intrinsics.checkNotNullParameter(defaultParameters, "defaultParameters");
        Intrinsics.checkNotNullParameter(graphParameters, "graphParameters");
        Intrinsics.checkNotNullParameter(requiredParameters, "requiredParameters");
        Intrinsics.checkNotNullParameter(streams, "streams");
        Intrinsics.checkNotNullParameter(request, "request");
        this.f12483a = cameraCaptureSessionWrapper;
        this.f12484b = captureRequest;
        this.f12485c = defaultParameters;
        this.f12486d = graphParameters;
        this.f12487e = requiredParameters;
        this.f12488f = streams;
        this.f12489g = z10;
        this.f12490h = request;
        this.f12491i = j10;
    }

    public /* synthetic */ A0(C0 c10, CaptureRequest captureRequest, Map map, Map map2, Map map3, Map map4, int i10, boolean z10, androidx.camera.camera2.pipe.t tVar, long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(c10, captureRequest, map, map2, map3, map4, i10, z10, tVar, j10);
    }

    @Override // E.L
    @NotNull
    /* JADX INFO: renamed from: L0, reason: from getter */
    public final androidx.camera.camera2.pipe.t getF12490h() {
        return this.f12490h;
    }

    @Override // E.L
    /* JADX INFO: renamed from: S, reason: from getter */
    public final boolean getF12489g() {
        return this.f12489g;
    }

    @Override // androidx.camera.camera2.pipe.q
    @Nullable
    public final <T> T a(@NotNull androidx.camera.camera2.pipe.q.a<T> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Map<?, Object> map = this.f12487e;
        if (map.containsKey(key)) {
            return (T) map.get(key);
        }
        androidx.camera.camera2.pipe.t tVar = this.f12490h;
        if (tVar.f13404c.containsKey(key)) {
            return (T) tVar.f13404c.get(key);
        }
        Map<?, Object> map2 = this.f12486d;
        return map2.containsKey(key) ? (T) map2.get(key) : (T) this.f12485c.get(key);
    }

    @Override // androidx.camera.camera2.pipe.q
    public final Object d(@NotNull androidx.camera.camera2.pipe.q.a key, O.q0 q0Var) {
        Intrinsics.checkNotNullParameter(key, "key");
        Object objA = a(key);
        return objA == null ? q0Var : objA;
    }

    @Override // E.L
    @NotNull
    public final Map<E.Q, Surface> f() {
        return this.f12488f;
    }

    @Override // E.U
    @Nullable
    public final <T> T l(@NotNull p174kotlin.reflect.c<T> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        p174kotlin.jvm.internal.K k10 = p174kotlin.jvm.internal.J.f31221a;
        if (Intrinsics.a(type, k10.b(CaptureRequest.class))) {
            T t10 = (T) this.f12484b;
            Intrinsics.d(t10, "null cannot be cast to non-null type T of androidx.camera.camera2.pipe.compat.Camera2RequestMetadata.unwrapAs");
            return t10;
        }
        boolean zA = Intrinsics.a(type, k10.b(CameraCaptureSession.class));
        C0 c10 = this.f12483a;
        if (zA) {
            T t11 = (T) c10.l(k10.b(CameraCaptureSession.class));
            if (t11 != null) {
                return t11;
            }
        } else if (Intrinsics.a(type, k10.b(C0584e.i()))) {
            if (Build.VERSION.SDK_INT < 31) {
                throw new IllegalStateException("Check failed.");
            }
            T t12 = (T) c10.l(k10.b(C0584e.i()));
            if (t12 != null) {
                return t12;
            }
        }
        return null;
    }

    @Override // E.L
    /* JADX INFO: renamed from: s0, reason: from getter */
    public final long getF12491i() {
        return this.f12491i;
    }
}
