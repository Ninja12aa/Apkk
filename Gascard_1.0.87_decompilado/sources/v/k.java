package v;

import E1.x;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.params.InputConfiguration;
import android.os.Handler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    public final CameraDevice f13666a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f13667b;

    public k(CameraDevice cameraDevice, m mVar) {
        cameraDevice.getClass();
        this.f13666a = cameraDevice;
        this.f13667b = mVar;
    }

    public void a(w.s sVar) {
        CameraDevice cameraDevice = this.f13666a;
        cameraDevice.getClass();
        w.r rVar = sVar.f13876a;
        rVar.c().getClass();
        List d6 = rVar.d();
        if (d6 != null) {
            if (rVar.f() != null) {
                String id = cameraDevice.getId();
                Iterator it = d6.iterator();
                while (it.hasNext()) {
                    String d7 = ((w.h) it.next()).f13858a.d();
                    if (d7 != null && !d7.isEmpty()) {
                        x.m("CameraDeviceCompat", "Camera " + id + ": Camera doesn't support physicalCameraId " + d7 + ". Ignoring.");
                    }
                }
                C1825e c1825e = new C1825e(rVar.f(), rVar.c());
                List d8 = rVar.d();
                m mVar = (m) this.f13667b;
                mVar.getClass();
                Handler handler = mVar.f13668a;
                w.g e5 = rVar.e();
                try {
                    if (e5 != null) {
                        InputConfiguration inputConfiguration = e5.f13857a.f13856a;
                        inputConfiguration.getClass();
                        cameraDevice.createReprocessableCaptureSessionByConfigurations(inputConfiguration, w.s.a(d8), c1825e, handler);
                        return;
                    } else {
                        if (rVar.b() == 1) {
                            ArrayList arrayList = new ArrayList(d8.size());
                            Iterator it2 = d8.iterator();
                            while (it2.hasNext()) {
                                arrayList.add(((w.h) it2.next()).f13858a.e());
                            }
                            cameraDevice.createConstrainedHighSpeedCaptureSession(arrayList, c1825e, handler);
                            return;
                        }
                        cameraDevice.createCaptureSessionByOutputConfigurations(w.s.a(d8), c1825e, handler);
                        return;
                    }
                } catch (CameraAccessException e6) {
                    throw new C1821a(e6);
                }
            }
            throw new IllegalArgumentException("Invalid executor");
        }
        throw new IllegalArgumentException("Invalid output configurations");
    }
}
