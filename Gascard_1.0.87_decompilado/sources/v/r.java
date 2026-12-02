package v;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class r extends q {
    @Override // v.q, io.sentry.util.q
    public final CameraCharacteristics s(String str) {
        try {
            return ((CameraManager) this.f10417L).getCameraCharacteristics(str);
        } catch (CameraAccessException e5) {
            throw new C1821a(e5);
        }
    }

    @Override // v.q, io.sentry.util.q
    public final void w(String str, Executor executor, CameraDevice.StateCallback stateCallback) {
        try {
            ((CameraManager) this.f10417L).openCamera(str, executor, stateCallback);
        } catch (CameraAccessException e5) {
            throw new C1821a(e5);
        }
    }
}
