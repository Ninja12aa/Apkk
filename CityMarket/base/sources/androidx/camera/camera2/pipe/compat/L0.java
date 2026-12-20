package androidx.camera.camera2.pipe.compat;

import E.C0573n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VirtualCamera.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroidx/camera/camera2/pipe/compat/L0;", "Landroidx/camera/camera2/pipe/compat/J0;", "LE/n;", "cameraErrorCode", "<init>", "(LE/n;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class L0 extends J0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final C0573n f12603a;

    private L0(C0573n c0573n) {
        super(null);
        this.f12603a = c0573n;
    }

    public /* synthetic */ L0(C0573n c0573n, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : c0573n, null);
    }

    public /* synthetic */ L0(C0573n c0573n, DefaultConstructorMarker defaultConstructorMarker) {
        this(c0573n);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof L0) && Intrinsics.a(this.f12603a, ((L0) obj).f12603a);
    }

    public final int hashCode() {
        C0573n c0573n = this.f12603a;
        if (c0573n == null) {
            return 0;
        }
        return Integer.hashCode(c0573n.f1440a);
    }

    @NotNull
    public final String toString() {
        return "CameraStateClosing(cameraErrorCode=" + this.f12603a + ')';
    }
}
