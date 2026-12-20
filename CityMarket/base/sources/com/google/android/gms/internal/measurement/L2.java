package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class L2 {
    public abstract void a(int i10, long j10, Object obj);

    public abstract void b(Object obj, int i10, int i11);

    public abstract void c(int i10, long j10, Object obj);

    public abstract void d(Object obj, int i10, AbstractC1754m1 abstractC1754m1);

    public abstract void e(int i10, Object obj, Object obj2);

    public abstract M2 f();

    public abstract M2 g(Object obj);

    public final boolean h(int i10, C1822q1 c1822q1, Object obj) throws C1603d2 {
        int i11 = c1822q1.f18264b;
        int i12 = i11 >>> 3;
        int i13 = i11 & 7;
        AbstractC1805p1 abstractC1805p1 = c1822q1.f18263a;
        if (i13 == 0) {
            c1822q1.q(0);
            a(i12, abstractC1805p1.q(), obj);
            return true;
        }
        if (i13 == 1) {
            c1822q1.q(1);
            c(i12, abstractC1805p1.s(), obj);
            return true;
        }
        if (i13 == 2) {
            d(obj, i12, c1822q1.z());
            return true;
        }
        if (i13 != 3) {
            if (i13 == 4) {
                if (i10 != 0) {
                    return false;
                }
                throw new C1603d2("Protocol message end-group tag did not match expected tag.");
            }
            if (i13 != 5) {
                throw new C1586c2("Protocol message tag had invalid wire type.");
            }
            c1822q1.q(5);
            b(obj, i12, abstractC1805p1.t());
            return true;
        }
        M2 m2F = f();
        int i14 = i12 << 3;
        int i15 = i10 + 1;
        if (i15 >= 100) {
            throw new C1603d2("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (c1822q1.y() != Integer.MAX_VALUE && h(i15, c1822q1, m2F)) {
        }
        if ((i14 | 4) != c1822q1.f18264b) {
            throw new C1603d2("Protocol message end-group tag did not match expected tag.");
        }
        e(i12, obj, g(m2F));
        return true;
    }
}
