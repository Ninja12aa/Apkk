package androidx.camera.camera2.pipe.compat;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VirtualCamera.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroidx/camera/camera2/pipe/compat/M0;", "Landroidx/camera/camera2/pipe/compat/J0;", "Landroidx/camera/camera2/pipe/compat/E0;", "cameraDevice", "<init>", "(Landroidx/camera/camera2/pipe/compat/E0;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class M0 extends J0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final E0 f12612a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M0(@NotNull E0 cameraDevice) {
        super(null);
        Intrinsics.checkNotNullParameter(cameraDevice, "cameraDevice");
        this.f12612a = cameraDevice;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof M0) && Intrinsics.a(this.f12612a, ((M0) obj).f12612a);
    }

    public final int hashCode() {
        return this.f12612a.hashCode();
    }

    @NotNull
    public final String toString() {
        return "CameraStateOpen(cameraDevice=" + this.f12612a + ')';
    }
}
