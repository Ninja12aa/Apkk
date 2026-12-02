package O2;

import B.AbstractC0025m0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.i1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0236i1 {
    public static void a(int i6, int i7) {
        String a6;
        if (i6 >= 0 && i6 < i7) {
            return;
        }
        if (i6 >= 0) {
            if (i7 < 0) {
                throw new IllegalArgumentException(AbstractC0025m0.i(i7, "negative size: "));
            }
            a6 = AbstractC0246j1.a("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i6), Integer.valueOf(i7));
        } else {
            a6 = AbstractC0246j1.a("%s (%s) must not be negative", "index", Integer.valueOf(i6));
        }
        throw new IndexOutOfBoundsException(a6);
    }

    public static void b(int i6, int i7, int i8) {
        String d6;
        if (i6 >= 0 && i7 >= i6 && i7 <= i8) {
            return;
        }
        if (i6 >= 0 && i6 <= i8) {
            if (i7 >= 0 && i7 <= i8) {
                d6 = AbstractC0246j1.a("end index (%s) must not be less than start index (%s)", Integer.valueOf(i7), Integer.valueOf(i6));
            } else {
                d6 = d("end index", i7, i8);
            }
        } else {
            d6 = d("start index", i6, i8);
        }
        throw new IndexOutOfBoundsException(d6);
    }

    public static void c(String str, boolean z3) {
        if (z3) {
        } else {
            throw new IllegalStateException(str);
        }
    }

    public static String d(String str, int i6, int i7) {
        if (i6 < 0) {
            return AbstractC0246j1.a("%s (%s) must not be negative", str, Integer.valueOf(i6));
        }
        if (i7 >= 0) {
            return AbstractC0246j1.a("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i6), Integer.valueOf(i7));
        }
        throw new IllegalArgumentException(AbstractC0025m0.i(i7, "negative size: "));
    }
}
