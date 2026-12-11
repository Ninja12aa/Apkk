package Y2;

import B.C0034w;
import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import v.C1792a;
import v.C1806o;

/* renamed from: Y2.x0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0572x0 {
    public static boolean a(String str, C1806o c1806o) {
        if ("robolectric".equals(Build.FINGERPRINT)) {
            return true;
        }
        try {
            int[] iArr = (int[]) c1806o.b(str).a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
            if (iArr != null) {
                for (int i5 : iArr) {
                    if (i5 == 0) {
                        return true;
                    }
                }
            }
            return false;
        } catch (C1792a e6) {
            throw new B.k0(new C0034w(e6));
        }
    }
}
