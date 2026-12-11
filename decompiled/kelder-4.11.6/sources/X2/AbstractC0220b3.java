package X2;

/* renamed from: X2.b3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0220b3 {
    public static int a(double d4) {
        if (Double.isNaN(d4)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        if (d4 > 2.147483647E9d) {
            return Integer.MAX_VALUE;
        }
        if (d4 < -2.147483648E9d) {
            return Integer.MIN_VALUE;
        }
        return (int) Math.round(d4);
    }
}
