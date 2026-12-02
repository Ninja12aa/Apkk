package v;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.params.SessionConfiguration;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class l extends k {
    @Override // v.k
    public final void a(w.s sVar) {
        SessionConfiguration sessionConfiguration = (SessionConfiguration) sVar.f13876a.a();
        sessionConfiguration.getClass();
        try {
            this.f13666a.createCaptureSession(sessionConfiguration);
        } catch (CameraAccessException e5) {
            throw new C1821a(e5);
        }
    }
}
