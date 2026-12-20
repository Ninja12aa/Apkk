package androidx.camera.camera2.pipe.compat;

import E.C0573n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.camera.camera2.pipe.compat.e1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RetryingCameraStateOpener.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/camera/camera2/pipe/compat/e1;", "", "Landroidx/camera/camera2/pipe/compat/g;", "cameraState", "LE/n;", "errorCode", "<init>", "(Landroidx/camera/camera2/pipe/compat/g;LE/n;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class C1367e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final C1371g f12861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final C0573n f12862b;

    private C1367e1(C1371g c1371g, C0573n c0573n) {
        this.f12861a = c1371g;
        this.f12862b = c0573n;
    }

    public /* synthetic */ C1367e1(C1371g c1371g, C0573n c0573n, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : c1371g, (i10 & 2) != 0 ? null : c0573n, null);
    }

    public /* synthetic */ C1367e1(C1371g c1371g, C0573n c0573n, DefaultConstructorMarker defaultConstructorMarker) {
        this(c1371g, c0573n);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1367e1)) {
            return false;
        }
        C1367e1 c1367e1 = (C1367e1) obj;
        return Intrinsics.a(this.f12861a, c1367e1.f12861a) && Intrinsics.a(this.f12862b, c1367e1.f12862b);
    }

    public final int hashCode() {
        C1371g c1371g = this.f12861a;
        int iHashCode = (c1371g == null ? 0 : c1371g.hashCode()) * 31;
        C0573n c0573n = this.f12862b;
        return iHashCode + (c0573n != null ? Integer.hashCode(c0573n.f1440a) : 0);
    }

    @NotNull
    public final String toString() {
        return "OpenCameraResult(cameraState=" + this.f12861a + ", errorCode=" + this.f12862b + ')';
    }
}
