package androidx.camera.camera2.pipe.compat;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Camera2DeviceManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroidx/camera/camera2/pipe/compat/p1;", "Landroidx/camera/camera2/pipe/compat/I0;", "Landroidx/camera/camera2/pipe/compat/b;", "activeCamera", "<init>", "(Landroidx/camera/camera2/pipe/compat/b;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class p1 extends I0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final C1356b f13034a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(@NotNull C1356b activeCamera) {
        super(null);
        Intrinsics.checkNotNullParameter(activeCamera, "activeCamera");
        this.f13034a = activeCamera;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p1) && Intrinsics.a(this.f13034a, ((p1) obj).f13034a);
    }

    public final int hashCode() {
        return this.f13034a.hashCode();
    }

    @NotNull
    public final String toString() {
        return "RequestClose(activeCamera=" + this.f13034a + ')';
    }
}
