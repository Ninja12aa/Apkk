package v0;

import android.util.Pair;
import y0.AbstractC1506a;
import y0.AbstractC1527v;

/* renamed from: v0.O, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1352O {

    /* renamed from: a, reason: collision with root package name */
    public static final C1349L f16803a = new C1349L();

    static {
        AbstractC1527v.F(0);
        AbstractC1527v.F(1);
        AbstractC1527v.F(2);
    }

    public int a(boolean z8) {
        return p() ? -1 : 0;
    }

    public abstract int b(Object obj);

    public int c(boolean z8) {
        if (p()) {
            return -1;
        }
        return o() - 1;
    }

    public final int d(int i9, C1350M c1350m, C1351N c1351n, int i10, boolean z8) {
        int i11 = f(i9, c1350m, false).f16782c;
        if (m(i11, c1351n, 0L).f16801o != i9) {
            return i9 + 1;
        }
        int e9 = e(i11, i10, z8);
        if (e9 == -1) {
            return -1;
        }
        return m(e9, c1351n, 0L).f16800n;
    }

    public int e(int i9, int i10, boolean z8) {
        if (i10 == 0) {
            if (i9 == c(z8)) {
                return -1;
            }
            return i9 + 1;
        }
        if (i10 == 1) {
            return i9;
        }
        if (i10 == 2) {
            return i9 == c(z8) ? a(z8) : i9 + 1;
        }
        throw new IllegalStateException();
    }

    public boolean equals(Object obj) {
        int c3;
        if (this != obj) {
            if (obj instanceof AbstractC1352O) {
                AbstractC1352O abstractC1352O = (AbstractC1352O) obj;
                if (abstractC1352O.o() == o() && abstractC1352O.h() == h()) {
                    C1351N c1351n = new C1351N();
                    C1350M c1350m = new C1350M();
                    C1351N c1351n2 = new C1351N();
                    C1350M c1350m2 = new C1350M();
                    int i9 = 0;
                    while (true) {
                        if (i9 >= o()) {
                            int i10 = 0;
                            while (true) {
                                if (i10 >= h()) {
                                    int a2 = a(true);
                                    if (a2 == abstractC1352O.a(true) && (c3 = c(true)) == abstractC1352O.c(true)) {
                                        while (a2 != c3) {
                                            int e9 = e(a2, 0, true);
                                            if (e9 == abstractC1352O.e(a2, 0, true)) {
                                                a2 = e9;
                                            }
                                        }
                                    }
                                } else {
                                    if (!f(i10, c1350m, true).equals(abstractC1352O.f(i10, c1350m2, true))) {
                                        break;
                                    }
                                    i10++;
                                }
                            }
                        } else {
                            if (!m(i9, c1351n, 0L).equals(abstractC1352O.m(i9, c1351n2, 0L))) {
                                break;
                            }
                            i9++;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public abstract C1350M f(int i9, C1350M c1350m, boolean z8);

    public C1350M g(Object obj, C1350M c1350m) {
        return f(b(obj), c1350m, true);
    }

    public abstract int h();

    public int hashCode() {
        C1351N c1351n = new C1351N();
        C1350M c1350m = new C1350M();
        int o8 = o() + 217;
        for (int i9 = 0; i9 < o(); i9++) {
            o8 = (o8 * 31) + m(i9, c1351n, 0L).hashCode();
        }
        int h9 = h() + (o8 * 31);
        for (int i10 = 0; i10 < h(); i10++) {
            h9 = (h9 * 31) + f(i10, c1350m, true).hashCode();
        }
        int a2 = a(true);
        while (a2 != -1) {
            h9 = (h9 * 31) + a2;
            a2 = e(a2, 0, true);
        }
        return h9;
    }

    public final Pair i(C1351N c1351n, C1350M c1350m, int i9, long j9) {
        Pair j10 = j(c1351n, c1350m, i9, j9, 0L);
        j10.getClass();
        return j10;
    }

    public final Pair j(C1351N c1351n, C1350M c1350m, int i9, long j9, long j10) {
        AbstractC1506a.f(i9, o());
        m(i9, c1351n, j10);
        if (j9 == -9223372036854775807L) {
            j9 = c1351n.l;
            if (j9 == -9223372036854775807L) {
                return null;
            }
        }
        int i10 = c1351n.f16800n;
        f(i10, c1350m, false);
        while (i10 < c1351n.f16801o && c1350m.f16784e != j9) {
            int i11 = i10 + 1;
            if (f(i11, c1350m, false).f16784e > j9) {
                break;
            }
            i10 = i11;
        }
        f(i10, c1350m, true);
        long j11 = j9 - c1350m.f16784e;
        long j12 = c1350m.f16783d;
        if (j12 != -9223372036854775807L) {
            j11 = Math.min(j11, j12 - 1);
        }
        long max = Math.max(0L, j11);
        Object obj = c1350m.f16781b;
        obj.getClass();
        return Pair.create(obj, Long.valueOf(max));
    }

    public int k(int i9, int i10, boolean z8) {
        if (i10 == 0) {
            if (i9 == a(z8)) {
                return -1;
            }
            return i9 - 1;
        }
        if (i10 == 1) {
            return i9;
        }
        if (i10 == 2) {
            return i9 == a(z8) ? c(z8) : i9 - 1;
        }
        throw new IllegalStateException();
    }

    public abstract Object l(int i9);

    public abstract C1351N m(int i9, C1351N c1351n, long j9);

    public final void n(int i9, C1351N c1351n) {
        m(i9, c1351n, 0L);
    }

    public abstract int o();

    public final boolean p() {
        return o() == 0;
    }
}
