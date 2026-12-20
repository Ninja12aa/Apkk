package androidx.camera.camera2.pipe.compat;

import G.C0628f;
import android.app.admin.DevicePolicyManager;
import android.os.Trace;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.camera.camera2.pipe.compat.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: RetryingCameraStateOpener.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroidx/camera/camera2/pipe/compat/k;", "Landroidx/camera/camera2/pipe/compat/Y0;", "Landroid/app/admin/DevicePolicyManager;", "devicePolicyManager", "<init>", "(Landroid/app/admin/DevicePolicyManager;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1380k implements Y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final DevicePolicyManager f12960a;

    public C1380k(@NotNull DevicePolicyManager devicePolicyManager) {
        Intrinsics.checkNotNullParameter(devicePolicyManager, "devicePolicyManager");
        this.f12960a = devicePolicyManager;
    }

    @Override // androidx.camera.camera2.pipe.compat.Y0
    public final boolean a() {
        C0628f c0628f = C0628f.f2334a;
        try {
            Trace.beginSection("DevicePolicyManager#getCameraDisabled");
            return this.f12960a.getCameraDisabled(null);
        } finally {
            Trace.endSection();
        }
    }
}
