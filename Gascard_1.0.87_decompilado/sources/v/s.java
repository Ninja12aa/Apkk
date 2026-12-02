package v;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraManager;
import java.util.Set;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class s extends r {
    @Override // io.sentry.util.q
    public final Set t() {
        try {
            return ((CameraManager) this.f10417L).getConcurrentCameraIds();
        } catch (CameraAccessException e5) {
            throw new C1821a(e5);
        }
    }
}
