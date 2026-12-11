package F;

import android.util.Rational;
import android.util.Size;

/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final Rational f1422a = new Rational(4, 3);

    /* renamed from: b, reason: collision with root package name */
    public static final Rational f1423b = new Rational(3, 4);

    /* renamed from: c, reason: collision with root package name */
    public static final Rational f1424c = new Rational(16, 9);

    /* renamed from: d, reason: collision with root package name */
    public static final Rational f1425d = new Rational(9, 16);

    public static boolean a(Size size, Rational rational, Size size2) {
        if (rational == null) {
            return false;
        }
        if (rational.equals(new Rational(size.getWidth(), size.getHeight()))) {
            return true;
        }
        Size size3 = L.b.f2322a;
        if (size.getHeight() * size.getWidth() >= L.b.a(size2)) {
            int width = size.getWidth();
            int height = size.getHeight();
            Rational rational2 = new Rational(rational.getDenominator(), rational.getNumerator());
            int i5 = width % 16;
            if (i5 == 0 && height % 16 == 0) {
                if (b(Math.max(0, height - 16), width, rational) || b(Math.max(0, width - 16), height, rational2)) {
                    return true;
                }
            } else {
                if (i5 == 0) {
                    return b(height, width, rational);
                }
                if (height % 16 == 0) {
                    return b(width, height, rational2);
                }
            }
        }
        return false;
    }

    public static boolean b(int i5, int i6, Rational rational) {
        v0.e.a(i6 % 16 == 0);
        double numerator = (rational.getNumerator() * i5) / rational.getDenominator();
        return numerator > ((double) Math.max(0, i6 + (-16))) && numerator < ((double) (i6 + 16));
    }
}
