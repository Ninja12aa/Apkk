package p364x;

import A.C0521f;
import D.b;
import E.U;
import android.annotation.SuppressLint;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraMetadata;
import androidx.camera.camera2.impl.InterfaceC1334q;
import androidx.camera.camera2.pipe.g;
import androidx.camera.core.C0;
import androidx.camera.core.CameraState;
import androidx.camera.core.InterfaceC1433u;
import androidx.lifecycle.AbstractC1499w;
import kotlin.SynchronizedLazyImpl;
import kotlin.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.J;
import p174kotlin.jvm.internal.K;
import p174kotlin.reflect.c;
import p183l7.i;

/* JADX INFO: compiled from: PhysicalCameraInfoAdapter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lx/y;", "Landroidx/camera/core/u;", "LE/U;", "Landroidx/camera/camera2/impl/q;", "cameraProperties", "<init>", "(Landroidx/camera/camera2/impl/q;)V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"UnsafeOptInUsageError"})
public final class y implements InterfaceC1433u, U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final InterfaceC1334q f37294a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f37295b;

    public y(@NotNull InterfaceC1334q cameraProperties) {
        Intrinsics.checkNotNullParameter(cameraProperties, "cameraProperties");
        this.f37294a = cameraProperties;
        this.f37295b = m.b(new C0521f(this, 14));
    }

    @Override // androidx.camera.core.InterfaceC1433u
    public final boolean A() {
        throw new UnsupportedOperationException("Physical camera doesn't support this function");
    }

    @Override // androidx.camera.core.InterfaceC1433u
    @NotNull
    public final AbstractC1499w<C0> G() {
        throw new UnsupportedOperationException("Physical camera doesn't support this function");
    }

    @Override // androidx.camera.core.InterfaceC1433u
    public final int d() {
        return v(0);
    }

    @Override // androidx.camera.core.InterfaceC1433u
    @NotNull
    public final AbstractC1499w<Integer> h() {
        throw new UnsupportedOperationException("Physical camera doesn't support this function");
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [T, androidx.camera.camera2.impl.q, java.lang.Object] */
    @Override // E.U
    @Nullable
    public final <T> T l(@NotNull c<T> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        K k10 = J.f31221a;
        if (Intrinsics.a(type, k10.b(b.class))) {
            T t10 = (T) ((b) this.f37295b.getValue());
            Intrinsics.d(t10, "null cannot be cast to non-null type T of androidx.camera.camera2.adapter.PhysicalCameraInfoAdapter.unwrapAs");
            return t10;
        }
        boolean zA = Intrinsics.a(type, k10.b(InterfaceC1334q.class));
        ?? r10 = (T) this.f37294a;
        if (zA) {
            Intrinsics.d(r10, "null cannot be cast to non-null type T of androidx.camera.camera2.adapter.PhysicalCameraInfoAdapter.unwrapAs");
            return r10;
        }
        if (!Intrinsics.a(type, k10.b(CameraMetadata.class))) {
            return (T) r10.getF12302c().l(type);
        }
        T t11 = (T) r10.getF12302c();
        Intrinsics.d(t11, "null cannot be cast to non-null type T of androidx.camera.camera2.adapter.PhysicalCameraInfoAdapter.unwrapAs");
        return t11;
    }

    @Override // androidx.camera.core.InterfaceC1433u
    @NotNull
    public final AbstractC1499w<CameraState> q() {
        throw new UnsupportedOperationException("Physical camera doesn't support this function");
    }

    @Override // androidx.camera.core.InterfaceC1433u
    public final int s() {
        g f12302c = this.f37294a.getF12302c();
        CameraCharacteristics.Key LENS_FACING = CameraCharacteristics.LENS_FACING;
        Intrinsics.checkNotNullExpressionValue(LENS_FACING, "LENS_FACING");
        Object objL0 = f12302c.l0(LENS_FACING);
        Intrinsics.c(objL0);
        int iIntValue = ((Number) objL0).intValue();
        if (iIntValue == 0) {
            return 0;
        }
        if (iIntValue == 1) {
            return 1;
        }
        if (iIntValue == 2) {
            return 2;
        }
        throw new IllegalArgumentException(i.h("The specified lens facing integer ", iIntValue, " can not be recognized."));
    }

    @Override // androidx.camera.core.InterfaceC1433u
    public final int v(int i10) {
        g f12302c = this.f37294a.getF12302c();
        CameraCharacteristics.Key SENSOR_ORIENTATION = CameraCharacteristics.SENSOR_ORIENTATION;
        Intrinsics.checkNotNullExpressionValue(SENSOR_ORIENTATION, "SENSOR_ORIENTATION");
        Object objL0 = f12302c.l0(SENSOR_ORIENTATION);
        Intrinsics.c(objL0);
        return Q.c.a(Q.c.b(i10), ((Number) objL0).intValue(), 1 == s());
    }
}
