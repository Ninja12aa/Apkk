package e0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class k {

    /* renamed from: k, reason: collision with root package name */
    public static final k f7291k;

    /* renamed from: a, reason: collision with root package name */
    public final float f7292a;

    /* renamed from: b, reason: collision with root package name */
    public final float f7293b;

    /* renamed from: c, reason: collision with root package name */
    public final float f7294c;

    /* renamed from: d, reason: collision with root package name */
    public final float f7295d;

    /* renamed from: e, reason: collision with root package name */
    public final float f7296e;

    /* renamed from: f, reason: collision with root package name */
    public final float f7297f;

    /* renamed from: g, reason: collision with root package name */
    public final float[] f7298g;

    /* renamed from: h, reason: collision with root package name */
    public final float f7299h;

    /* renamed from: i, reason: collision with root package name */
    public final float f7300i;
    public final float j;

    static {
        float f2;
        float g6 = (float) ((AbstractC0916b.g() * 63.66197723675813d) / 100.0d);
        float[] fArr = AbstractC0916b.f7269c;
        float f6 = fArr[0];
        float[][] fArr2 = AbstractC0916b.f7267a;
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
        if (1.0f >= 0.9d) {
            f2 = 0.69f;
        } else {
            f2 = 0.655f;
        }
        float f14 = f2;
        float exp = (1.0f - (((float) Math.exp(((-g6) - 42.0f) / 92.0f)) * 0.2777778f)) * 1.0f;
        double d6 = exp;
        if (d6 > 1.0d) {
            exp = 1.0f;
        } else if (d6 < 0.0d) {
            exp = 0.0f;
        }
        float f15 = 1.0f / ((5.0f * g6) + 1.0f);
        float f16 = f15 * f15 * f15 * f15;
        float f17 = 1.0f - f16;
        float cbrt = (0.1f * f17 * f17 * ((float) Math.cbrt(g6 * 5.0d))) + (f16 * g6);
        float g7 = AbstractC0916b.g() / fArr[1];
        double d7 = g7;
        float sqrt = ((float) Math.sqrt(d7)) + 1.48f;
        float pow = 0.725f / ((float) Math.pow(d7, 0.2d));
        float[] fArr6 = {(float) Math.pow(((r2[0] * cbrt) * f11) / 100.0d, 0.42d), (float) Math.pow(((r2[1] * cbrt) * f12) / 100.0d, 0.42d), (float) Math.pow(((r2[2] * cbrt) * f13) / 100.0d, 0.42d)};
        float f18 = fArr6[0];
        float f19 = (f18 * 400.0f) / (f18 + 27.13f);
        float f20 = fArr6[1];
        float f21 = (f20 * 400.0f) / (f20 + 27.13f);
        float f22 = fArr6[2];
        float[] fArr7 = {f19, f21, (400.0f * f22) / (f22 + 27.13f)};
        f7291k = new k(g7, ((fArr7[2] * 0.05f) + (fArr7[0] * 2.0f) + fArr7[1]) * pow, pow, pow, f14, 1.0f, new float[]{(((100.0f / f11) * exp) + 1.0f) - exp, (((100.0f / f12) * exp) + 1.0f) - exp, (((100.0f / f13) * exp) + 1.0f) - exp}, cbrt, (float) Math.pow(cbrt, 0.25d), sqrt);
    }

    public k(float f2, float f6, float f7, float f8, float f9, float f10, float[] fArr, float f11, float f12, float f13) {
        this.f7297f = f2;
        this.f7292a = f6;
        this.f7293b = f7;
        this.f7294c = f8;
        this.f7295d = f9;
        this.f7296e = f10;
        this.f7298g = fArr;
        this.f7299h = f11;
        this.f7300i = f12;
        this.j = f13;
    }
}
