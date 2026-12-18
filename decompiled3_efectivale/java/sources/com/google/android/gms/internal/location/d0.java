package com.google.android.gms.internal.location;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class d0 {
    public static int a(int i6, int i7, String str) {
        String a7;
        if (i6 >= 0 && i6 < i7) {
            return i6;
        }
        if (i6 >= 0) {
            if (i7 < 0) {
                throw new IllegalArgumentException("negative size: " + i7);
            }
            a7 = e0.a("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i6), Integer.valueOf(i7));
        } else {
            a7 = e0.a("%s (%s) must not be negative", "index", Integer.valueOf(i6));
        }
        throw new IndexOutOfBoundsException(a7);
    }

    public static int b(int i6, int i7, String str) {
        if (i6 >= 0 && i6 <= i7) {
            return i6;
        }
        throw new IndexOutOfBoundsException(d(i6, i7, "index"));
    }

    public static void c(int i6, int i7, int i8) {
        String d6;
        if (i6 >= 0 && i7 >= i6 && i7 <= i8) {
            return;
        }
        if (i6 >= 0 && i6 <= i8) {
            if (i7 >= 0 && i7 <= i8) {
                d6 = e0.a("end index (%s) must not be less than start index (%s)", Integer.valueOf(i7), Integer.valueOf(i6));
            } else {
                d6 = d(i7, i8, "end index");
            }
        } else {
            d6 = d(i6, i8, "start index");
        }
        throw new IndexOutOfBoundsException(d6);
    }

    private static String d(int i6, int i7, String str) {
        if (i6 < 0) {
            return e0.a("%s (%s) must not be negative", str, Integer.valueOf(i6));
        }
        if (i7 >= 0) {
            return e0.a("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i6), Integer.valueOf(i7));
        }
        throw new IllegalArgumentException("negative size: " + i7);
    }
}
