package U;

import G2.l;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.params.SessionConfiguration;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b implements d {

    /* renamed from: a, reason: collision with root package name */
    public final CameraDevice.CameraDeviceSetup f4293a;

    public b(CameraManager cameraManager, String str) {
        this.f4293a = cameraManager.getCameraDeviceSetup(str);
    }

    @Override // U.d
    public final l a(SessionConfiguration sessionConfiguration) {
        int i6;
        if (this.f4293a.isSessionConfigurationSupported(sessionConfiguration)) {
            i6 = 1;
        } else {
            i6 = 2;
        }
        String property = System.getProperty("ro.build.date.utc");
        if (property != null) {
            try {
                Long.parseLong(property);
            } catch (NumberFormatException unused) {
            }
        }
        return new l(i6);
    }
}
