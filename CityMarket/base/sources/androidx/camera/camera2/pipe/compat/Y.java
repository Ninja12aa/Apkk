package androidx.camera.camera2.pipe.compat;

import E.C0575p;
import G.C0628f;
import android.annotation.SuppressLint;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import android.os.Trace;
import java.util.concurrent.Executor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RetryingCameraStateOpener.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/camera/camera2/pipe/compat/Y;", "Landroidx/camera/camera2/pipe/compat/G0;", "LYc/a;", "Landroid/hardware/camera2/CameraManager;", "cameraManager", "LG/y;", "threads", "<init>", "(LYc/a;LG/y;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Y implements G0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Yc.a<CameraManager> f12772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final G.y f12773b;

    public Y(@NotNull Yc.a<CameraManager> cameraManager, @NotNull G.y threads) {
        Intrinsics.checkNotNullParameter(cameraManager, "cameraManager");
        Intrinsics.checkNotNullParameter(threads, "threads");
        this.f12772a = cameraManager;
        this.f12773b = threads;
    }

    @SuppressLint({"MissingPermission"})
    @Nullable
    public final Unit a(@NotNull String cameraId, @NotNull CameraDevice.StateCallback callback) {
        CameraManager cameraManager = this.f12772a.get();
        C0628f c0628f = C0628f.f2334a;
        try {
            Trace.beginSection(((Object) C0575p.c(cameraId)) + "#openCamera");
            int i10 = Build.VERSION.SDK_INT;
            G.y yVar = this.f12773b;
            if (i10 >= 28) {
                Intrinsics.c(cameraManager);
                Executor executor = (Executor) yVar.f2399j.getValue();
                int i11 = C1403w.f13083a;
                Intrinsics.checkNotNullParameter(cameraManager, "cameraManager");
                Intrinsics.checkNotNullParameter(cameraId, "cameraId");
                Intrinsics.checkNotNullParameter(executor, "executor");
                Intrinsics.checkNotNullParameter(callback, "callback");
                cameraManager.openCamera(cameraId, executor, callback);
            } else {
                cameraManager.openCamera(cameraId, callback, yVar.a());
            }
            Unit unit = Unit.f31176a;
            return Unit.f31176a;
        } finally {
            Trace.endSection();
        }
    }
}
