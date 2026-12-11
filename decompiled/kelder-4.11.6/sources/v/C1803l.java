package v;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.params.SessionConfiguration;
import w.t;

/* renamed from: v.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1803l extends C1802k {
    @Override // v.C1802k
    public final void a(t tVar) {
        SessionConfiguration sessionConfiguration = (SessionConfiguration) tVar.f12283a.b();
        sessionConfiguration.getClass();
        try {
            this.f12225a.createCaptureSession(sessionConfiguration);
        } catch (CameraAccessException e6) {
            throw new C1792a(e6);
        }
    }
}
