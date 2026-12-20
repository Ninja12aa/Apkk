package c8;

import aa.k;
import android.hardware.Camera;
import c8.c;

/* loaded from: classes3.dex */
public abstract class a {
    public static final b a(int i10) {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        Camera.getCameraInfo(i10, cameraInfo);
        c b10 = d.b(cameraInfo.facing);
        return new b(i10, b10, k8.b.a(cameraInfo.orientation), k.a(b10, c.C0103c.f5795a));
    }
}
