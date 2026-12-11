package u;

import B.I0;

/* loaded from: classes.dex */
public final class C0 implements I0 {

    /* renamed from: a, reason: collision with root package name */
    public float f11857a;

    /* renamed from: b, reason: collision with root package name */
    public final float f11858b;

    /* renamed from: c, reason: collision with root package name */
    public final float f11859c;

    /* renamed from: d, reason: collision with root package name */
    public float f11860d;

    public C0(float f6, float f7) {
        this.f11858b = f6;
        this.f11859c = f7;
    }

    @Override // B.I0
    public final float a() {
        return this.f11858b;
    }

    @Override // B.I0
    public final float b() {
        return this.f11857a;
    }

    @Override // B.I0
    public final float c() {
        return this.f11860d;
    }

    @Override // B.I0
    public final float d() {
        return this.f11859c;
    }

    public final void e(float f6) {
        if (f6 > 1.0f || f6 < 0.0f) {
            throw new IllegalArgumentException("Requested linearZoom " + f6 + " is not within valid range [0..1]");
        }
        this.f11860d = f6;
        float f7 = this.f11858b;
        if (f6 != 1.0f) {
            float f8 = this.f11859c;
            if (f6 == 0.0f) {
                f7 = f8;
            } else {
                double d4 = 1.0f / f8;
                double d6 = 1.0d / ((((1.0f / f7) - d4) * f6) + d4);
                double d7 = f8;
                double d8 = f7;
                if (d6 < d7) {
                    d6 = d7;
                } else if (d6 > d8) {
                    d6 = d8;
                }
                f7 = (float) d6;
            }
        }
        this.f11857a = f7;
    }

    public final void f() {
        float f6 = 1.0f;
        float f7 = this.f11858b;
        float f8 = this.f11859c;
        if (1.0f > f7 || 1.0f < f8) {
            throw new IllegalArgumentException("Requested zoomRatio 1.0 is not within valid range [" + f8 + " , " + f7 + "]");
        }
        this.f11857a = 1.0f;
        if (f7 != f8) {
            if (1.0f != f7) {
                if (1.0f != f8) {
                    float f9 = 1.0f / f8;
                    f6 = (1.0f - f9) / ((1.0f / f7) - f9);
                }
            }
            this.f11860d = f6;
        }
        f6 = 0.0f;
        this.f11860d = f6;
    }
}
