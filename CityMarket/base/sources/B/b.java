package B;

import O.E;
import android.content.Context;
import androidx.camera.camera2.impl.C1328n;
import androidx.camera.core.B;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CameraAppConfig.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"LB/b;", "", "Landroid/content/Context;", "context", "LO/E;", "cameraThreadConfig", "Landroidx/camera/camera2/pipe/h;", "cameraPipe", "Landroidx/camera/camera2/impl/n;", "camera2InteropCallbacks", "LI/a;", "cameraCoordinator", "Landroidx/camera/core/B;", "cameraXConfig", "<init>", "(Landroid/content/Context;LO/E;Landroidx/camera/camera2/pipe/h;Landroidx/camera/camera2/impl/n;LI/a;Landroidx/camera/core/B;)V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Context f206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final E f207b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final androidx.camera.camera2.pipe.h f208c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final C1328n f209d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final I.a f210e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final B f211f;

    public b(@NotNull Context context, @NotNull E cameraThreadConfig, @NotNull androidx.camera.camera2.pipe.h cameraPipe, @NotNull C1328n camera2InteropCallbacks, @NotNull I.a cameraCoordinator, @NotNull B cameraXConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cameraThreadConfig, "cameraThreadConfig");
        Intrinsics.checkNotNullParameter(cameraPipe, "cameraPipe");
        Intrinsics.checkNotNullParameter(camera2InteropCallbacks, "camera2InteropCallbacks");
        Intrinsics.checkNotNullParameter(cameraCoordinator, "cameraCoordinator");
        Intrinsics.checkNotNullParameter(cameraXConfig, "cameraXConfig");
        this.f206a = context;
        this.f207b = cameraThreadConfig;
        this.f208c = cameraPipe;
        this.f209d = camera2InteropCallbacks;
        this.f210e = cameraCoordinator;
        this.f211f = cameraXConfig;
    }
}
