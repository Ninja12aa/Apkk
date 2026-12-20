package p016b0;

import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.params.SessionConfiguration;

/* JADX INFO: compiled from: Camera2CameraDeviceSetupCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CameraDevice.CameraDeviceSetup f16182a;

    public b(CameraManager cameraManager, String str) {
        this.f16182a = cameraManager.getCameraDeviceSetup(str);
    }

    @Override // p016b0.d
    public final d.a a(SessionConfiguration sessionConfiguration) {
        long j10;
        int i10 = this.f16182a.isSessionConfigurationSupported(sessionConfiguration) ? 1 : 2;
        String property = System.getProperty("ro.build.date.utc");
        if (property != null) {
            try {
                j10 = Long.parseLong(property) * 1000;
            } catch (NumberFormatException unused) {
                j10 = 0;
            }
        } else {
            j10 = 0;
        }
        return new d.a(i10, 2, j10);
    }
}
