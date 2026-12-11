package u;

import D.C0073c;
import D.C0080f0;
import D.C0100p0;
import D.C0111v0;
import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.internal.compat.quirk.ImageCapturePixelHDRPlusQuirk;
import t.C1737a;
import x.AbstractC1845a;

/* loaded from: classes.dex */
public final class m0 extends C1754F {

    /* renamed from: b, reason: collision with root package name */
    public static final m0 f12054b;

    static {
        new g3.C(14);
        f12054b = new m0();
    }

    @Override // u.C1754F
    public final void a(C0080f0 c0080f0, D.N n4) {
        CaptureRequest.Key key;
        CaptureRequest.Key key2;
        super.a(c0080f0, n4);
        if (c0080f0 == null) {
            throw new IllegalArgumentException("config is not ImageCaptureConfig");
        }
        C0100p0 s6 = C0100p0.s();
        C0073c c0073c = C0080f0.f1099T;
        if (c0080f0.h(c0073c)) {
            int intValue = ((Integer) c0080f0.f(c0073c)).intValue();
            if (((ImageCapturePixelHDRPlusQuirk) AbstractC1845a.f12383a.c(ImageCapturePixelHDRPlusQuirk.class)) != null) {
                if (intValue == 0) {
                    key = CaptureRequest.CONTROL_ENABLE_ZSL;
                    s6.x(C1737a.J(key), Boolean.TRUE);
                } else if (intValue == 1) {
                    key2 = CaptureRequest.CONTROL_ENABLE_ZSL;
                    s6.x(C1737a.J(key2), Boolean.FALSE);
                }
            }
        }
        n4.c(new C1737a(2, C0111v0.q(s6)));
    }
}
