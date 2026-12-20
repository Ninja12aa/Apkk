package androidx.camera.camera2.pipe.compat;

import G.C0628f;
import android.hardware.camera2.CameraConstrainedHighSpeedCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.os.Trace;
import android.util.Log;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.camera.camera2.pipe.compat.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CaptureSessionWrapper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B)\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/camera/camera2/pipe/compat/d;", "Landroidx/camera/camera2/pipe/compat/c;", "Landroidx/camera/camera2/pipe/compat/D0;", "Landroidx/camera/camera2/pipe/compat/E0;", "device", "Landroid/hardware/camera2/CameraConstrainedHighSpeedCaptureSession;", "session", "Landroidx/camera/camera2/pipe/internal/c;", "cameraErrorListener", "Landroid/os/Handler;", "callbackHandler", "<init>", "(Landroidx/camera/camera2/pipe/compat/E0;Landroid/hardware/camera2/CameraConstrainedHighSpeedCaptureSession;Landroidx/camera/camera2/pipe/internal/c;Landroid/os/Handler;)V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1362d extends C1359c implements D0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final CameraConstrainedHighSpeedCaptureSession f12837e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1362d(@NotNull E0 device, @NotNull CameraConstrainedHighSpeedCaptureSession session, @NotNull androidx.camera.camera2.pipe.internal.c cameraErrorListener, @NotNull Handler callbackHandler) {
        super(device, session, cameraErrorListener, callbackHandler);
        Intrinsics.checkNotNullParameter(device, "device");
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(cameraErrorListener, "cameraErrorListener");
        Intrinsics.checkNotNullParameter(callbackHandler, "callbackHandler");
        this.f12837e = session;
    }

    @Override // androidx.camera.camera2.pipe.compat.C1359c, E.U
    @Nullable
    public final <T> T l(@NotNull p174kotlin.reflect.c<T> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return Intrinsics.a(type, p174kotlin.jvm.internal.J.f31221a.b(CameraConstrainedHighSpeedCaptureSession.class)) ? (T) this.f12837e : (T) super.l(type);
    }

    @Override // androidx.camera.camera2.pipe.compat.D0
    @Nullable
    public final List<CaptureRequest> t0(@NotNull CaptureRequest request) {
        E0 e10 = this.f12817a;
        Intrinsics.checkNotNullParameter(request, "request");
        try {
            C0628f c0628f = C0628f.f2334a;
            try {
                Trace.beginSection("CXCP#createHighSpeedRequestList");
                return this.f12837e.createHighSpeedRequestList(request);
            } finally {
                Trace.endSection();
            }
        } catch (IllegalArgumentException unused) {
            G.i.f2339a.getClass();
            if (!G.i.f2342d) {
                return null;
            }
            Log.w("CXCP", "Failed to createHighSpeedRequestList from " + e10 + " because the output surface was destroyed before calling createHighSpeedRequestList.");
            return null;
        } catch (IllegalStateException unused2) {
            G.i.f2339a.getClass();
            if (!G.i.f2342d) {
                return null;
            }
            Log.w("CXCP", "Failed to createHighSpeedRequestList. " + e10 + " may be closed.");
            return null;
        } catch (UnsupportedOperationException unused3) {
            G.i.f2339a.getClass();
            if (!G.i.f2342d) {
                return null;
            }
            Log.w("CXCP", "Failed to createHighSpeedRequestList from " + e10 + " because the output surface was not available.");
            return null;
        }
    }
}
