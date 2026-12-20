package androidx.camera.camera2.pipe.compat;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RetryingCameraStateOpener.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/camera/camera2/pipe/compat/J;", "", "Landroidx/camera/camera2/pipe/compat/E0;", "cameraDeviceWrapper", "Landroidx/camera/camera2/pipe/compat/g;", "androidCameraState", "<init>", "(Landroidx/camera/camera2/pipe/compat/E0;Landroidx/camera/camera2/pipe/compat/g;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final E0 f12575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final C1371g f12576b;

    /* JADX WARN: Multi-variable type inference failed */
    public J() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public J(@Nullable E0 e10, @Nullable C1371g c1371g) {
        this.f12575a = e10;
        this.f12576b = c1371g;
    }

    public /* synthetic */ J(E0 e10, C1371g c1371g, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : e10, (i10 & 2) != 0 ? null : c1371g);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof J)) {
            return false;
        }
        J j10 = (J) obj;
        return Intrinsics.a(this.f12575a, j10.f12575a) && Intrinsics.a(this.f12576b, j10.f12576b);
    }

    public final int hashCode() {
        E0 e10 = this.f12575a;
        int iHashCode = (e10 == null ? 0 : e10.hashCode()) * 31;
        C1371g c1371g = this.f12576b;
        return iHashCode + (c1371g != null ? c1371g.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        return "AwaitOpenCameraResult(cameraDeviceWrapper=" + this.f12575a + ", androidCameraState=" + this.f12576b + ')';
    }
}
