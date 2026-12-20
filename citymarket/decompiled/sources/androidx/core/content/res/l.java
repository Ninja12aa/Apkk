package androidx.core.content.res;

/* loaded from: classes.dex */
final class l {

    /* renamed from: k, reason: collision with root package name */
    static final l f2785k = k(b.f2751c, (float) ((b.h(50.0f) * 63.66197723675813d) / 100.0d), 50.0f, 2.0f, false);

    /* renamed from: a, reason: collision with root package name */
    private final float f2786a;

    /* renamed from: b, reason: collision with root package name */
    private final float f2787b;

    /* renamed from: c, reason: collision with root package name */
    private final float f2788c;

    /* renamed from: d, reason: collision with root package name */
    private final float f2789d;

    /* renamed from: e, reason: collision with root package name */
    private final float f2790e;

    /* renamed from: f, reason: collision with root package name */
    private final float f2791f;

    /* renamed from: g, reason: collision with root package name */
    private final float[] f2792g;

    /* renamed from: h, reason: collision with root package name */
    private final float f2793h;

    /* renamed from: i, reason: collision with root package name */
    private final float f2794i;

    /* renamed from: j, reason: collision with root package name */
    private final float f2795j;

    private l(float f10, float f11, float f12, float f13, float f14, float f15, float[] fArr, float f16, float f17, float f18) {
        this.f2791f = f10;
        this.f2786a = f11;
        this.f2787b = f12;
        this.f2788c = f13;
        this.f2789d = f14;
        this.f2790e = f15;
        this.f2792g = fArr;
        this.f2793h = f16;
        this.f2794i = f17;
        this.f2795j = f18;
    }

    static l k(float[] fArr, float f10, float f11, float f12, boolean z10) {
        float[][] fArr2 = b.f2749a;
        float f13 = fArr[0];
        float[] fArr3 = fArr2[0];
        float f14 = fArr3[0] * f13;
        float f15 = fArr[1];
        float f16 = f14 + (fArr3[1] * f15);
        float f17 = fArr[2];
        float f18 = f16 + (fArr3[2] * f17);
        float[] fArr4 = fArr2[1];
        float f19 = (fArr4[0] * f13) + (fArr4[1] * f15) + (fArr4[2] * f17);
        float[] fArr5 = fArr2[2];
        float f20 = (f13 * fArr5[0]) + (f15 * fArr5[1]) + (f17 * fArr5[2]);
        float f21 = (f12 / 10.0f) + 0.8f;
        float d10 = ((double) f21) >= 0.9d ? b.d(0.59f, 0.69f, (f21 - 0.9f) * 10.0f) : b.d(0.525f, 0.59f, (f21 - 0.8f) * 10.0f);
        float exp = z10 ? 1.0f : (1.0f - (((float) Math.exp(((-f10) - 42.0f) / 92.0f)) * 0.2777778f)) * f21;
        double d11 = exp;
        if (d11 > 1.0d) {
            exp = 1.0f;
        } else if (d11 < 0.0d) {
            exp = 0.0f;
        }
        float[] fArr6 = {(((100.0f / f18) * exp) + 1.0f) - exp, (((100.0f / f19) * exp) + 1.0f) - exp, (((100.0f / f20) * exp) + 1.0f) - exp};
        float f22 = 1.0f / ((5.0f * f10) + 1.0f);
        float f23 = f22 * f22 * f22 * f22;
        float f24 = 1.0f - f23;
        float cbrt = (f23 * f10) + (0.1f * f24 * f24 * ((float) Math.cbrt(f10 * 5.0d)));
        float h10 = b.h(f11) / fArr[1];
        double d12 = h10;
        float sqrt = ((float) Math.sqrt(d12)) + 1.48f;
        float pow = 0.725f / ((float) Math.pow(d12, 0.2d));
        float pow2 = (float) Math.pow(((fArr6[2] * cbrt) * f20) / 100.0d, 0.42d);
        float[] fArr7 = {(float) Math.pow(((fArr6[0] * cbrt) * f18) / 100.0d, 0.42d), (float) Math.pow(((fArr6[1] * cbrt) * f19) / 100.0d, 0.42d), pow2};
        float f25 = fArr7[0];
        float f26 = fArr7[1];
        return new l(h10, ((((f25 * 400.0f) / (f25 + 27.13f)) * 2.0f) + ((f26 * 400.0f) / (f26 + 27.13f)) + (((400.0f * pow2) / (pow2 + 27.13f)) * 0.05f)) * pow, pow, pow, d10, f21, fArr6, cbrt, (float) Math.pow(cbrt, 0.25d), sqrt);
    }

    float a() {
        return this.f2786a;
    }

    float b() {
        return this.f2789d;
    }

    float c() {
        return this.f2793h;
    }

    float d() {
        return this.f2794i;
    }

    float e() {
        return this.f2791f;
    }

    float f() {
        return this.f2787b;
    }

    float g() {
        return this.f2790e;
    }

    float h() {
        return this.f2788c;
    }

    float[] i() {
        return this.f2792g;
    }

    float j() {
        return this.f2795j;
    }
}
