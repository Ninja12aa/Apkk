package u;

import B.M0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class y0 implements M0 {

    /* renamed from: a, reason: collision with root package name */
    public float f13415a;

    /* renamed from: b, reason: collision with root package name */
    public final float f13416b;

    /* renamed from: c, reason: collision with root package name */
    public final float f13417c;

    /* renamed from: d, reason: collision with root package name */
    public float f13418d;

    public y0(float f2, float f6) {
        this.f13416b = f2;
        this.f13417c = f6;
    }

    @Override // B.M0
    public final float a() {
        return this.f13416b;
    }

    @Override // B.M0
    public final float b() {
        return this.f13415a;
    }

    @Override // B.M0
    public final float c() {
        return this.f13418d;
    }

    @Override // B.M0
    public final float d() {
        return this.f13417c;
    }

    public final void e(float f2) {
        if (f2 <= 1.0f && f2 >= 0.0f) {
            this.f13418d = f2;
            float f6 = this.f13416b;
            if (f2 != 1.0f) {
                float f7 = this.f13417c;
                if (f2 == 0.0f) {
                    f6 = f7;
                } else {
                    double d6 = 1.0f / f7;
                    double d7 = 1.0d / ((((1.0f / f6) - d6) * f2) + d6);
                    double d8 = f7;
                    double d9 = f6;
                    if (d7 < d8) {
                        d7 = d8;
                    } else if (d7 > d9) {
                        d7 = d9;
                    }
                    f6 = (float) d7;
                }
            }
            this.f13415a = f6;
            return;
        }
        throw new IllegalArgumentException("Requested linearZoom " + f2 + " is not within valid range [0..1]");
    }

    public final void f(float f2) {
        float f6 = this.f13416b;
        float f7 = this.f13417c;
        if (f2 <= f6 && f2 >= f7) {
            this.f13415a = f2;
            float f8 = 0.0f;
            if (f6 != f7) {
                if (f2 == f6) {
                    f8 = 1.0f;
                } else if (f2 != f7) {
                    float f9 = 1.0f / f7;
                    f8 = ((1.0f / f2) - f9) / ((1.0f / f6) - f9);
                }
            }
            this.f13418d = f8;
            return;
        }
        throw new IllegalArgumentException("Requested zoomRatio " + f2 + " is not within valid range [" + f7 + " , " + f6 + "]");
    }
}
