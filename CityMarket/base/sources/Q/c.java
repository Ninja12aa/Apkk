package Q;

import E.z;
import androidx.camera.core.h0;

/* JADX INFO: compiled from: CameraOrientationUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    private c() {
    }

    public static int a(int i10, int i11, boolean z10) {
        int i12 = z10 ? ((i11 - i10) + 360) % 360 : (i11 + i10) % 360;
        if (h0.e(2, "CameraOrientationUtil")) {
            StringBuilder sbL = z.l("getRelativeImageRotation: destRotationDegrees=", i10, ", sourceRotationDegrees=", ", isOppositeFacing=", i11);
            sbL.append(z10);
            sbL.append(", result=");
            sbL.append(i12);
            h0.a("CameraOrientationUtil", sbL.toString());
        }
        return i12;
    }

    public static int b(int i10) {
        if (i10 == 0) {
            return 0;
        }
        if (i10 == 1) {
            return 90;
        }
        if (i10 == 2) {
            return 180;
        }
        if (i10 == 3) {
            return 270;
        }
        throw new IllegalArgumentException(Dc.a.k(i10, "Unsupported surface rotation: "));
    }
}
