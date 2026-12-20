package androidx.camera.camera2.pipe.compat;

import android.view.Surface;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.camera.camera2.pipe.compat.g1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CaptureSessionFactory.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001BG\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/camera/camera2/pipe/compat/g1;", "", "", "Landroidx/camera/camera2/pipe/compat/f1;", "all", "", "LE/Q;", "deferred", "postviewOutput", "LE/H;", "Landroid/view/Surface;", "outputSurfaceMap", "<init>", "(Ljava/util/List;Ljava/util/Map;Landroidx/camera/camera2/pipe/compat/f1;Ljava/util/Map;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class C1373g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final List<InterfaceC1370f1> f12903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Map<E.Q, InterfaceC1370f1> f12904b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final InterfaceC1370f1 f12905c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Map<E.H, Surface> f12906d;

    /* JADX WARN: Multi-variable type inference failed */
    public C1373g1(@NotNull List<? extends InterfaceC1370f1> all, @NotNull Map<E.Q, ? extends InterfaceC1370f1> deferred, @Nullable InterfaceC1370f1 interfaceC1370f1, @NotNull Map<E.H, ? extends Surface> outputSurfaceMap) {
        Intrinsics.checkNotNullParameter(all, "all");
        Intrinsics.checkNotNullParameter(deferred, "deferred");
        Intrinsics.checkNotNullParameter(outputSurfaceMap, "outputSurfaceMap");
        this.f12903a = all;
        this.f12904b = deferred;
        this.f12905c = interfaceC1370f1;
        this.f12906d = outputSurfaceMap;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1373g1)) {
            return false;
        }
        C1373g1 c1373g1 = (C1373g1) obj;
        return Intrinsics.a(this.f12903a, c1373g1.f12903a) && Intrinsics.a(this.f12904b, c1373g1.f12904b) && Intrinsics.a(this.f12905c, c1373g1.f12905c) && Intrinsics.a(this.f12906d, c1373g1.f12906d);
    }

    public final int hashCode() {
        int iC = E.z.c(this.f12904b, this.f12903a.hashCode() * 31, 31);
        InterfaceC1370f1 interfaceC1370f1 = this.f12905c;
        return this.f12906d.hashCode() + ((iC + (interfaceC1370f1 == null ? 0 : interfaceC1370f1.hashCode())) * 31);
    }

    @NotNull
    public final String toString() {
        return "OutputConfigurations(all=" + this.f12903a + ", deferred=" + this.f12904b + ", postviewOutput=" + this.f12905c + ", outputSurfaceMap=" + this.f12906d + ')';
    }
}
