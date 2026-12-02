package I;

import android.util.Rational;
import android.util.Size;
import m0.AbstractC1394c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final Rational f1435a = new Rational(4, 3);

    /* renamed from: b, reason: collision with root package name */
    public static final Rational f1436b = new Rational(3, 4);

    /* renamed from: c, reason: collision with root package name */
    public static final Rational f1437c = new Rational(16, 9);

    /* renamed from: d, reason: collision with root package name */
    public static final Rational f1438d = new Rational(9, 16);

    public static boolean a(Rational rational, Size size) {
        Size size2 = O.a.f2274b;
        if (rational != null) {
            if (!rational.equals(new Rational(size.getWidth(), size.getHeight()))) {
                if (size.getHeight() * size.getWidth() >= O.a.a(size2)) {
                    int width = size.getWidth();
                    int height = size.getHeight();
                    Rational rational2 = new Rational(rational.getDenominator(), rational.getNumerator());
                    int i6 = width % 16;
                    if (i6 == 0 && height % 16 == 0) {
                        if (b(Math.max(0, height - 16), width, rational) || b(Math.max(0, width - 16), height, rational2)) {
                            return true;
                        }
                    } else {
                        if (i6 == 0) {
                            return b(height, width, rational);
                        }
                        if (height % 16 == 0) {
                            return b(width, height, rational2);
                        }
                    }
                }
            } else {
                return true;
            }
        }
        return false;
    }

    public static boolean b(int i6, int i7, Rational rational) {
        boolean z3;
        if (i7 % 16 == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC1394c.b(z3);
        double numerator = (rational.getNumerator() * i6) / rational.getDenominator();
        if (numerator > Math.max(0, i7 - 16) && numerator < i7 + 16) {
            return true;
        }
        return false;
    }
}
