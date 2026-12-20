package androidx.camera.camera2.impl;

import A.C0521f;
import com.google.common.util.concurrent.ListenableFuture;
import kotlin.SynchronizedLazyImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3279g;
import p316te.C3304t;

/* JADX INFO: compiled from: ZoomControl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroidx/camera/camera2/impl/o1;", "Landroidx/camera/camera2/impl/R0;", "Ly/s;", "zoomCompat", "<init>", "(Ly/s;)V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class o1 implements R0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final p380y.s f12292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f12293b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f12294c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f12295d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f12296e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f12297f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public UseCaseCameraRequestControl f12298g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public C3304t f12299h;

    public o1(@NotNull p380y.s zoomCompat) {
        Intrinsics.checkNotNullParameter(zoomCompat, "zoomCompat");
        this.f12292a = zoomCompat;
        this.f12293b = zoomCompat.b();
        this.f12294c = zoomCompat.a();
        this.f12295d = kotlin.m.b(new C0521f(this, 9));
        this.f12296e = kotlin.m.b(new Ie.V(this, 7));
    }

    @Override // androidx.camera.camera2.impl.R0
    public final void a(@Nullable UseCaseCameraRequestControl useCaseCameraRequestControl) {
        this.f12298g = useCaseCameraRequestControl;
        androidx.camera.core.C0 c10 = (androidx.camera.core.C0) ((androidx.lifecycle.z) this.f12296e.getValue()).d();
        if (c10 == null) {
            c10 = (p364x.E) this.f12295d.getValue();
        }
        b(c10, false, this.f12297f || c10.getF37142a() != 1.0f);
        this.f12297f = true;
    }

    @NotNull
    public final ListenableFuture<Void> b(@NotNull androidx.camera.core.C0 zoomState, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(zoomState, "zoomState");
        C3304t c3304tB = C3279g.b();
        C3304t c3304t = this.f12299h;
        if (c3304t != null) {
            if (z10) {
                p183l7.i.k("Cancelled due to another zoom value being set.", c3304t);
            } else {
                p364x.t.c(c3304tB, c3304t);
            }
        }
        this.f12299h = c3304tB;
        boolean zB = Q.q.b();
        SynchronizedLazyImpl synchronizedLazyImpl = this.f12296e;
        if (zB) {
            ((androidx.lifecycle.z) synchronizedLazyImpl.getValue()).k(zoomState);
        } else {
            ((androidx.lifecycle.z) synchronizedLazyImpl.getValue()).l(zoomState);
        }
        UseCaseCameraRequestControl useCaseCameraRequestControl = this.f12298g;
        if (useCaseCameraRequestControl != null) {
            float f37142a = zoomState.getF37142a();
            p380y.s sVar = this.f12292a;
            p364x.t.c(z11 ? sVar.c(f37142a, useCaseCameraRequestControl) : sVar.e(useCaseCameraRequestControl), c3304tB);
        } else {
            p183l7.i.k("Camera is not active.", c3304tB);
        }
        Intrinsics.checkNotNullParameter(c3304tB, "<this>");
        h0.b.d dVarA = p111h0.b.a(new W7.e(9, c3304tB, "Job.asListenableFuture"));
        Intrinsics.checkNotNullExpressionValue(dVarA, "getFuture(...)");
        ListenableFuture<Void> listenableFutureD = R.g.d(dVarA);
        Intrinsics.checkNotNullExpressionValue(listenableFutureD, "nonCancellationPropagating(...)");
        return listenableFutureD;
    }

    @Override // androidx.camera.camera2.impl.R0
    public final void c() {
        b((p364x.E) this.f12295d.getValue(), true, true);
    }
}
