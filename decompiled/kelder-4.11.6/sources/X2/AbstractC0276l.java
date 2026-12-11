package X2;

/* renamed from: X2.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0276l {
    public static int a(int i5, boolean z2, int i6) {
        int i7 = z2 ? ((i6 - i5) + 360) % 360 : (i6 + i5) % 360;
        if (B5.a.f(2, B5.a.g("CameraOrientationUtil"))) {
            B5.a.b("CameraOrientationUtil", "getRelativeImageRotation: destRotationDegrees=" + i5 + ", sourceRotationDegrees=" + i6 + ", isOppositeFacing=" + z2 + ", result=" + i7);
        }
        return i7;
    }

    public static int b(int i5) {
        if (i5 == 0) {
            return 0;
        }
        if (i5 == 1) {
            return 90;
        }
        if (i5 == 2) {
            return 180;
        }
        if (i5 == 3) {
            return 270;
        }
        throw new IllegalArgumentException(android.support.v4.media.session.a.l(i5, "Unsupported surface rotation: "));
    }
}
