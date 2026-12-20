package F;

import androidx.camera.camera2.pipe.CameraGraph;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: F.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraGraphComponent.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LF/g;", "", "Landroidx/camera/camera2/pipe/CameraGraph$a;", "config", "Landroidx/camera/camera2/pipe/e;", "cameraGraphId", "<init>", "(Landroidx/camera/camera2/pipe/CameraGraph$a;Landroidx/camera/camera2/pipe/e;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0622g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final CameraGraph.a f1843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final androidx.camera.camera2.pipe.e f1844b;

    public C0622g(@NotNull CameraGraph.a config, @NotNull androidx.camera.camera2.pipe.e cameraGraphId) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(cameraGraphId, "cameraGraphId");
        this.f1843a = config;
        this.f1844b = cameraGraphId;
    }
}
