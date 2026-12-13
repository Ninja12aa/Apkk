package K;

import android.graphics.Color;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final float f3982a;

    /* renamed from: b, reason: collision with root package name */
    public final float f3983b;

    /* renamed from: c, reason: collision with root package name */
    public final float f3984c;

    /* renamed from: d, reason: collision with root package name */
    public final float f3985d;

    /* renamed from: e, reason: collision with root package name */
    public final float f3986e;

    /* renamed from: f, reason: collision with root package name */
    public final float f3987f;

    public a(float f9, float f10, float f11, float f12, float f13, float f14) {
        this.f3982a = f9;
        this.f3983b = f10;
        this.f3984c = f11;
        this.f3985d = f12;
        this.f3986e = f13;
        this.f3987f = f14;
    }

    public static a a(int i9) {
        l lVar = l.f4015k;
        float f9 = b.f(Color.red(i9));
        float f10 = b.f(Color.green(i9));
        float f11 = b.f(Color.blue(i9));
        float[][] fArr = b.f3991d;
        float[] fArr2 = fArr[0];
        float f12 = (fArr2[2] * f11) + (fArr2[1] * f10) + (fArr2[0] * f9);
        float[] fArr3 = fArr[1];
        float f13 = (fArr3[2] * f11) + (fArr3[1] * f10) + (fArr3[0] * f9);
        float[] fArr4 = fArr[2];
        float f14 = (f11 * fArr4[2]) + (f10 * fArr4[1]) + (f9 * fArr4[0]);
        float[][] fArr5 = b.f3988a;
        float[] fArr6 = fArr5[0];
        float f15 = (fArr6[2] * f14) + (fArr6[1] * f13) + (fArr6[0] * f12);
        float[] fArr7 = fArr5[1];
        float f16 = (fArr7[2] * f14) + (fArr7[1] * f13) + (fArr7[0] * f12);
        float[] fArr8 = fArr5[2];
        float f17 = (f14 * fArr8[2]) + (f13 * fArr8[1]) + (f12 * fArr8[0]);
        float[] fArr9 = lVar.f4022g;
        float f18 = fArr9[0] * f15;
        float f19 = fArr9[1] * f16;
        float f20 = fArr9[2] * f17;
        float abs = Math.abs(f18);
        float f21 = lVar.f4023h;
        float pow = (float) Math.pow((abs * f21) / 100.0d, 0.42d);
        float pow2 = (float) Math.pow((Math.abs(f19) * f21) / 100.0d, 0.42d);
        float pow3 = (float) Math.pow((Math.abs(f20) * f21) / 100.0d, 0.42d);
        float signum = ((Math.signum(f18) * 400.0f) * pow) / (pow + 27.13f);
        float signum2 = ((Math.signum(f19) * 400.0f) * pow2) / (pow2 + 27.13f);
        float signum3 = ((Math.signum(f20) * 400.0f) * pow3) / (pow3 + 27.13f);
        double d4 = signum3;
        float f22 = ((float) (((signum2 * (-12.0d)) + (signum * 11.0d)) + d4)) / 11.0f;
        float f23 = ((float) ((signum + signum2) - (d4 * 2.0d))) / 9.0f;
        float f24 = signum2 * 20.0f;
        float f25 = ((21.0f * signum3) + ((signum * 20.0f) + f24)) / 20.0f;
        float f26 = (((signum * 40.0f) + f24) + signum3) / 20.0f;
        float atan2 = (((float) Math.atan2(f23, f22)) * 180.0f) / 3.1415927f;
        if (atan2 < 0.0f) {
            atan2 += 360.0f;
        } else if (atan2 >= 360.0f) {
            atan2 -= 360.0f;
        }
        float f27 = atan2;
        float f28 = (3.1415927f * f27) / 180.0f;
        float f29 = f26 * lVar.f4017b;
        float f30 = lVar.f4016a;
        float f31 = lVar.f4019d;
        float pow4 = ((float) Math.pow(f29 / f30, lVar.f4025j * f31)) * 100.0f;
        Math.sqrt(pow4 / 100.0f);
        float f32 = f30 + 4.0f;
        float pow5 = ((float) Math.pow(1.64d - Math.pow(0.29d, lVar.f4021f), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos((((((double) f27) < 20.14d ? f27 + 360.0f : f27) * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * lVar.f4020e) * lVar.f4018c) * ((float) Math.sqrt((f23 * f23) + (f22 * f22)))) / (f25 + 0.305f), 0.9d)) * ((float) Math.sqrt(pow4 / 100.0d));
        float f33 = lVar.f4024i * pow5;
        Math.sqrt((r3 * f31) / f32);
        float f34 = (1.7f * pow4) / ((0.007f * pow4) + 1.0f);
        float log = ((float) Math.log((f33 * 0.0228f) + 1.0f)) * 43.85965f;
        double d7 = f28;
        return new a(f27, pow5, pow4, f34, log * ((float) Math.cos(d7)), log * ((float) Math.sin(d7)));
    }

    public static a b(float f9, float f10, float f11) {
        l lVar = l.f4015k;
        float f12 = lVar.f4019d;
        Math.sqrt(f9 / 100.0d);
        float f13 = lVar.f4016a + 4.0f;
        float f14 = lVar.f4024i * f10;
        Math.sqrt(((f10 / ((float) Math.sqrt(r1))) * lVar.f4019d) / f13);
        float f15 = (1.7f * f9) / ((0.007f * f9) + 1.0f);
        float log = ((float) Math.log((f14 * 0.0228d) + 1.0d)) * 43.85965f;
        double d4 = (3.1415927f * f11) / 180.0f;
        return new a(f11, f10, f9, f15, log * ((float) Math.cos(d4)), log * ((float) Math.sin(d4)));
    }

    public final int c(l lVar) {
        float f9;
        float f10 = this.f3983b;
        double d4 = f10;
        float f11 = this.f3984c;
        if (d4 != 0.0d) {
            double d7 = f11;
            if (d7 != 0.0d) {
                f9 = f10 / ((float) Math.sqrt(d7 / 100.0d));
                float pow = (float) Math.pow(f9 / Math.pow(1.64d - Math.pow(0.29d, lVar.f4021f), 0.73d), 1.1111111111111112d);
                double d9 = (this.f3982a * 3.1415927f) / 180.0f;
                float cos = ((float) (Math.cos(2.0d + d9) + 3.8d)) * 0.25f;
                float pow2 = lVar.f4016a * ((float) Math.pow(f11 / 100.0d, (1.0d / lVar.f4019d) / lVar.f4025j));
                float f12 = cos * 3846.1538f * lVar.f4020e * lVar.f4018c;
                float f13 = pow2 / lVar.f4017b;
                float sin = (float) Math.sin(d9);
                float cos2 = (float) Math.cos(d9);
                float f14 = (((0.305f + f13) * 23.0f) * pow) / (((pow * 108.0f) * sin) + (((11.0f * pow) * cos2) + (f12 * 23.0f)));
                float f15 = cos2 * f14;
                float f16 = f14 * sin;
                float f17 = f13 * 460.0f;
                float f18 = ((288.0f * f16) + ((451.0f * f15) + f17)) / 1403.0f;
                float f19 = ((f17 - (891.0f * f15)) - (261.0f * f16)) / 1403.0f;
                float f20 = ((f17 - (f15 * 220.0f)) - (f16 * 6300.0f)) / 1403.0f;
                float max = (float) Math.max(0.0d, (Math.abs(f18) * 27.13d) / (400.0d - Math.abs(f18)));
                float signum = Math.signum(f18);
                float f21 = 100.0f / lVar.f4023h;
                float pow3 = signum * f21 * ((float) Math.pow(max, 2.380952380952381d));
                float signum2 = Math.signum(f19) * f21 * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(f19) * 27.13d) / (400.0d - Math.abs(f19))), 2.380952380952381d));
                float signum3 = Math.signum(f20) * f21 * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(f20) * 27.13d) / (400.0d - Math.abs(f20))), 2.380952380952381d));
                float[] fArr = lVar.f4022g;
                float f22 = pow3 / fArr[0];
                float f23 = signum2 / fArr[1];
                float f24 = signum3 / fArr[2];
                float[][] fArr2 = b.f3989b;
                float[] fArr3 = fArr2[0];
                float f25 = (fArr3[2] * f24) + (fArr3[1] * f23) + (fArr3[0] * f22);
                float[] fArr4 = fArr2[1];
                float f26 = (fArr4[2] * f24) + (fArr4[1] * f23) + (fArr4[0] * f22);
                float[] fArr5 = fArr2[2];
                return L.a.a(f25, f26, (f24 * fArr5[2]) + (f23 * fArr5[1]) + (f22 * fArr5[0]));
            }
        }
        f9 = 0.0f;
        float pow4 = (float) Math.pow(f9 / Math.pow(1.64d - Math.pow(0.29d, lVar.f4021f), 0.73d), 1.1111111111111112d);
        double d92 = (this.f3982a * 3.1415927f) / 180.0f;
        float cos3 = ((float) (Math.cos(2.0d + d92) + 3.8d)) * 0.25f;
        float pow22 = lVar.f4016a * ((float) Math.pow(f11 / 100.0d, (1.0d / lVar.f4019d) / lVar.f4025j));
        float f122 = cos3 * 3846.1538f * lVar.f4020e * lVar.f4018c;
        float f132 = pow22 / lVar.f4017b;
        float sin2 = (float) Math.sin(d92);
        float cos22 = (float) Math.cos(d92);
        float f142 = (((0.305f + f132) * 23.0f) * pow4) / (((pow4 * 108.0f) * sin2) + (((11.0f * pow4) * cos22) + (f122 * 23.0f)));
        float f152 = cos22 * f142;
        float f162 = f142 * sin2;
        float f172 = f132 * 460.0f;
        float f182 = ((288.0f * f162) + ((451.0f * f152) + f172)) / 1403.0f;
        float f192 = ((f172 - (891.0f * f152)) - (261.0f * f162)) / 1403.0f;
        float f202 = ((f172 - (f152 * 220.0f)) - (f162 * 6300.0f)) / 1403.0f;
        float max2 = (float) Math.max(0.0d, (Math.abs(f182) * 27.13d) / (400.0d - Math.abs(f182)));
        float signum4 = Math.signum(f182);
        float f212 = 100.0f / lVar.f4023h;
        float pow32 = signum4 * f212 * ((float) Math.pow(max2, 2.380952380952381d));
        float signum22 = Math.signum(f192) * f212 * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(f192) * 27.13d) / (400.0d - Math.abs(f192))), 2.380952380952381d));
        float signum32 = Math.signum(f202) * f212 * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(f202) * 27.13d) / (400.0d - Math.abs(f202))), 2.380952380952381d));
        float[] fArr6 = lVar.f4022g;
        float f222 = pow32 / fArr6[0];
        float f232 = signum22 / fArr6[1];
        float f242 = signum32 / fArr6[2];
        float[][] fArr22 = b.f3989b;
        float[] fArr32 = fArr22[0];
        float f252 = (fArr32[2] * f242) + (fArr32[1] * f232) + (fArr32[0] * f222);
        float[] fArr42 = fArr22[1];
        float f262 = (fArr42[2] * f242) + (fArr42[1] * f232) + (fArr42[0] * f222);
        float[] fArr52 = fArr22[2];
        return L.a.a(f252, f262, (f242 * fArr52[2]) + (f232 * fArr52[1]) + (f222 * fArr52[0]));
    }
}
