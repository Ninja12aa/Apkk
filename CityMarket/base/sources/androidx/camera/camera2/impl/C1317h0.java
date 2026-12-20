package androidx.camera.camera2.impl;

import android.util.Range;
import android.util.Rational;
import androidx.camera.core.InterfaceC1427n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3279g;
import p316te.C3304t;

/* JADX INFO: renamed from: androidx.camera.camera2.impl.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EvCompControl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroidx/camera/camera2/impl/h0;", "Landroidx/camera/camera2/impl/R0;", "Ly/k;", "compat", "<init>", "(Ly/k;)V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1317h0 implements R0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final p380y.k f12198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public p364x.v f12199b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public UseCaseCameraRequestControl f12200c;

    public C1317h0(@NotNull p380y.k compat) {
        Intrinsics.checkNotNullParameter(compat, "compat");
        this.f12198a = compat;
        this.f12199b = new p364x.v(compat.c(), 0, compat.e(), compat.d());
    }

    @Override // androidx.camera.camera2.impl.R0
    public final void a(@Nullable UseCaseCameraRequestControl useCaseCameraRequestControl) {
        this.f12200c = useCaseCameraRequestControl;
        b(false);
    }

    @NotNull
    public final p316te.M b(boolean z10) {
        p380y.k kVar = this.f12198a;
        if (!kVar.c()) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("ExposureCompensation is not supported");
            C3304t c3304tB = C3279g.b();
            c3304tB.S(illegalArgumentException);
            return c3304tB;
        }
        if (!kVar.e().contains(0)) {
            IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException("Requested ExposureCompensation 0 is not within valid range [" + kVar.e().getUpper() + " .. " + kVar.e().getLower() + ']');
            C3304t c3304tB2 = C3279g.b();
            c3304tB2.S(illegalArgumentException2);
            return c3304tB2;
        }
        UseCaseCameraRequestControl useCaseCameraRequestControl = this.f12200c;
        if (useCaseCameraRequestControl == null) {
            InterfaceC1427n.a aVar = new InterfaceC1427n.a("Camera is not active.");
            kVar.a(aVar);
            C3304t c3304tB3 = C3279g.b();
            c3304tB3.S(aVar);
            return c3304tB3;
        }
        p364x.v vVar = this.f12199b;
        Range<Integer> range = vVar.f37287c;
        Intrinsics.checkNotNullParameter(range, "range");
        Rational step = vVar.f37288d;
        Intrinsics.checkNotNullParameter(step, "step");
        this.f12199b = new p364x.v(vVar.f37285a, 0, range, step);
        return kVar.b(useCaseCameraRequestControl, z10);
    }

    @Override // androidx.camera.camera2.impl.R0
    public final void c() {
        p364x.v vVar = this.f12199b;
        Range<Integer> range = vVar.f37287c;
        Intrinsics.checkNotNullParameter(range, "range");
        Rational step = vVar.f37288d;
        Intrinsics.checkNotNullParameter(step, "step");
        this.f12199b = new p364x.v(vVar.f37285a, 0, range, step);
        b(true);
    }
}
