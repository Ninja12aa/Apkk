package n0;

import android.graphics.Color;
import o0.AbstractC1659a;

/* renamed from: n0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1622a {

    /* renamed from: a, reason: collision with root package name */
    public final float f11237a;

    /* renamed from: b, reason: collision with root package name */
    public final float f11238b;

    /* renamed from: c, reason: collision with root package name */
    public final float f11239c;

    /* renamed from: d, reason: collision with root package name */
    public final float f11240d;

    /* renamed from: e, reason: collision with root package name */
    public final float f11241e;

    /* renamed from: f, reason: collision with root package name */
    public final float f11242f;

    public C1622a(float f6, float f7, float f8, float f9, float f10, float f11) {
        this.f11237a = f6;
        this.f11238b = f7;
        this.f11239c = f8;
        this.f11240d = f9;
        this.f11241e = f10;
        this.f11242f = f11;
    }

    public static C1622a a(int i5) {
        k kVar = k.f11267k;
        float c6 = AbstractC1623b.c(Color.red(i5));
        float c7 = AbstractC1623b.c(Color.green(i5));
        float c8 = AbstractC1623b.c(Color.blue(i5));
        float[][] fArr = AbstractC1623b.f11246d;
        float[] fArr2 = fArr[0];
        float f6 = (fArr2[2] * c8) + (fArr2[1] * c7) + (fArr2[0] * c6);
        float[] fArr3 = fArr[1];
        float f7 = (fArr3[2] * c8) + (fArr3[1] * c7) + (fArr3[0] * c6);
        float[] fArr4 = fArr[2];
        float f8 = (c8 * fArr4[2]) + (c7 * fArr4[1]) + (c6 * fArr4[0]);
        float[][] fArr5 = AbstractC1623b.f11243a;
        float[] fArr6 = fArr5[0];
        float f9 = (fArr6[2] * f8) + (fArr6[1] * f7) + (fArr6[0] * f6);
        float[] fArr7 = fArr5[1];
        float f10 = (fArr7[2] * f8) + (fArr7[1] * f7) + (fArr7[0] * f6);
        float[] fArr8 = fArr5[2];
        float f11 = (f8 * fArr8[2]) + (f7 * fArr8[1]) + (f6 * fArr8[0]);
        float[] fArr9 = kVar.f11274g;
        float f12 = fArr9[0] * f9;
        float f13 = fArr9[1] * f10;
        float f14 = fArr9[2] * f11;
        float abs = Math.abs(f12);
        float f15 = kVar.f11275h;
        float pow = (float) Math.pow((abs * f15) / 100.0d, 0.42d);
        float pow2 = (float) Math.pow((Math.abs(f13) * f15) / 100.0d, 0.42d);
        float pow3 = (float) Math.pow((Math.abs(f14) * f15) / 100.0d, 0.42d);
        float signum = ((Math.signum(f12) * 400.0f) * pow) / (pow + 27.13f);
        float signum2 = ((Math.signum(f13) * 400.0f) * pow2) / (pow2 + 27.13f);
        float signum3 = ((Math.signum(f14) * 400.0f) * pow3) / (pow3 + 27.13f);
        double d4 = signum3;
        float f16 = ((float) (((signum2 * (-12.0d)) + (signum * 11.0d)) + d4)) / 11.0f;
        float f17 = ((float) ((signum + signum2) - (d4 * 2.0d))) / 9.0f;
        float f18 = signum2 * 20.0f;
        float f19 = ((21.0f * signum3) + ((signum * 20.0f) + f18)) / 20.0f;
        float f20 = (((signum * 40.0f) + f18) + signum3) / 20.0f;
        float atan2 = (((float) Math.atan2(f17, f16)) * 180.0f) / 3.1415927f;
        if (atan2 < 0.0f) {
            atan2 += 360.0f;
        } else if (atan2 >= 360.0f) {
            atan2 -= 360.0f;
        }
        float f21 = atan2;
        float f22 = (3.1415927f * f21) / 180.0f;
        float f23 = f20 * kVar.f11269b;
        float f24 = kVar.f11268a;
        float f25 = kVar.f11271d;
        float pow4 = ((float) Math.pow(f23 / f24, kVar.j * f25)) * 100.0f;
        Math.sqrt(pow4 / 100.0f);
        float f26 = f24 + 4.0f;
        float pow5 = ((float) Math.pow(1.64d - Math.pow(0.29d, kVar.f11273f), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos((((((double) f21) < 20.14d ? f21 + 360.0f : f21) * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * kVar.f11272e) * kVar.f11270c) * ((float) Math.sqrt((f17 * f17) + (f16 * f16)))) / (f19 + 0.305f), 0.9d)) * ((float) Math.sqrt(pow4 / 100.0d));
        float f27 = kVar.f11276i * pow5;
        Math.sqrt((r3 * f25) / f26);
        float f28 = (1.7f * pow4) / ((0.007f * pow4) + 1.0f);
        float log = ((float) Math.log((f27 * 0.0228f) + 1.0f)) * 43.85965f;
        double d6 = f22;
        return new C1622a(f21, pow5, pow4, f28, log * ((float) Math.cos(d6)), log * ((float) Math.sin(d6)));
    }

    public static C1622a b(float f6, float f7, float f8) {
        k kVar = k.f11267k;
        float f9 = kVar.f11271d;
        Math.sqrt(f6 / 100.0d);
        float f10 = kVar.f11268a + 4.0f;
        float f11 = kVar.f11276i * f7;
        Math.sqrt(((f7 / ((float) Math.sqrt(r1))) * kVar.f11271d) / f10);
        float f12 = (1.7f * f6) / ((0.007f * f6) + 1.0f);
        float log = ((float) Math.log((f11 * 0.0228d) + 1.0d)) * 43.85965f;
        double d4 = (3.1415927f * f8) / 180.0f;
        return new C1622a(f8, f7, f6, f12, log * ((float) Math.cos(d4)), log * ((float) Math.sin(d4)));
    }

    public final int c(k kVar) {
        float f6;
        float f7 = this.f11238b;
        double d4 = f7;
        float f8 = this.f11239c;
        if (d4 != 0.0d) {
            double d6 = f8;
            if (d6 != 0.0d) {
                f6 = f7 / ((float) Math.sqrt(d6 / 100.0d));
                float pow = (float) Math.pow(f6 / Math.pow(1.64d - Math.pow(0.29d, kVar.f11273f), 0.73d), 1.1111111111111112d);
                double d7 = (this.f11237a * 3.1415927f) / 180.0f;
                float cos = ((float) (Math.cos(2.0d + d7) + 3.8d)) * 0.25f;
                float pow2 = kVar.f11268a * ((float) Math.pow(f8 / 100.0d, (1.0d / kVar.f11271d) / kVar.j));
                float f9 = cos * 3846.1538f * kVar.f11272e * kVar.f11270c;
                float f10 = pow2 / kVar.f11269b;
                float sin = (float) Math.sin(d7);
                float cos2 = (float) Math.cos(d7);
                float f11 = (((0.305f + f10) * 23.0f) * pow) / (((pow * 108.0f) * sin) + (((11.0f * pow) * cos2) + (f9 * 23.0f)));
                float f12 = cos2 * f11;
                float f13 = f11 * sin;
                float f14 = f10 * 460.0f;
                float f15 = ((288.0f * f13) + ((451.0f * f12) + f14)) / 1403.0f;
                float f16 = ((f14 - (891.0f * f12)) - (261.0f * f13)) / 1403.0f;
                float f17 = ((f14 - (f12 * 220.0f)) - (f13 * 6300.0f)) / 1403.0f;
                float max = (float) Math.max(0.0d, (Math.abs(f15) * 27.13d) / (400.0d - Math.abs(f15)));
                float signum = Math.signum(f15);
                float f18 = 100.0f / kVar.f11275h;
                float pow3 = signum * f18 * ((float) Math.pow(max, 2.380952380952381d));
                float signum2 = Math.signum(f16) * f18 * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(f16) * 27.13d) / (400.0d - Math.abs(f16))), 2.380952380952381d));
                float signum3 = Math.signum(f17) * f18 * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(f17) * 27.13d) / (400.0d - Math.abs(f17))), 2.380952380952381d));
                float[] fArr = kVar.f11274g;
                float f19 = pow3 / fArr[0];
                float f20 = signum2 / fArr[1];
                float f21 = signum3 / fArr[2];
                float[][] fArr2 = AbstractC1623b.f11244b;
                float[] fArr3 = fArr2[0];
                float f22 = (fArr3[2] * f21) + (fArr3[1] * f20) + (fArr3[0] * f19);
                float[] fArr4 = fArr2[1];
                float f23 = (fArr4[2] * f21) + (fArr4[1] * f20) + (fArr4[0] * f19);
                float[] fArr5 = fArr2[2];
                return AbstractC1659a.a(f22, f23, (f21 * fArr5[2]) + (f20 * fArr5[1]) + (f19 * fArr5[0]));
            }
        }
        f6 = 0.0f;
        float pow4 = (float) Math.pow(f6 / Math.pow(1.64d - Math.pow(0.29d, kVar.f11273f), 0.73d), 1.1111111111111112d);
        double d72 = (this.f11237a * 3.1415927f) / 180.0f;
        float cos3 = ((float) (Math.cos(2.0d + d72) + 3.8d)) * 0.25f;
        float pow22 = kVar.f11268a * ((float) Math.pow(f8 / 100.0d, (1.0d / kVar.f11271d) / kVar.j));
        float f92 = cos3 * 3846.1538f * kVar.f11272e * kVar.f11270c;
        float f102 = pow22 / kVar.f11269b;
        float sin2 = (float) Math.sin(d72);
        float cos22 = (float) Math.cos(d72);
        float f112 = (((0.305f + f102) * 23.0f) * pow4) / (((pow4 * 108.0f) * sin2) + (((11.0f * pow4) * cos22) + (f92 * 23.0f)));
        float f122 = cos22 * f112;
        float f132 = f112 * sin2;
        float f142 = f102 * 460.0f;
        float f152 = ((288.0f * f132) + ((451.0f * f122) + f142)) / 1403.0f;
        float f162 = ((f142 - (891.0f * f122)) - (261.0f * f132)) / 1403.0f;
        float f172 = ((f142 - (f122 * 220.0f)) - (f132 * 6300.0f)) / 1403.0f;
        float max2 = (float) Math.max(0.0d, (Math.abs(f152) * 27.13d) / (400.0d - Math.abs(f152)));
        float signum4 = Math.signum(f152);
        float f182 = 100.0f / kVar.f11275h;
        float pow32 = signum4 * f182 * ((float) Math.pow(max2, 2.380952380952381d));
        float signum22 = Math.signum(f162) * f182 * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(f162) * 27.13d) / (400.0d - Math.abs(f162))), 2.380952380952381d));
        float signum32 = Math.signum(f172) * f182 * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(f172) * 27.13d) / (400.0d - Math.abs(f172))), 2.380952380952381d));
        float[] fArr6 = kVar.f11274g;
        float f192 = pow32 / fArr6[0];
        float f202 = signum22 / fArr6[1];
        float f212 = signum32 / fArr6[2];
        float[][] fArr22 = AbstractC1623b.f11244b;
        float[] fArr32 = fArr22[0];
        float f222 = (fArr32[2] * f212) + (fArr32[1] * f202) + (fArr32[0] * f192);
        float[] fArr42 = fArr22[1];
        float f232 = (fArr42[2] * f212) + (fArr42[1] * f202) + (fArr42[0] * f192);
        float[] fArr52 = fArr22[2];
        return AbstractC1659a.a(f222, f232, (f212 * fArr52[2]) + (f202 * fArr52[1]) + (f192 * fArr52[0]));
    }
}
