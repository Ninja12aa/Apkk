package p302t0;

import android.graphics.Color;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: CamColor.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f35975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f35976b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f35977c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f35978d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f35979e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f35980f;

    public a(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18) {
        this.f35975a = f10;
        this.f35976b = f11;
        this.f35977c = f12;
        this.f35978d = f16;
        this.f35979e = f17;
        this.f35980f = f18;
    }

    @NonNull
    public static a a(int i10) {
        k kVar = k.f36013k;
        float fB = b.b(Color.red(i10));
        float fB2 = b.b(Color.green(i10));
        float fB3 = b.b(Color.blue(i10));
        float[][] fArr = b.f35984d;
        float[] fArr2 = fArr[0];
        float f10 = (fArr2[2] * fB3) + (fArr2[1] * fB2) + (fArr2[0] * fB);
        float[] fArr3 = fArr[1];
        float f11 = (fArr3[2] * fB3) + (fArr3[1] * fB2) + (fArr3[0] * fB);
        float[] fArr4 = fArr[2];
        float f12 = (fB3 * fArr4[2]) + (fB2 * fArr4[1]) + (fB * fArr4[0]);
        float[] fArr5 = {f10, f11, f12};
        float[][] fArr6 = b.f35981a;
        float[] fArr7 = fArr6[0];
        float f13 = (fArr7[2] * f12) + (fArr7[1] * f11) + (fArr7[0] * f10);
        float[] fArr8 = fArr6[1];
        float f14 = (fArr8[2] * f12) + (fArr8[1] * f11) + (fArr8[0] * f10);
        float[] fArr9 = fArr6[2];
        float f15 = (f12 * fArr9[2]) + (f11 * fArr9[1]) + (f10 * fArr9[0]);
        float[] fArr10 = kVar.f36020g;
        float f16 = fArr10[0] * f13;
        float f17 = fArr10[1] * f14;
        float f18 = fArr10[2] * f15;
        float fAbs = Math.abs(f16);
        float f19 = kVar.f36021h;
        float fPow = (float) Math.pow(((double) (fAbs * f19)) / 100.0d, 0.42d);
        float fPow2 = (float) Math.pow(((double) (Math.abs(f17) * f19)) / 100.0d, 0.42d);
        float fPow3 = (float) Math.pow(((double) (Math.abs(f18) * f19)) / 100.0d, 0.42d);
        float fSignum = ((Math.signum(f16) * 400.0f) * fPow) / (fPow + 27.13f);
        float fSignum2 = ((Math.signum(f17) * 400.0f) * fPow2) / (fPow2 + 27.13f);
        float fSignum3 = ((Math.signum(f18) * 400.0f) * fPow3) / (fPow3 + 27.13f);
        double d10 = fSignum3;
        float f20 = ((float) (((((double) fSignum2) * (-12.0d)) + (((double) fSignum) * 11.0d)) + d10)) / 11.0f;
        float f21 = ((float) (((double) (fSignum + fSignum2)) - (d10 * 2.0d))) / 9.0f;
        float f22 = fSignum2 * 20.0f;
        float f23 = ((21.0f * fSignum3) + ((fSignum * 20.0f) + f22)) / 20.0f;
        float f24 = (((fSignum * 40.0f) + f22) + fSignum3) / 20.0f;
        float fAtan2 = (((float) Math.atan2(f21, f20)) * 180.0f) / 3.1415927f;
        if (fAtan2 < 0.0f) {
            fAtan2 += 360.0f;
        } else if (fAtan2 >= 360.0f) {
            fAtan2 -= 360.0f;
        }
        float f25 = (3.1415927f * fAtan2) / 180.0f;
        float f26 = f24 * kVar.f36015b;
        float f27 = kVar.f36014a;
        float f28 = kVar.f36023j;
        float f29 = kVar.f36017d;
        float fPow4 = ((float) Math.pow(f26 / f27, f28 * f29)) * 100.0f;
        float f30 = f27 + 4.0f;
        float fSqrt = (4.0f / f29) * ((float) Math.sqrt(fPow4 / 100.0f)) * f30;
        float f31 = kVar.f36022i;
        float f32 = fSqrt * f31;
        float fPow5 = ((float) Math.pow(1.64d - Math.pow(0.29d, kVar.f36019f), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos(((((double) (((double) fAtan2) < 20.14d ? 360.0f + fAtan2 : fAtan2)) * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * kVar.f36018e) * kVar.f36016c) * ((float) Math.sqrt((f21 * f21) + (f20 * f20)))) / (f23 + 0.305f), 0.9d));
        float fSqrt2 = ((float) Math.sqrt(((double) fPow4) / 100.0d)) * fPow5;
        float f33 = fSqrt2 * f31;
        float fSqrt3 = ((float) Math.sqrt((fPow5 * f29) / f30)) * 50.0f;
        float f34 = (1.7f * fPow4) / ((0.007f * fPow4) + 1.0f);
        float fLog = ((float) Math.log((0.0228f * f33) + 1.0f)) * 43.85965f;
        double d11 = f25;
        float fCos = fLog * ((float) Math.cos(d11));
        float fSin = fLog * ((float) Math.sin(d11));
        fArr5[0] = fAtan2;
        fArr5[1] = fSqrt2;
        return new a(fArr5[0], fArr5[1], fPow4, f32, f33, fSqrt3, f34, fCos, fSin);
    }

    @NonNull
    public static a b(float f10, float f11, float f12) {
        k kVar = k.f36013k;
        double d10 = ((double) f10) / 100.0d;
        float fSqrt = (4.0f / kVar.f36017d) * ((float) Math.sqrt(d10));
        float f13 = kVar.f36014a + 4.0f;
        float f14 = kVar.f36022i;
        float f15 = fSqrt * f13 * f14;
        float f16 = f11 * f14;
        float fSqrt2 = ((float) Math.sqrt(((f11 / ((float) Math.sqrt(d10))) * kVar.f36017d) / f13)) * 50.0f;
        float f17 = (1.7f * f10) / ((0.007f * f10) + 1.0f);
        float fLog = ((float) Math.log((((double) f16) * 0.0228d) + 1.0d)) * 43.85965f;
        double d11 = (3.1415927f * f12) / 180.0f;
        return new a(f12, f11, f10, f15, f16, fSqrt2, f17, fLog * ((float) Math.cos(d11)), fLog * ((float) Math.sin(d11)));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    public final int c(@NonNull k kVar) {
        float fSqrt;
        float f10 = this.f35976b;
        double d10 = f10;
        float f11 = this.f35977c;
        if (d10 != 0.0d) {
            double d11 = f11;
            if (d11 == 0.0d) {
                fSqrt = 0.0f;
            } else {
                fSqrt = f10 / ((float) Math.sqrt(d11 / 100.0d));
            }
        } else {
            fSqrt = 0.0f;
        }
        float fPow = (float) Math.pow(((double) fSqrt) / Math.pow(1.64d - Math.pow(0.29d, kVar.f36019f), 0.73d), 1.1111111111111112d);
        double d12 = (this.f35975a * 3.1415927f) / 180.0f;
        float fCos = ((float) (Math.cos(2.0d + d12) + 3.8d)) * 0.25f;
        float fPow2 = kVar.f36014a * ((float) Math.pow(((double) f11) / 100.0d, (1.0d / ((double) kVar.f36017d)) / ((double) kVar.f36023j)));
        float f12 = fCos * 3846.1538f * kVar.f36018e * kVar.f36016c;
        float f13 = fPow2 / kVar.f36015b;
        float fSin = (float) Math.sin(d12);
        float fCos2 = (float) Math.cos(d12);
        float f14 = (((0.305f + f13) * 23.0f) * fPow) / (((fPow * 108.0f) * fSin) + (((11.0f * fPow) * fCos2) + (f12 * 23.0f)));
        float f15 = fCos2 * f14;
        float f16 = f14 * fSin;
        float f17 = f13 * 460.0f;
        float f18 = ((288.0f * f16) + ((451.0f * f15) + f17)) / 1403.0f;
        float f19 = ((f17 - (891.0f * f15)) - (261.0f * f16)) / 1403.0f;
        float f20 = ((f17 - (f15 * 220.0f)) - (f16 * 6300.0f)) / 1403.0f;
        float fMax = (float) Math.max(0.0d, (((double) Math.abs(f18)) * 27.13d) / (400.0d - ((double) Math.abs(f18))));
        float fSignum = Math.signum(f18);
        float f21 = 100.0f / kVar.f36021h;
        float fPow3 = fSignum * f21 * ((float) Math.pow(fMax, 2.380952380952381d));
        float fSignum2 = Math.signum(f19) * f21 * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f19)) * 27.13d) / (400.0d - ((double) Math.abs(f19)))), 2.380952380952381d));
        float fSignum3 = Math.signum(f20) * f21 * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f20)) * 27.13d) / (400.0d - ((double) Math.abs(f20)))), 2.380952380952381d));
        float[] fArr = kVar.f36020g;
        float f22 = fPow3 / fArr[0];
        float f23 = fSignum2 / fArr[1];
        float f24 = fSignum3 / fArr[2];
        float[][] fArr2 = b.f35982b;
        float[] fArr3 = fArr2[0];
        float f25 = (fArr3[2] * f24) + (fArr3[1] * f23) + (fArr3[0] * f22);
        float[] fArr4 = fArr2[1];
        float f26 = (fArr4[2] * f24) + (fArr4[1] * f23) + (fArr4[0] * f22);
        float[] fArr5 = fArr2[2];
        return p318u0.a.a(f25, f26, (f24 * fArr5[2]) + (f23 * fArr5[1]) + (f22 * fArr5[0]));
    }
}
