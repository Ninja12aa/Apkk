package com.google.android.gms.internal.measurement;

import com.google.common.collect.AbstractC2398w;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.fb, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1646fb {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C1646fb f18013b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC2398w f18014a;

    static {
        int i10 = AbstractC2398w.f20895f;
        f18013b = new C1646fb(com.google.common.collect.Y.f20827h);
    }

    public C1646fb(AbstractC2398w abstractC2398w) {
        this.f18014a = abstractC2398w;
    }

    public static C1646fb a(AbstractC1805p1 abstractC1805p1) throws C1603d2 {
        long j10;
        String strV;
        C1629eb c1629eb;
        int iF = abstractC1805p1.F();
        if (iF < 0) {
            throw new C1603d2("Negative number of flags");
        }
        int i10 = AbstractC2398w.f20895f;
        AbstractC2398w.a aVar = new AbstractC2398w.a(com.google.common.collect.Q.f20773a);
        long j11 = 0;
        for (int i11 = 0; i11 < iF; i11++) {
            long jG = abstractC1805p1.G();
            int i12 = (int) jG;
            long j12 = jG >>> 3;
            if (j12 == 0) {
                j10 = 0;
                strV = abstractC1805p1.v();
            } else {
                long j13 = j12 + j11;
                if (j13 > 2305843009213693951L) {
                    throw new C1603d2("Flag name larger than max size");
                }
                j10 = j13;
                strV = null;
            }
            int i13 = i12 & 7;
            if (i13 == 0 || i13 == 1) {
                c1629eb = new C1629eb(j10, strV, i13, 0L, null);
            } else if (i13 == 2) {
                c1629eb = new C1629eb(j10, strV, i13, abstractC1805p1.G(), null);
            } else if (i13 == 3) {
                c1629eb = new C1629eb(j10, strV, i13, Double.doubleToRawLongBits(abstractC1805p1.n()), null);
            } else if (i13 == 4) {
                c1629eb = new C1629eb(j10, strV, i13, 0L, abstractC1805p1.v());
            } else {
                if (i13 != 5) {
                    throw new C1603d2(p183l7.h.i(new StringBuilder(String.valueOf(i13).length() + 23), "Unrecognized flag type ", i13));
                }
                c1629eb = new C1629eb(j10, strV, i13, 0L, abstractC1805p1.y());
            }
            long j14 = c1629eb.f17986a;
            if (j14 != 0) {
                j11 = j14;
            }
            aVar.f(c1629eb);
        }
        return new C1646fb(aVar.g());
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1646fb)) {
            return false;
        }
        return this.f18014a.equals(((C1646fb) obj).f18014a);
    }

    public final int hashCode() {
        return this.f18014a.hashCode();
    }
}
