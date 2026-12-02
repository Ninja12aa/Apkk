package v5;

import s5.h;
import v5.a;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class f extends e {
    public static int b(int i6, int i7) {
        if (i6 < i7) {
            return i7;
        }
        return i6;
    }

    public static int c(int i6, int i7) {
        if (i6 > i7) {
            return i7;
        }
        return i6;
    }

    public static long d(long j6, long j7) {
        if (j6 > j7) {
            return j7;
        }
        return j6;
    }

    public static int e(int i6, int i7, int i8) {
        if (i7 <= i8) {
            if (i6 < i7) {
                return i7;
            }
            if (i6 > i8) {
                return i8;
            }
            return i6;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i8 + " is less than minimum " + i7 + '.');
    }

    public static long f(long j6, long j7, long j8) {
        if (j7 <= j8) {
            if (j6 < j7) {
                return j7;
            }
            if (j6 > j8) {
                return j8;
            }
            return j6;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + j8 + " is less than minimum " + j7 + '.');
    }

    public static a g(int i6, int i7) {
        return a.f15342g.a(i6, i7, -1);
    }

    public static a h(a aVar, int i6) {
        boolean z6;
        h.f(aVar, "<this>");
        if (i6 > 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        e.a(z6, Integer.valueOf(i6));
        a.C0172a c0172a = a.f15342g;
        int a7 = aVar.a();
        int b7 = aVar.b();
        if (aVar.c() <= 0) {
            i6 = -i6;
        }
        return c0172a.a(a7, b7, i6);
    }

    public static c i(int i6, int i7) {
        if (i7 <= Integer.MIN_VALUE) {
            return c.f15350h.a();
        }
        return new c(i6, i7 - 1);
    }
}
