package F;

import E.T;
import androidx.camera.camera2.pipe.CameraGraph;
import androidx.camera.camera2.pipe.compat.Q;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: F.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Camera2Component.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"LF/b;", "", "Landroidx/camera/camera2/pipe/b;", "cameraBackend", "Landroidx/camera/camera2/pipe/e;", "graphId", "Landroidx/camera/camera2/pipe/CameraGraph$a;", "graphConfig", "LH/l;", "graphListener", "Landroidx/camera/camera2/pipe/v;", "streamGraph", "LE/T;", "surfaceTracker", "Landroidx/camera/camera2/pipe/compat/Q$d;", "shutdownListener", "<init>", "(Landroidx/camera/camera2/pipe/b;Landroidx/camera/camera2/pipe/e;Landroidx/camera/camera2/pipe/CameraGraph$a;LH/l;Landroidx/camera/camera2/pipe/v;LE/T;Landroidx/camera/camera2/pipe/compat/Q$d;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0617b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final androidx.camera.camera2.pipe.b f1828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final androidx.camera.camera2.pipe.e f1829b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final CameraGraph.a f1830c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final H.l f1831d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final androidx.camera.camera2.pipe.v f1832e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final T f1833f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final Q.d f1834g;

    public C0617b(@NotNull androidx.camera.camera2.pipe.b cameraBackend, @NotNull androidx.camera.camera2.pipe.e graphId, @NotNull CameraGraph.a graphConfig, @NotNull H.l graphListener, @NotNull androidx.camera.camera2.pipe.v streamGraph, @NotNull T surfaceTracker, @NotNull Q.d shutdownListener) {
        Intrinsics.checkNotNullParameter(cameraBackend, "cameraBackend");
        Intrinsics.checkNotNullParameter(graphId, "graphId");
        Intrinsics.checkNotNullParameter(graphConfig, "graphConfig");
        Intrinsics.checkNotNullParameter(graphListener, "graphListener");
        Intrinsics.checkNotNullParameter(streamGraph, "streamGraph");
        Intrinsics.checkNotNullParameter(surfaceTracker, "surfaceTracker");
        Intrinsics.checkNotNullParameter(shutdownListener, "shutdownListener");
        this.f1828a = cameraBackend;
        this.f1829b = graphId;
        this.f1830c = graphConfig;
        this.f1831d = graphListener;
        this.f1832e = streamGraph;
        this.f1833f = surfaceTracker;
        this.f1834g = shutdownListener;
    }
}
