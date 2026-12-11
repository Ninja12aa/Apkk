package v;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraManager;
import java.util.Set;

/* renamed from: v.r, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1809r extends C1808q {
    @Override // n2.g
    public final Set j() {
        try {
            return ((CameraManager) this.f11324T).getConcurrentCameraIds();
        } catch (CameraAccessException e6) {
            throw new C1792a(e6);
        }
    }
}
