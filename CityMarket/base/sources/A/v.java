package A;

import androidx.camera.camera2.pipe.CameraGraph;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InactiveSurfaceCloser.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LA/v;", "LA/n;", "<init>", "()V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class v implements InterfaceC0529n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final v f62a = new v();

    private v() {
    }

    @Override // A.InterfaceC0529n
    public final void a() {
    }

    @Override // A.InterfaceC0529n
    public final void b(int i10, @NotNull O.K deferrableSurface, @NotNull CameraGraph graph) {
        Intrinsics.checkNotNullParameter(deferrableSurface, "deferrableSurface");
        Intrinsics.checkNotNullParameter(graph, "graph");
    }

    @Override // A.InterfaceC0529n
    public final void c(@NotNull O.K deferrableSurface) {
        Intrinsics.checkNotNullParameter(deferrableSurface, "deferrableSurface");
    }
}
