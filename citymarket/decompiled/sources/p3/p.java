package p3;

import e3.u;
import java.io.Serializable;
import u3.g0;

/* loaded from: classes.dex */
public final class p implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    private double f32621a;

    /* renamed from: b, reason: collision with root package name */
    private int f32622b;

    /* renamed from: c, reason: collision with root package name */
    private float f32623c;

    public p(r3.k kVar) {
        int intValue;
        aa.k.f(kVar, "properties");
        String k10 = kVar.k("line-height");
        aa.k.e(k10, "properties.optStringProperty(\"line-height\")");
        if (k10.length() > 0) {
            double u10 = g0.f34473r.u(k10, 0.0d);
            this.f32621a = u10;
            if (u10 == 0.0d) {
                if (ha.q.m(k10, "%", false, 2, null)) {
                    e3.u a10 = e3.u.a(k10);
                    if (a10 == null || a10.f27218a != u.a.PERCENT) {
                        return;
                    }
                    this.f32623c = a10.f27219b;
                    return;
                }
                Integer H = g0.f34473r.H(k10, "dip");
                if (H != null) {
                    intValue = g0.f34458c.f(H.intValue());
                } else {
                    Integer H2 = g0.f34473r.H(k10, "px");
                    if (H2 == null) {
                        return;
                    } else {
                        intValue = H2.intValue();
                    }
                }
                this.f32622b = intValue;
            }
        }
    }

    public final double a() {
        return this.f32621a;
    }

    public final int b() {
        return this.f32622b;
    }

    public final float c() {
        return this.f32623c;
    }
}
