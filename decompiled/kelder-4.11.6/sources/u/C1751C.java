package u;

import B.C0014f;
import D.InterfaceC0070a0;
import D.W0;
import X2.AbstractC0276l;
import Y2.L4;
import android.hardware.camera2.CameraCharacteristics;
import android.util.Log;
import android.util.Size;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import v.C1800i;
import v.C1806o;

/* renamed from: u.C, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1751C implements D.D {

    /* renamed from: a, reason: collision with root package name */
    public final String f11848a;

    /* renamed from: b, reason: collision with root package name */
    public final C1800i f11849b;

    /* renamed from: c, reason: collision with root package name */
    public final J3.c f11850c;

    /* renamed from: e, reason: collision with root package name */
    public C1772l f11852e;

    /* renamed from: g, reason: collision with root package name */
    public final C1750B f11854g;

    /* renamed from: h, reason: collision with root package name */
    public final B.D f11855h;

    /* renamed from: i, reason: collision with root package name */
    public final E2.x f11856i;

    /* renamed from: d, reason: collision with root package name */
    public final Object f11851d = new Object();

    /* renamed from: f, reason: collision with root package name */
    public C1750B f11853f = null;

    public C1751C(String str, C1806o c1806o) {
        str.getClass();
        this.f11848a = str;
        C1800i b2 = c1806o.b(str);
        this.f11849b = b2;
        J3.c cVar = new J3.c(1, false);
        cVar.f2167T = this;
        this.f11850c = cVar;
        B.D a3 = L4.a(b2);
        this.f11855h = a3;
        this.f11856i = new E2.x(str, a3);
        this.f11854g = new C1750B(new C0014f(5, null));
    }

    @Override // D.D
    public final Set a() {
        return ((w.c) i1.n.i(this.f11849b).f9994T).a();
    }

    @Override // D.D
    public final int b() {
        return g(0);
    }

    @Override // D.D
    public final int c() {
        Integer num = (Integer) this.f11849b.a(CameraCharacteristics.LENS_FACING);
        v0.e.b(num != null, "Unable to get the lens facing of the camera.");
        int intValue = num.intValue();
        if (intValue == 0) {
            return 0;
        }
        if (intValue == 1) {
            return 1;
        }
        if (intValue == 2) {
            return 2;
        }
        throw new IllegalArgumentException(AbstractC1781v.c(intValue, "The given lens facing integer: ", " can not be recognized."));
    }

    @Override // D.D
    public final W0 d() {
        Integer num = (Integer) this.f11849b.a(CameraCharacteristics.SENSOR_INFO_TIMESTAMP_SOURCE);
        num.getClass();
        return num.intValue() != 1 ? W0.f1008S : W0.f1009T;
    }

    @Override // D.D
    public final boolean e() {
        int[] iArr = (int[]) this.f11849b.a(CameraCharacteristics.CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES);
        if (iArr != null) {
            for (int i5 : iArr) {
                if (i5 == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // D.D
    public final String f() {
        return this.f11848a;
    }

    @Override // D.D
    public final int g(int i5) {
        Integer num = (Integer) this.f11849b.a(CameraCharacteristics.SENSOR_ORIENTATION);
        num.getClass();
        return AbstractC0276l.a(AbstractC0276l.b(i5), 1 == c(), num.intValue());
    }

    @Override // D.D
    public final InterfaceC0070a0 i() {
        return this.f11856i;
    }

    @Override // D.D
    public final B.D j() {
        return this.f11855h;
    }

    @Override // D.D
    public final List k(int i5) {
        Size[] g2 = this.f11849b.b().g(i5);
        return g2 != null ? Arrays.asList(g2) : Collections.EMPTY_LIST;
    }

    @Override // D.D
    public final androidx.lifecycle.C l() {
        synchronized (this.f11851d) {
            try {
                C1772l c1772l = this.f11852e;
                if (c1772l != null) {
                    C1750B c1750b = this.f11853f;
                    if (c1750b != null) {
                        return c1750b;
                    }
                    return (androidx.lifecycle.E) c1772l.f12009i.f1383e;
                }
                if (this.f11853f == null) {
                    B0 c6 = E2.p.c(this.f11849b);
                    C0 c02 = new C0(c6.f(), c6.j());
                    c02.f();
                    this.f11853f = new C1750B(I.b.e(c02));
                }
                return this.f11853f;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // D.D
    public final B4.a m() {
        synchronized (this.f11851d) {
            try {
                C1772l c1772l = this.f11852e;
                if (c1772l == null) {
                    return new B4.a(this.f11849b);
                }
                return (B4.a) c1772l.f12010k.f1381c;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void n(C1772l c1772l) {
        synchronized (this.f11851d) {
            this.f11852e = c1772l;
            C1750B c1750b = this.f11853f;
            if (c1750b != null) {
                c1750b.b((androidx.lifecycle.E) c1772l.f12009i.f1383e);
            }
        }
        Integer num = (Integer) this.f11849b.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        num.getClass();
        int intValue = num.intValue();
        String d4 = AbstractC1781v.d("Device Level: ", intValue != 0 ? intValue != 1 ? intValue != 2 ? intValue != 3 ? intValue != 4 ? android.support.v4.media.session.a.l(intValue, "Unknown value: ") : "INFO_SUPPORTED_HARDWARE_LEVEL_EXTERNAL" : "INFO_SUPPORTED_HARDWARE_LEVEL_3" : "INFO_SUPPORTED_HARDWARE_LEVEL_LEGACY" : "INFO_SUPPORTED_HARDWARE_LEVEL_FULL" : "INFO_SUPPORTED_HARDWARE_LEVEL_LIMITED");
        String g2 = B5.a.g("Camera2CameraInfo");
        if (B5.a.f(4, g2)) {
            Log.i(g2, d4);
        }
    }
}
