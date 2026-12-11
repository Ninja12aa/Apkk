package n0;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: k, reason: collision with root package name */
    public static final k f11267k;

    /* renamed from: a, reason: collision with root package name */
    public final float f11268a;

    /* renamed from: b, reason: collision with root package name */
    public final float f11269b;

    /* renamed from: c, reason: collision with root package name */
    public final float f11270c;

    /* renamed from: d, reason: collision with root package name */
    public final float f11271d;

    /* renamed from: e, reason: collision with root package name */
    public final float f11272e;

    /* renamed from: f, reason: collision with root package name */
    public final float f11273f;

    /* renamed from: g, reason: collision with root package name */
    public final float[] f11274g;

    /* renamed from: h, reason: collision with root package name */
    public final float f11275h;

    /* renamed from: i, reason: collision with root package name */
    public final float f11276i;
    public final float j;

    static {
        float[] fArr = AbstractC1623b.f11245c;
        float g2 = (float) ((AbstractC1623b.g() * 63.66197723675813d) / 100.0d);
        float[][] fArr2 = AbstractC1623b.f11243a;
        float f6 = fArr[0];
        float[] fArr3 = fArr2[0];
        float f7 = fArr3[0] * f6;
        float f8 = fArr[1];
        float f9 = (fArr3[1] * f8) + f7;
        float f10 = fArr[2];
        float f11 = (fArr3[2] * f10) + f9;
        float[] fArr4 = fArr2[1];
        float f12 = (fArr4[2] * f10) + (fArr4[1] * f8) + (fArr4[0] * f6);
        float[] fArr5 = fArr2[2];
        float f13 = (f10 * fArr5[2]) + (f8 * fArr5[1]) + (f6 * fArr5[0]);
        float f14 = ((double) 1.0f) >= 0.9d ? 0.69f : 0.655f;
        float exp = (1.0f - (((float) Math.exp(((-g2) - 42.0f) / 92.0f)) * 0.2777778f)) * 1.0f;
        double d4 = exp;
        if (d4 > 1.0d) {
            exp = 1.0f;
        } else if (d4 < 0.0d) {
            exp = 0.0f;
        }
        float f15 = 1.0f / ((5.0f * g2) + 1.0f);
        float f16 = f15 * f15 * f15 * f15;
        float f17 = 1.0f - f16;
        float cbrt = (0.1f * f17 * f17 * ((float) Math.cbrt(g2 * 5.0d))) + (f16 * g2);
        float g6 = AbstractC1623b.g() / fArr[1];
        double d6 = g6;
        float sqrt = ((float) Math.sqrt(d6)) + 1.48f;
        float pow = 0.725f / ((float) Math.pow(d6, 0.2d));
        float[] fArr6 = {(float) Math.pow(((r9[0] * cbrt) * f11) / 100.0d, 0.42d), (float) Math.pow(((r9[1] * cbrt) * f12) / 100.0d, 0.42d), (float) Math.pow(((r9[2] * cbrt) * f13) / 100.0d, 0.42d)};
        float f18 = fArr6[0];
        float f19 = (f18 * 400.0f) / (f18 + 27.13f);
        float f20 = fArr6[1];
        float f21 = (f20 * 400.0f) / (f20 + 27.13f);
        float f22 = fArr6[2];
        float[] fArr7 = {f19, f21, (400.0f * f22) / (f22 + 27.13f)};
        f11267k = new k(g6, ((fArr7[2] * 0.05f) + (fArr7[0] * 2.0f) + fArr7[1]) * pow, pow, pow, f14, 1.0f, new float[]{(((100.0f / f11) * exp) + 1.0f) - exp, (((100.0f / f12) * exp) + 1.0f) - exp, (((100.0f / f13) * exp) + 1.0f) - exp}, cbrt, (float) Math.pow(cbrt, 0.25d), sqrt);
    }

    public k(float f6, float f7, float f8, float f9, float f10, float f11, float[] fArr, float f12, float f13, float f14) {
        this.f11273f = f6;
        this.f11268a = f7;
        this.f11269b = f8;
        this.f11270c = f9;
        this.f11271d = f10;
        this.f11272e = f11;
        this.f11274g = fArr;
        this.f11275h = f12;
        this.f11276i = f13;
        this.j = f14;
    }
}
