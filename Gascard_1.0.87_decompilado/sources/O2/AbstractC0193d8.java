package O2;

import androidx.camera.camera2.internal.compat.quirk.PreviewUnderExposureQuirk;
import x.AbstractC1880a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.d8, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0193d8 {
    public static int a(H.Y0 y02, int i6) {
        int i7 = u.p0.f13365a[y02.ordinal()];
        if (i7 != 1) {
            if (i7 != 2 || AbstractC1880a.f13997a.b(PreviewUnderExposureQuirk.class) != null) {
                return 1;
            }
            return 3;
        }
        if (i6 != 2) {
            return 1;
        }
        return 5;
    }
}
