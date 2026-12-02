package androidx.core.graphics;

import android.graphics.Color;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private static final ThreadLocal f2736a = new ThreadLocal();

    public static void a(int i6, int i7, int i8, double[] dArr) {
        double pow;
        double pow2;
        double pow3;
        if (dArr.length == 3) {
            double d6 = i6 / 255.0d;
            if (d6 < 0.04045d) {
                pow = d6 / 12.92d;
            } else {
                pow = Math.pow((d6 + 0.055d) / 1.055d, 2.4d);
            }
            double d7 = i7 / 255.0d;
            if (d7 < 0.04045d) {
                pow2 = d7 / 12.92d;
            } else {
                pow2 = Math.pow((d7 + 0.055d) / 1.055d, 2.4d);
            }
            double d8 = i8 / 255.0d;
            if (d8 < 0.04045d) {
                pow3 = d8 / 12.92d;
            } else {
                pow3 = Math.pow((d8 + 0.055d) / 1.055d, 2.4d);
            }
            dArr[0] = ((0.4124d * pow) + (0.3576d * pow2) + (0.1805d * pow3)) * 100.0d;
            dArr[1] = ((0.2126d * pow) + (0.7152d * pow2) + (0.0722d * pow3)) * 100.0d;
            dArr[2] = ((pow * 0.0193d) + (pow2 * 0.1192d) + (pow3 * 0.9505d)) * 100.0d;
            return;
        }
        throw new IllegalArgumentException("outXyz must have a length of 3.");
    }

    public static int b(double d6, double d7, double d8) {
        double d9;
        double d10;
        double d11;
        double d12 = (((3.2406d * d6) + ((-1.5372d) * d7)) + ((-0.4986d) * d8)) / 100.0d;
        double d13 = ((((-0.9689d) * d6) + (1.8758d * d7)) + (0.0415d * d8)) / 100.0d;
        double d14 = (((0.0557d * d6) + ((-0.204d) * d7)) + (1.057d * d8)) / 100.0d;
        if (d12 > 0.0031308d) {
            d9 = (Math.pow(d12, 0.4166666666666667d) * 1.055d) - 0.055d;
        } else {
            d9 = d12 * 12.92d;
        }
        if (d13 > 0.0031308d) {
            d10 = (Math.pow(d13, 0.4166666666666667d) * 1.055d) - 0.055d;
        } else {
            d10 = d13 * 12.92d;
        }
        if (d14 > 0.0031308d) {
            d11 = (Math.pow(d14, 0.4166666666666667d) * 1.055d) - 0.055d;
        } else {
            d11 = d14 * 12.92d;
        }
        return Color.rgb(h((int) Math.round(d9 * 255.0d), 0, 255), h((int) Math.round(d10 * 255.0d), 0, 255), h((int) Math.round(d11 * 255.0d), 0, 255));
    }

    public static double c(int i6) {
        double[] i7 = i();
        d(i6, i7);
        return i7[1] / 100.0d;
    }

    public static void d(int i6, double[] dArr) {
        a(Color.red(i6), Color.green(i6), Color.blue(i6), dArr);
    }

    private static int e(int i6, int i7) {
        return 255 - (((255 - i7) * (255 - i6)) / 255);
    }

    public static int f(int i6, int i7) {
        int alpha = Color.alpha(i7);
        int alpha2 = Color.alpha(i6);
        int e6 = e(alpha2, alpha);
        return Color.argb(e6, g(Color.red(i6), alpha2, Color.red(i7), alpha, e6), g(Color.green(i6), alpha2, Color.green(i7), alpha, e6), g(Color.blue(i6), alpha2, Color.blue(i7), alpha, e6));
    }

    private static int g(int i6, int i7, int i8, int i9, int i10) {
        if (i10 == 0) {
            return 0;
        }
        return (((i6 * 255) * i7) + ((i8 * i9) * (255 - i7))) / (i10 * 255);
    }

    private static int h(int i6, int i7, int i8) {
        if (i6 < i7) {
            return i7;
        }
        return Math.min(i6, i8);
    }

    private static double[] i() {
        ThreadLocal threadLocal = f2736a;
        double[] dArr = (double[]) threadLocal.get();
        if (dArr == null) {
            double[] dArr2 = new double[3];
            threadLocal.set(dArr2);
            return dArr2;
        }
        return dArr;
    }

    public static int j(int i6, int i7) {
        if (i7 >= 0 && i7 <= 255) {
            return (i6 & 16777215) | (i7 << 24);
        }
        throw new IllegalArgumentException("alpha must be between 0 and 255.");
    }
}
