package v;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.params.InputConfiguration;
import android.os.Handler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import u.AbstractC1781v;
import w.s;
import w.t;

/* renamed from: v.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1802k {

    /* renamed from: a, reason: collision with root package name */
    public final CameraDevice f12225a;

    /* renamed from: b, reason: collision with root package name */
    public final C1798g f12226b;

    public C1802k(CameraDevice cameraDevice, C1798g c1798g) {
        cameraDevice.getClass();
        this.f12225a = cameraDevice;
        this.f12226b = c1798g;
    }

    public void a(t tVar) {
        CameraDevice cameraDevice = this.f12225a;
        cameraDevice.getClass();
        s sVar = tVar.f12283a;
        sVar.d().getClass();
        List e6 = sVar.e();
        if (e6 == null) {
            throw new IllegalArgumentException("Invalid output configurations");
        }
        if (sVar.a() == null) {
            throw new IllegalArgumentException("Invalid executor");
        }
        String id = cameraDevice.getId();
        Iterator it = e6.iterator();
        while (it.hasNext()) {
            String d4 = ((w.i) it.next()).f12266a.d();
            if (d4 != null && !d4.isEmpty()) {
                B5.a.h("CameraDeviceCompat", AbstractC1781v.e("Camera ", id, ": Camera doesn't support physicalCameraId ", d4, ". Ignoring."));
            }
        }
        C1796e c1796e = new C1796e(sVar.a(), sVar.d());
        List e7 = sVar.e();
        C1798g c1798g = this.f12226b;
        c1798g.getClass();
        w.h f6 = sVar.f();
        Handler handler = c1798g.f12217a;
        try {
            if (f6 != null) {
                InputConfiguration inputConfiguration = f6.f12265a.f12264a;
                inputConfiguration.getClass();
                cameraDevice.createReprocessableCaptureSessionByConfigurations(inputConfiguration, t.a(e7), c1796e, handler);
            } else {
                if (sVar.c() != 1) {
                    cameraDevice.createCaptureSessionByOutputConfigurations(t.a(e7), c1796e, handler);
                    return;
                }
                ArrayList arrayList = new ArrayList(e7.size());
                Iterator it2 = e7.iterator();
                while (it2.hasNext()) {
                    arrayList.add(((w.i) it2.next()).f12266a.e());
                }
                cameraDevice.createConstrainedHighSpeedCaptureSession(arrayList, c1796e, handler);
            }
        } catch (CameraAccessException e8) {
            throw new C1792a(e8);
        }
    }
}
