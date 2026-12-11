package u;

import D.AbstractC0097o;
import android.hardware.camera2.CameraCaptureSession;

/* renamed from: u.a0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1758a0 extends AbstractC0097o {

    /* renamed from: a, reason: collision with root package name */
    public final CameraCaptureSession.CaptureCallback f11925a;

    public C1758a0(CameraCaptureSession.CaptureCallback captureCallback) {
        if (captureCallback == null) {
            throw new NullPointerException("captureCallback is null");
        }
        this.f11925a = captureCallback;
    }
}
