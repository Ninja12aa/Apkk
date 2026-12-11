package o0;

import android.graphics.Color;
import com.google.firebase.perf.util.Constants;

/* renamed from: o0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1659a {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f11394a = 0;

    static {
        new ThreadLocal();
    }

    public static int a(double d4, double d6, double d7) {
        double d8 = (((-0.4986d) * d7) + (((-1.5372d) * d6) + (3.2406d * d4))) / 100.0d;
        double d9 = ((0.0415d * d7) + ((1.8758d * d6) + ((-0.9689d) * d4))) / 100.0d;
        double d10 = ((1.057d * d7) + (((-0.204d) * d6) + (0.0557d * d4))) / 100.0d;
        double pow = d8 > 0.0031308d ? (Math.pow(d8, 0.4166666666666667d) * 1.055d) - 0.055d : d8 * 12.92d;
        double pow2 = d9 > 0.0031308d ? (Math.pow(d9, 0.4166666666666667d) * 1.055d) - 0.055d : d9 * 12.92d;
        double pow3 = d10 > 0.0031308d ? (Math.pow(d10, 0.4166666666666667d) * 1.055d) - 0.055d : d10 * 12.92d;
        int round = (int) Math.round(pow * 255.0d);
        int min = round < 0 ? 0 : Math.min(round, Constants.MAX_HOST_LENGTH);
        int round2 = (int) Math.round(pow2 * 255.0d);
        int min2 = round2 < 0 ? 0 : Math.min(round2, Constants.MAX_HOST_LENGTH);
        int round3 = (int) Math.round(pow3 * 255.0d);
        return Color.rgb(min, min2, round3 >= 0 ? Math.min(round3, Constants.MAX_HOST_LENGTH) : 0);
    }

    public static int b(int i5, int i6) {
        int alpha = Color.alpha(i6);
        int alpha2 = Color.alpha(i5);
        int i7 = 255 - (((255 - alpha2) * (255 - alpha)) / Constants.MAX_HOST_LENGTH);
        return Color.argb(i7, c(Color.red(i5), alpha2, Color.red(i6), alpha, i7), c(Color.green(i5), alpha2, Color.green(i6), alpha, i7), c(Color.blue(i5), alpha2, Color.blue(i6), alpha, i7));
    }

    public static int c(int i5, int i6, int i7, int i8, int i9) {
        if (i9 == 0) {
            return 0;
        }
        return (((255 - i6) * (i7 * i8)) + ((i5 * Constants.MAX_HOST_LENGTH) * i6)) / (i9 * Constants.MAX_HOST_LENGTH);
    }
}
