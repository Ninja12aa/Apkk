package v;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import java.util.ArrayList;

/* renamed from: v.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1797f extends n2.g {
    @Override // n2.g
    public final int e(ArrayList arrayList, G.k kVar, CameraCaptureSession.CaptureCallback captureCallback) {
        return ((CameraCaptureSession) this.f11324T).captureBurstRequests(arrayList, kVar, captureCallback);
    }

    @Override // n2.g
    public final int t(CaptureRequest captureRequest, G.k kVar, CameraCaptureSession.CaptureCallback captureCallback) {
        return ((CameraCaptureSession) this.f11324T).setSingleRepeatingRequest(captureRequest, kVar, captureCallback);
    }
}
