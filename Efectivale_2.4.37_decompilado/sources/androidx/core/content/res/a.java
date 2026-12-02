package androidx.core.content.res;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private final float f2689a;

    /* renamed from: b, reason: collision with root package name */
    private final float f2690b;

    /* renamed from: c, reason: collision with root package name */
    private final float f2691c;

    /* renamed from: d, reason: collision with root package name */
    private final float f2692d;

    /* renamed from: e, reason: collision with root package name */
    private final float f2693e;

    /* renamed from: f, reason: collision with root package name */
    private final float f2694f;

    /* renamed from: g, reason: collision with root package name */
    private final float f2695g;

    /* renamed from: h, reason: collision with root package name */
    private final float f2696h;

    /* renamed from: i, reason: collision with root package name */
    private final float f2697i;

    a(float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14) {
        this.f2689a = f6;
        this.f2690b = f7;
        this.f2691c = f8;
        this.f2692d = f9;
        this.f2693e = f10;
        this.f2694f = f11;
        this.f2695g = f12;
        this.f2696h = f13;
        this.f2697i = f14;
    }

    private static a b(float f6, float f7, float f8) {
        float f9 = 100.0f;
        float f10 = 1000.0f;
        float f11 = 0.0f;
        a aVar = null;
        float f12 = 1000.0f;
        while (Math.abs(f11 - f9) > 0.01f) {
            float f13 = ((f9 - f11) / 2.0f) + f11;
            int p6 = e(f13, f7, f6).p();
            float b7 = b.b(p6);
            float abs = Math.abs(f8 - b7);
            if (abs < 0.2f) {
                a c7 = c(p6);
                float a7 = c7.a(e(c7.k(), c7.i(), f6));
                if (a7 <= 1.0f) {
                    aVar = c7;
                    f10 = abs;
                    f12 = a7;
                }
            }
            if (f10 == 0.0f && f12 == 0.0f) {
                return aVar;
            }
            if (b7 < f8) {
                f11 = f13;
            } else {
                f9 = f13;
            }
        }
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static a c(int i6) {
        return d(i6, k.f2723k);
    }

    static a d(int i6, k kVar) {
        float f6;
        float[] f7 = b.f(i6);
        float[][] fArr = b.f2698a;
        float f8 = f7[0];
        float[] fArr2 = fArr[0];
        float f9 = fArr2[0] * f8;
        float f10 = f7[1];
        float f11 = f9 + (fArr2[1] * f10);
        float f12 = f7[2];
        float f13 = f11 + (fArr2[2] * f12);
        float[] fArr3 = fArr[1];
        float f14 = (fArr3[0] * f8) + (fArr3[1] * f10) + (fArr3[2] * f12);
        float[] fArr4 = fArr[2];
        float f15 = (f8 * fArr4[0]) + (f10 * fArr4[1]) + (f12 * fArr4[2]);
        float f16 = kVar.i()[0] * f13;
        float f17 = kVar.i()[1] * f14;
        float f18 = kVar.i()[2] * f15;
        float pow = (float) Math.pow((kVar.c() * Math.abs(f16)) / 100.0d, 0.42d);
        float pow2 = (float) Math.pow((kVar.c() * Math.abs(f17)) / 100.0d, 0.42d);
        float pow3 = (float) Math.pow((kVar.c() * Math.abs(f18)) / 100.0d, 0.42d);
        float signum = ((Math.signum(f16) * 400.0f) * pow) / (pow + 27.13f);
        float signum2 = ((Math.signum(f17) * 400.0f) * pow2) / (pow2 + 27.13f);
        float signum3 = ((Math.signum(f18) * 400.0f) * pow3) / (pow3 + 27.13f);
        double d6 = signum3;
        float f19 = ((float) (((signum * 11.0d) + (signum2 * (-12.0d))) + d6)) / 11.0f;
        float f20 = ((float) ((signum + signum2) - (d6 * 2.0d))) / 9.0f;
        float f21 = signum2 * 20.0f;
        float f22 = (((signum * 20.0f) + f21) + (21.0f * signum3)) / 20.0f;
        float f23 = (((signum * 40.0f) + f21) + signum3) / 20.0f;
        float atan2 = (((float) Math.atan2(f20, f19)) * 180.0f) / 3.1415927f;
        if (atan2 < 0.0f) {
            atan2 += 360.0f;
        } else if (atan2 >= 360.0f) {
            atan2 -= 360.0f;
        }
        float f24 = atan2;
        float f25 = (3.1415927f * f24) / 180.0f;
        float pow4 = ((float) Math.pow((f23 * kVar.f()) / kVar.a(), kVar.b() * kVar.j())) * 100.0f;
        float b7 = (4.0f / kVar.b()) * ((float) Math.sqrt(pow4 / 100.0f)) * (kVar.a() + 4.0f) * kVar.d();
        if (f24 < 20.14d) {
            f6 = 360.0f + f24;
        } else {
            f6 = f24;
        }
        float pow5 = ((float) Math.pow(1.64d - Math.pow(0.29d, kVar.e()), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos(((f6 * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * kVar.g()) * kVar.h()) * ((float) Math.sqrt((f19 * f19) + (f20 * f20)))) / (f22 + 0.305f), 0.9d)) * ((float) Math.sqrt(pow4 / 100.0d));
        float d7 = pow5 * kVar.d();
        float sqrt = ((float) Math.sqrt((r2 * kVar.b()) / (kVar.a() + 4.0f))) * 50.0f;
        float f26 = (1.7f * pow4) / ((0.007f * pow4) + 1.0f);
        float log = ((float) Math.log((0.0228f * d7) + 1.0f)) * 43.85965f;
        double d8 = f25;
        return new a(f24, pow5, pow4, b7, d7, sqrt, f26, log * ((float) Math.cos(d8)), log * ((float) Math.sin(d8)));
    }

    private static a e(float f6, float f7, float f8) {
        return f(f6, f7, f8, k.f2723k);
    }

    private static a f(float f6, float f7, float f8, k kVar) {
        float b7 = (4.0f / kVar.b()) * ((float) Math.sqrt(f6 / 100.0d)) * (kVar.a() + 4.0f) * kVar.d();
        float d6 = kVar.d() * f7;
        float sqrt = ((float) Math.sqrt(((f7 / ((float) Math.sqrt(r4))) * kVar.b()) / (kVar.a() + 4.0f))) * 50.0f;
        float f9 = (1.7f * f6) / ((0.007f * f6) + 1.0f);
        float log = ((float) Math.log((d6 * 0.0228d) + 1.0d)) * 43.85965f;
        double d7 = (3.1415927f * f8) / 180.0f;
        return new a(f8, f7, f6, b7, d6, sqrt, f9, ((float) Math.cos(d7)) * log, log * ((float) Math.sin(d7)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int m(float f6, float f7, float f8) {
        return n(f6, f7, f8, k.f2723k);
    }

    static int n(float f6, float f7, float f8, k kVar) {
        float min;
        if (f7 >= 1.0d && Math.round(f8) > 0.0d && Math.round(f8) < 100.0d) {
            if (f6 < 0.0f) {
                min = 0.0f;
            } else {
                min = Math.min(360.0f, f6);
            }
            a aVar = null;
            boolean z6 = true;
            float f9 = 0.0f;
            float f10 = f7;
            while (Math.abs(f9 - f7) >= 0.4f) {
                a b7 = b(min, f10, f8);
                if (z6) {
                    if (b7 != null) {
                        return b7.o(kVar);
                    }
                    f10 = ((f7 - f9) / 2.0f) + f9;
                    z6 = false;
                } else {
                    if (b7 == null) {
                        f7 = f10;
                    } else {
                        f9 = f10;
                        aVar = b7;
                    }
                    f10 = ((f7 - f9) / 2.0f) + f9;
                }
            }
            if (aVar == null) {
                return b.a(f8);
            }
            return aVar.o(kVar);
        }
        return b.a(f8);
    }

    float a(a aVar) {
        float l6 = l() - aVar.l();
        float g6 = g() - aVar.g();
        float h6 = h() - aVar.h();
        return (float) (Math.pow(Math.sqrt((l6 * l6) + (g6 * g6) + (h6 * h6)), 0.63d) * 1.41d);
    }

    float g() {
        return this.f2696h;
    }

    float h() {
        return this.f2697i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float i() {
        return this.f2690b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float j() {
        return this.f2689a;
    }

    float k() {
        return this.f2691c;
    }

    float l() {
        return this.f2695g;
    }

    int o(k kVar) {
        float f6;
        if (i() != 0.0d && k() != 0.0d) {
            f6 = i() / ((float) Math.sqrt(k() / 100.0d));
        } else {
            f6 = 0.0f;
        }
        float pow = (float) Math.pow(f6 / Math.pow(1.64d - Math.pow(0.29d, kVar.e()), 0.73d), 1.1111111111111112d);
        double j6 = (j() * 3.1415927f) / 180.0f;
        float cos = ((float) (Math.cos(2.0d + j6) + 3.8d)) * 0.25f;
        float a7 = kVar.a() * ((float) Math.pow(k() / 100.0d, (1.0d / kVar.b()) / kVar.j()));
        float g6 = cos * 3846.1538f * kVar.g() * kVar.h();
        float f7 = a7 / kVar.f();
        float sin = (float) Math.sin(j6);
        float cos2 = (float) Math.cos(j6);
        float f8 = (((0.305f + f7) * 23.0f) * pow) / (((g6 * 23.0f) + ((11.0f * pow) * cos2)) + ((pow * 108.0f) * sin));
        float f9 = cos2 * f8;
        float f10 = f8 * sin;
        float f11 = f7 * 460.0f;
        float f12 = (((451.0f * f9) + f11) + (288.0f * f10)) / 1403.0f;
        float f13 = ((f11 - (891.0f * f9)) - (261.0f * f10)) / 1403.0f;
        float signum = Math.signum(f12) * (100.0f / kVar.c()) * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(f12) * 27.13d) / (400.0d - Math.abs(f12))), 2.380952380952381d));
        float signum2 = Math.signum(f13) * (100.0f / kVar.c()) * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(f13) * 27.13d) / (400.0d - Math.abs(f13))), 2.380952380952381d));
        float signum3 = Math.signum(((f11 - (f9 * 220.0f)) - (f10 * 6300.0f)) / 1403.0f) * (100.0f / kVar.c()) * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(r8) * 27.13d) / (400.0d - Math.abs(r8))), 2.380952380952381d));
        float f14 = signum / kVar.i()[0];
        float f15 = signum2 / kVar.i()[1];
        float f16 = signum3 / kVar.i()[2];
        float[][] fArr = b.f2699b;
        float[] fArr2 = fArr[0];
        float f17 = (fArr2[0] * f14) + (fArr2[1] * f15) + (fArr2[2] * f16);
        float[] fArr3 = fArr[1];
        float f18 = (fArr3[0] * f14) + (fArr3[1] * f15) + (fArr3[2] * f16);
        float[] fArr4 = fArr[2];
        return androidx.core.graphics.a.b(f17, f18, (f14 * fArr4[0]) + (f15 * fArr4[1]) + (f16 * fArr4[2]));
    }

    int p() {
        return o(k.f2723k);
    }
}
