package androidx.core.content.res;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class k {

    /* renamed from: k, reason: collision with root package name */
    static final k f2723k = k(b.f2700c, (float) ((b.h(50.0f) * 63.66197723675813d) / 100.0d), 50.0f, 2.0f, false);

    /* renamed from: a, reason: collision with root package name */
    private final float f2724a;

    /* renamed from: b, reason: collision with root package name */
    private final float f2725b;

    /* renamed from: c, reason: collision with root package name */
    private final float f2726c;

    /* renamed from: d, reason: collision with root package name */
    private final float f2727d;

    /* renamed from: e, reason: collision with root package name */
    private final float f2728e;

    /* renamed from: f, reason: collision with root package name */
    private final float f2729f;

    /* renamed from: g, reason: collision with root package name */
    private final float[] f2730g;

    /* renamed from: h, reason: collision with root package name */
    private final float f2731h;

    /* renamed from: i, reason: collision with root package name */
    private final float f2732i;

    /* renamed from: j, reason: collision with root package name */
    private final float f2733j;

    private k(float f6, float f7, float f8, float f9, float f10, float f11, float[] fArr, float f12, float f13, float f14) {
        this.f2729f = f6;
        this.f2724a = f7;
        this.f2725b = f8;
        this.f2726c = f9;
        this.f2727d = f10;
        this.f2728e = f11;
        this.f2730g = fArr;
        this.f2731h = f12;
        this.f2732i = f13;
        this.f2733j = f14;
    }

    static k k(float[] fArr, float f6, float f7, float f8, boolean z6) {
        float d6;
        float exp;
        float[][] fArr2 = b.f2698a;
        float f9 = fArr[0];
        float[] fArr3 = fArr2[0];
        float f10 = fArr3[0] * f9;
        float f11 = fArr[1];
        float f12 = f10 + (fArr3[1] * f11);
        float f13 = fArr[2];
        float f14 = f12 + (fArr3[2] * f13);
        float[] fArr4 = fArr2[1];
        float f15 = (fArr4[0] * f9) + (fArr4[1] * f11) + (fArr4[2] * f13);
        float[] fArr5 = fArr2[2];
        float f16 = (f9 * fArr5[0]) + (f11 * fArr5[1]) + (f13 * fArr5[2]);
        float f17 = (f8 / 10.0f) + 0.8f;
        if (f17 >= 0.9d) {
            d6 = b.d(0.59f, 0.69f, (f17 - 0.9f) * 10.0f);
        } else {
            d6 = b.d(0.525f, 0.59f, (f17 - 0.8f) * 10.0f);
        }
        float f18 = d6;
        if (z6) {
            exp = 1.0f;
        } else {
            exp = (1.0f - (((float) Math.exp(((-f6) - 42.0f) / 92.0f)) * 0.2777778f)) * f17;
        }
        double d7 = exp;
        if (d7 > 1.0d) {
            exp = 1.0f;
        } else if (d7 < 0.0d) {
            exp = 0.0f;
        }
        float[] fArr6 = {(((100.0f / f14) * exp) + 1.0f) - exp, (((100.0f / f15) * exp) + 1.0f) - exp, (((100.0f / f16) * exp) + 1.0f) - exp};
        float f19 = 1.0f / ((5.0f * f6) + 1.0f);
        float f20 = f19 * f19 * f19 * f19;
        float f21 = 1.0f - f20;
        float cbrt = (f20 * f6) + (0.1f * f21 * f21 * ((float) Math.cbrt(f6 * 5.0d)));
        float h6 = b.h(f7) / fArr[1];
        double d8 = h6;
        float sqrt = ((float) Math.sqrt(d8)) + 1.48f;
        float pow = 0.725f / ((float) Math.pow(d8, 0.2d));
        float[] fArr7 = {(float) Math.pow(((fArr6[0] * cbrt) * f14) / 100.0d, 0.42d), (float) Math.pow(((fArr6[1] * cbrt) * f15) / 100.0d, 0.42d), (float) Math.pow(((fArr6[2] * cbrt) * f16) / 100.0d, 0.42d)};
        float f22 = fArr7[0];
        float f23 = (f22 * 400.0f) / (f22 + 27.13f);
        float f24 = fArr7[1];
        float f25 = (f24 * 400.0f) / (f24 + 27.13f);
        float f26 = fArr7[2];
        float[] fArr8 = {f23, f25, (400.0f * f26) / (f26 + 27.13f)};
        return new k(h6, ((fArr8[0] * 2.0f) + fArr8[1] + (fArr8[2] * 0.05f)) * pow, pow, pow, f18, f17, fArr6, cbrt, (float) Math.pow(cbrt, 0.25d), sqrt);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float a() {
        return this.f2724a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float b() {
        return this.f2727d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float c() {
        return this.f2731h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float d() {
        return this.f2732i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float e() {
        return this.f2729f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float f() {
        return this.f2725b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float g() {
        return this.f2728e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float h() {
        return this.f2726c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float[] i() {
        return this.f2730g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float j() {
        return this.f2733j;
    }
}
