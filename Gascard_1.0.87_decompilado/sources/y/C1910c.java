package y;

import B.M;
import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.internal.compat.quirk.ImageCapturePixelHDRPlusQuirk;
import t.C1688a;
import x.AbstractC1880a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: y.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1910c {
    public static void a(int i6, M m6) {
        if (((ImageCapturePixelHDRPlusQuirk) AbstractC1880a.f13997a.b(ImageCapturePixelHDRPlusQuirk.class)) != null) {
            if (i6 != 0) {
                if (i6 != 1) {
                    return;
                }
                CaptureRequest.Key key = CaptureRequest.CONTROL_ENABLE_ZSL;
                Boolean bool = Boolean.FALSE;
                m6.f159b.r(C1688a.Y(key), bool);
                return;
            }
            CaptureRequest.Key key2 = CaptureRequest.CONTROL_ENABLE_ZSL;
            Boolean bool2 = Boolean.TRUE;
            m6.f159b.r(C1688a.Y(key2), bool2);
        }
    }
}
