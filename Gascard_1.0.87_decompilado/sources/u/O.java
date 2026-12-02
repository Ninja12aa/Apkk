package u;

import H.AbstractC0089n;
import android.hardware.camera2.CameraCaptureSession;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class O extends AbstractC0089n {

    /* renamed from: a, reason: collision with root package name */
    public final CameraCaptureSession.CaptureCallback f13145a;

    public O(CameraCaptureSession.CaptureCallback captureCallback) {
        if (captureCallback != null) {
            this.f13145a = captureCallback;
            return;
        }
        throw new NullPointerException("captureCallback is null");
    }
}
