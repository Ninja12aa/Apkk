package androidx.camera.camera2.pipe.compat;

import E.C0573n;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.util.Log;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.camera.camera2.pipe.compat.t0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Camera2DeviceSetupWrapper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/camera/camera2/pipe/compat/t0;", "Landroidx/camera/camera2/pipe/compat/u0;", "Landroid/hardware/camera2/CameraDevice$CameraDeviceSetup;", "cameraDeviceSetup", "LE/p;", "cameraId", "Landroidx/camera/camera2/pipe/internal/c;", "cameraErrorListener", "<init>", "(Landroid/hardware/camera2/CameraDevice$CameraDeviceSetup;Ljava/lang/String;Landroidx/camera/camera2/pipe/internal/c;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1398t0 implements InterfaceC1400u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final CameraDevice.CameraDeviceSetup f13061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f13062b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final androidx.camera.camera2.pipe.internal.c f13063c;

    private C1398t0(CameraDevice.CameraDeviceSetup cameraDeviceSetup, String cameraId, androidx.camera.camera2.pipe.internal.c cameraErrorListener) {
        Intrinsics.checkNotNullParameter(cameraDeviceSetup, "cameraDeviceSetup");
        Intrinsics.checkNotNullParameter(cameraId, "cameraId");
        Intrinsics.checkNotNullParameter(cameraErrorListener, "cameraErrorListener");
        this.f13061a = cameraDeviceSetup;
        this.f13062b = cameraId;
        this.f13063c = cameraErrorListener;
    }

    public /* synthetic */ C1398t0(CameraDevice.CameraDeviceSetup cameraDeviceSetup, String str, androidx.camera.camera2.pipe.internal.c cVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(cameraDeviceSetup, str, cVar);
    }

    @Override // androidx.camera.camera2.pipe.compat.InterfaceC1400u0
    @Nullable
    public final CaptureRequest.Builder a(int i10) throws Exception {
        try {
            return this.f13061a.createCaptureRequest(i10);
        } catch (Exception e10) {
            boolean z10 = e10 instanceof CameraAccessException;
            String str = this.f13062b;
            androidx.camera.camera2.pipe.internal.c cVar = this.f13063c;
            if (z10) {
                G.i.f2339a.getClass();
                if (G.i.f2342d) {
                    Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e10.getMessage());
                }
                C0573n.f1426b.getClass();
                cVar.a(C0573n.a.a((CameraAccessException) e10), str, true);
            } else if ((e10 instanceof IllegalArgumentException) || (e10 instanceof SecurityException) || (e10 instanceof UnsupportedOperationException) || (e10 instanceof NullPointerException)) {
                G.i.f2339a.getClass();
                if (G.i.f2342d) {
                    Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e10.getMessage());
                }
                C0573n.f1426b.getClass();
                cVar.a(C0573n.f1435k, str, false);
            } else {
                if (!(e10 instanceof IllegalStateException)) {
                    throw e10;
                }
                G.i.f2339a.getClass();
                if (G.i.f2340b) {
                    Log.d("CXCP", "Failed to execute call: Camera may be closed");
                }
            }
            return null;
        }
    }
}
