package e0;

import android.graphics.Color;
import f0.AbstractC0928a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: e0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0915a {

    /* renamed from: a, reason: collision with root package name */
    public final float f7261a;

    /* renamed from: b, reason: collision with root package name */
    public final float f7262b;

    /* renamed from: c, reason: collision with root package name */
    public final float f7263c;

    /* renamed from: d, reason: collision with root package name */
    public final float f7264d;

    /* renamed from: e, reason: collision with root package name */
    public final float f7265e;

    /* renamed from: f, reason: collision with root package name */
    public final float f7266f;

    public C0915a(float f2, float f6, float f7, float f8, float f9, float f10) {
        this.f7261a = f2;
        this.f7262b = f6;
        this.f7263c = f7;
        this.f7264d = f8;
        this.f7265e = f9;
        this.f7266f = f10;
    }

    public static C0915a a(int i6) {
        float f2;
        k kVar = k.f7291k;
        float c6 = AbstractC0916b.c(Color.red(i6));
        float c7 = AbstractC0916b.c(Color.green(i6));
        float c8 = AbstractC0916b.c(Color.blue(i6));
        float[][] fArr = AbstractC0916b.f7270d;
        float[] fArr2 = fArr[0];
        float f6 = (fArr2[2] * c8) + (fArr2[1] * c7) + (fArr2[0] * c6);
        float[] fArr3 = fArr[1];
        float f7 = (fArr3[2] * c8) + (fArr3[1] * c7) + (fArr3[0] * c6);
        float[] fArr4 = fArr[2];
        float f8 = (c8 * fArr4[2]) + (c7 * fArr4[1]) + (c6 * fArr4[0]);
        float[][] fArr5 = AbstractC0916b.f7267a;
        float[] fArr6 = fArr5[0];
        float f9 = (fArr6[2] * f8) + (fArr6[1] * f7) + (fArr6[0] * f6);
        float[] fArr7 = fArr5[1];
        float f10 = (fArr7[2] * f8) + (fArr7[1] * f7) + (fArr7[0] * f6);
        float[] fArr8 = fArr5[2];
        float f11 = (f8 * fArr8[2]) + (f7 * fArr8[1]) + (f6 * fArr8[0]);
        float[] fArr9 = kVar.f7298g;
        float f12 = kVar.f7300i;
        float f13 = kVar.f7295d;
        float f14 = kVar.f7292a;
        float f15 = fArr9[0] * f9;
        float f16 = fArr9[1] * f10;
        float f17 = fArr9[2] * f11;
        float f18 = kVar.f7299h;
        float pow = (float) Math.pow((Math.abs(f15) * f18) / 100.0d, 0.42d);
        float pow2 = (float) Math.pow((Math.abs(f16) * f18) / 100.0d, 0.42d);
        float pow3 = (float) Math.pow((Math.abs(f17) * f18) / 100.0d, 0.42d);
        float signum = ((Math.signum(f15) * 400.0f) * pow) / (pow + 27.13f);
        float signum2 = ((Math.signum(f16) * 400.0f) * pow2) / (pow2 + 27.13f);
        float signum3 = ((Math.signum(f17) * 400.0f) * pow3) / (pow3 + 27.13f);
        double d6 = signum3;
        float f19 = ((float) (((signum2 * (-12.0d)) + (signum * 11.0d)) + d6)) / 11.0f;
        float f20 = ((float) ((signum + signum2) - (d6 * 2.0d))) / 9.0f;
        float f21 = signum2 * 20.0f;
        float f22 = ((21.0f * signum3) + ((signum * 20.0f) + f21)) / 20.0f;
        float f23 = (((signum * 40.0f) + f21) + signum3) / 20.0f;
        float atan2 = (((float) Math.atan2(f20, f19)) * 180.0f) / 3.1415927f;
        if (atan2 < 0.0f) {
            atan2 += 360.0f;
        } else if (atan2 >= 360.0f) {
            atan2 -= 360.0f;
        }
        float f24 = (3.1415927f * atan2) / 180.0f;
        float pow4 = ((float) Math.pow((f23 * kVar.f7293b) / f14, kVar.j * f13)) * 100.0f;
        Math.sqrt(pow4 / 100.0f);
        float f25 = f14 + 4.0f;
        if (atan2 < 20.14d) {
            f2 = 360.0f + atan2;
        } else {
            f2 = atan2;
        }
        float pow5 = ((float) Math.pow(1.64d - Math.pow(0.29d, kVar.f7297f), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos(((f2 * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * kVar.f7296e) * kVar.f7294c) * ((float) Math.sqrt((f20 * f20) + (f19 * f19)))) / (f22 + 0.305f), 0.9d)) * ((float) Math.sqrt(pow4 / 100.0d));
        Math.sqrt((r0 * f13) / f25);
        float f26 = (1.7f * pow4) / ((0.007f * pow4) + 1.0f);
        float log = ((float) Math.log((f12 * pow5 * 0.0228f) + 1.0f)) * 43.85965f;
        double d7 = f24;
        return new C0915a(atan2, pow5, pow4, f26, log * ((float) Math.cos(d7)), log * ((float) Math.sin(d7)));
    }

    public static C0915a b(float f2, float f6, float f7) {
        k kVar = k.f7291k;
        float f8 = kVar.f7295d;
        Math.sqrt(f2 / 100.0d);
        float f9 = kVar.f7292a + 4.0f;
        float f10 = kVar.f7300i * f6;
        Math.sqrt(((f6 / ((float) Math.sqrt(r1))) * kVar.f7295d) / f9);
        float f11 = (1.7f * f2) / ((0.007f * f2) + 1.0f);
        float log = ((float) Math.log((f10 * 0.0228d) + 1.0d)) * 43.85965f;
        double d6 = (3.1415927f * f7) / 180.0f;
        return new C0915a(f7, f6, f2, f11, log * ((float) Math.cos(d6)), log * ((float) Math.sin(d6)));
    }

    public final int c(k kVar) {
        float f2;
        float f6 = this.f7262b;
        double d6 = f6;
        float f7 = this.f7263c;
        if (d6 != 0.0d) {
            double d7 = f7;
            if (d7 != 0.0d) {
                f2 = f6 / ((float) Math.sqrt(d7 / 100.0d));
                float f8 = kVar.f7297f;
                float f9 = kVar.f7299h;
                float pow = (float) Math.pow(f2 / Math.pow(1.64d - Math.pow(0.29d, f8), 0.73d), 1.1111111111111112d);
                double d8 = (this.f7261a * 3.1415927f) / 180.0f;
                float cos = ((float) (Math.cos(2.0d + d8) + 3.8d)) * 0.25f;
                float pow2 = kVar.f7292a * ((float) Math.pow(f7 / 100.0d, (1.0d / kVar.f7295d) / kVar.j));
                float f10 = cos * 3846.1538f * kVar.f7296e * kVar.f7294c;
                float f11 = pow2 / kVar.f7293b;
                float sin = (float) Math.sin(d8);
                float cos2 = (float) Math.cos(d8);
                float f12 = (((0.305f + f11) * 23.0f) * pow) / (((pow * 108.0f) * sin) + (((11.0f * pow) * cos2) + (f10 * 23.0f)));
                float f13 = cos2 * f12;
                float f14 = f12 * sin;
                float f15 = f11 * 460.0f;
                float f16 = ((288.0f * f14) + ((451.0f * f13) + f15)) / 1403.0f;
                float f17 = ((f15 - (891.0f * f13)) - (261.0f * f14)) / 1403.0f;
                float f18 = ((f15 - (f13 * 220.0f)) - (f14 * 6300.0f)) / 1403.0f;
                float f19 = 100.0f / f9;
                float signum = Math.signum(f16) * f19 * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(f16) * 27.13d) / (400.0d - Math.abs(f16))), 2.380952380952381d));
                float signum2 = Math.signum(f17) * f19 * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(f17) * 27.13d) / (400.0d - Math.abs(f17))), 2.380952380952381d));
                float signum3 = Math.signum(f18) * f19 * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(f18) * 27.13d) / (400.0d - Math.abs(f18))), 2.380952380952381d));
                float[] fArr = kVar.f7298g;
                float f20 = signum / fArr[0];
                float f21 = signum2 / fArr[1];
                float f22 = signum3 / fArr[2];
                float[][] fArr2 = AbstractC0916b.f7268b;
                float[] fArr3 = fArr2[0];
                float f23 = (fArr3[2] * f22) + (fArr3[1] * f21) + (fArr3[0] * f20);
                float[] fArr4 = fArr2[1];
                float f24 = (fArr4[2] * f22) + (fArr4[1] * f21) + (fArr4[0] * f20);
                float[] fArr5 = fArr2[2];
                return AbstractC0928a.a(f23, f24, (f22 * fArr5[2]) + (f21 * fArr5[1]) + (f20 * fArr5[0]));
            }
        }
        f2 = 0.0f;
        float f82 = kVar.f7297f;
        float f92 = kVar.f7299h;
        float pow3 = (float) Math.pow(f2 / Math.pow(1.64d - Math.pow(0.29d, f82), 0.73d), 1.1111111111111112d);
        double d82 = (this.f7261a * 3.1415927f) / 180.0f;
        float cos3 = ((float) (Math.cos(2.0d + d82) + 3.8d)) * 0.25f;
        float pow22 = kVar.f7292a * ((float) Math.pow(f7 / 100.0d, (1.0d / kVar.f7295d) / kVar.j));
        float f102 = cos3 * 3846.1538f * kVar.f7296e * kVar.f7294c;
        float f112 = pow22 / kVar.f7293b;
        float sin2 = (float) Math.sin(d82);
        float cos22 = (float) Math.cos(d82);
        float f122 = (((0.305f + f112) * 23.0f) * pow3) / (((pow3 * 108.0f) * sin2) + (((11.0f * pow3) * cos22) + (f102 * 23.0f)));
        float f132 = cos22 * f122;
        float f142 = f122 * sin2;
        float f152 = f112 * 460.0f;
        float f162 = ((288.0f * f142) + ((451.0f * f132) + f152)) / 1403.0f;
        float f172 = ((f152 - (891.0f * f132)) - (261.0f * f142)) / 1403.0f;
        float f182 = ((f152 - (f132 * 220.0f)) - (f142 * 6300.0f)) / 1403.0f;
        float f192 = 100.0f / f92;
        float signum4 = Math.signum(f162) * f192 * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(f162) * 27.13d) / (400.0d - Math.abs(f162))), 2.380952380952381d));
        float signum22 = Math.signum(f172) * f192 * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(f172) * 27.13d) / (400.0d - Math.abs(f172))), 2.380952380952381d));
        float signum32 = Math.signum(f182) * f192 * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(f182) * 27.13d) / (400.0d - Math.abs(f182))), 2.380952380952381d));
        float[] fArr6 = kVar.f7298g;
        float f202 = signum4 / fArr6[0];
        float f212 = signum22 / fArr6[1];
        float f222 = signum32 / fArr6[2];
        float[][] fArr22 = AbstractC0916b.f7268b;
        float[] fArr32 = fArr22[0];
        float f232 = (fArr32[2] * f222) + (fArr32[1] * f212) + (fArr32[0] * f202);
        float[] fArr42 = fArr22[1];
        float f242 = (fArr42[2] * f222) + (fArr42[1] * f212) + (fArr42[0] * f202);
        float[] fArr52 = fArr22[2];
        return AbstractC0928a.a(f232, f242, (f222 * fArr52[2]) + (f212 * fArr52[1]) + (f202 * fArr52[0]));
    }
}
