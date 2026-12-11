package Y2;

import android.hardware.camera2.CameraDevice;
import java.util.ArrayList;

/* renamed from: Y2.w0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0563w0 {
    public static CameraDevice.StateCallback a(ArrayList arrayList) {
        return arrayList.isEmpty() ? new u.Z() : arrayList.size() == 1 ? (CameraDevice.StateCallback) arrayList.get(0) : new u.Y(arrayList);
    }
}
