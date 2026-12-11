package v;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;

/* renamed from: v.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1808q extends C1807p {
    @Override // v.C1807p, n2.g
    public final CameraCharacteristics h(String str) {
        try {
            return ((CameraManager) this.f11324T).getCameraCharacteristics(str);
        } catch (CameraAccessException e6) {
            throw new C1792a(e6);
        }
    }

    @Override // v.C1807p, n2.g
    public final void r(String str, G.k kVar, CameraDevice.StateCallback stateCallback) {
        try {
            ((CameraManager) this.f11324T).openCamera(str, kVar, stateCallback);
        } catch (CameraAccessException e6) {
            throw new C1792a(e6);
        }
    }
}
