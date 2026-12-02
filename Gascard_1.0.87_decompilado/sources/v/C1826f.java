package v;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: v.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1826f extends io.sentry.util.q {
    @Override // io.sentry.util.q
    public final int q(List list, J.i iVar, CameraCaptureSession.CaptureCallback captureCallback) {
        return ((CameraCaptureSession) this.f10417L).captureBurstRequests(list, iVar, captureCallback);
    }

    @Override // io.sentry.util.q
    public final int y(List list, J.i iVar, CameraCaptureSession.CaptureCallback captureCallback) {
        return ((CameraCaptureSession) this.f10417L).setRepeatingBurstRequests(list, iVar, captureCallback);
    }

    @Override // io.sentry.util.q
    public final int z(CaptureRequest captureRequest, J.i iVar, CameraCaptureSession.CaptureCallback captureCallback) {
        return ((CameraCaptureSession) this.f10417L).setSingleRepeatingRequest(captureRequest, iVar, captureCallback);
    }
}
