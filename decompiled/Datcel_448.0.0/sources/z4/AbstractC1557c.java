package z4;

import java.math.RoundingMode;
import w0.AbstractC1404c;

/* renamed from: z4.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1557c {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f18047a = 0;

    static {
        Math.log(2.0d);
    }

    public static boolean a(double d4) {
        if (AbstractC1404c.q(d4)) {
            return d4 == 0.0d || 52 - Long.numberOfTrailingZeros(AbstractC1404c.n(d4)) <= Math.getExponent(d4);
        }
        return false;
    }

    public static boolean b(double d4) {
        if (d4 > 0.0d && AbstractC1404c.q(d4)) {
            long n2 = AbstractC1404c.n(d4);
            if ((n2 & (n2 - 1)) == 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int c(double d4) {
        boolean b9;
        RoundingMode roundingMode = RoundingMode.CEILING;
        if (!(d4 > 0.0d && AbstractC1404c.q(d4))) {
            throw new IllegalArgumentException("x must be positive and finite");
        }
        int exponent = Math.getExponent(d4);
        if (Math.getExponent(d4) < -1022) {
            return c(d4 * 4.503599627370496E15d) - 52;
        }
        switch (AbstractC1556b.f18046a[roundingMode.ordinal()]) {
            case 1:
                if (!b(d4)) {
                    throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
                }
                return !r2 ? exponent + 1 : exponent;
            case 2:
                if (!r2) {
                }
                break;
            case 3:
                r2 = !b(d4);
                if (!r2) {
                }
                break;
            case 4:
                r2 = exponent < 0;
                b9 = b(d4);
                r2 &= !b9;
                if (!r2) {
                }
                break;
            case 5:
                r2 = exponent >= 0;
                b9 = b(d4);
                r2 &= !b9;
                if (!r2) {
                }
                break;
            case 6:
            case 7:
            case 8:
                double longBitsToDouble = Double.longBitsToDouble((Double.doubleToRawLongBits(d4) & 4503599627370495L) | 4607182418800017408L);
                if (longBitsToDouble * longBitsToDouble > 2.0d) {
                    r2 = true;
                }
                if (!r2) {
                }
                break;
            default:
                throw new AssertionError();
        }
    }
}
