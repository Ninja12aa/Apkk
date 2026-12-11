package com.google.android.gms.internal.measurement;

import B.AbstractC0020i;
import n3.C1647D;

/* loaded from: classes.dex */
public final class O5 {

    /* renamed from: b, reason: collision with root package name */
    public static final O5 f7058b;

    /* renamed from: a, reason: collision with root package name */
    public final C1647D f7059a;

    static {
        int i5 = n3.p.f11370X;
        f7058b = new O5(C1647D.f11340Z);
    }

    public O5(C1647D c1647d) {
        this.f7059a = c1647d;
    }

    public static O5 a(X x6) {
        long j;
        String str;
        N5 n5;
        int H5 = x6.H();
        if (H5 < 0) {
            throw new C0974v0("Negative number of flags");
        }
        int i5 = n3.p.f11370X;
        n3.n nVar = new n3.n(n3.u.f11379S);
        long j6 = 0;
        for (int i6 = 0; i6 < H5; i6++) {
            long I5 = x6.I();
            int i7 = (int) I5;
            long j7 = I5 >>> 3;
            if (j7 == 0) {
                j = 0;
                str = x6.x();
            } else {
                long j8 = j7 + j6;
                if (j8 > 2305843009213693951L) {
                    throw new C0974v0("Flag name larger than max size");
                }
                j = j8;
                str = null;
            }
            int i8 = i7 & 7;
            if (i8 == 0 || i8 == 1) {
                n5 = new N5(j, str, i8, 0L, null);
            } else if (i8 == 2) {
                n5 = new N5(j, str, i8, x6.I(), null);
            } else if (i8 == 3) {
                n5 = new N5(j, str, i8, Double.doubleToRawLongBits(x6.p()), null);
            } else if (i8 == 4) {
                n5 = new N5(j, str, i8, 0L, x6.x());
            } else {
                if (i8 != 5) {
                    throw new C0974v0(AbstractC0020i.l(new StringBuilder(String.valueOf(i8).length() + 23), "Unrecognized flag type ", i8));
                }
                n5 = new N5(j, str, i8, 0L, x6.A());
            }
            long j9 = n5.f7046S;
            if (j9 != 0) {
                j6 = j9;
            }
            nVar.a(n5);
        }
        return new O5(nVar.e());
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof O5)) {
            return false;
        }
        return this.f7059a.equals(((O5) obj).f7059a);
    }

    public final int hashCode() {
        C1647D c1647d = this.f7059a;
        c1647d.getClass();
        return Y2.X.a(c1647d);
    }
}
