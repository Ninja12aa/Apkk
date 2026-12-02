package O2;

import B.AbstractC0025m0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class J0 {
    public static int a(int i6, int i7, boolean z3) {
        int i8;
        if (z3) {
            i8 = ((i7 - i6) + 360) % 360;
        } else {
            i8 = (i7 + i6) % 360;
        }
        if (E1.x.k(2, E1.x.l("CameraOrientationUtil"))) {
            E1.x.a("CameraOrientationUtil", "getRelativeImageRotation: destRotationDegrees=" + i6 + ", sourceRotationDegrees=" + i7 + ", isOppositeFacing=" + z3 + ", result=" + i8);
        }
        return i8;
    }

    public static int b(int i6) {
        if (i6 != 0) {
            if (i6 != 1) {
                if (i6 != 2) {
                    if (i6 == 3) {
                        return 270;
                    }
                    throw new IllegalArgumentException(AbstractC0025m0.i(i6, "Unsupported surface rotation: "));
                }
                return 180;
            }
            return 90;
        }
        return 0;
    }
}
