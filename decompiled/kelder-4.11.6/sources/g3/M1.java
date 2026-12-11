package g3;

/* loaded from: classes.dex */
public final class M1 {

    /* renamed from: a, reason: collision with root package name */
    public final N1 f9210a;

    /* renamed from: b, reason: collision with root package name */
    public int f9211b = 1;

    /* renamed from: c, reason: collision with root package name */
    public long f9212c = a();

    public M1(N1 n12) {
        this.f9210a = n12;
    }

    public final long a() {
        N1 n12 = this.f9210a;
        F2.C.h(n12);
        long longValue = ((Long) G.f9158v.a(null)).longValue();
        long longValue2 = ((Long) G.f9160w.a(null)).longValue();
        for (int i5 = 1; i5 < this.f9211b; i5++) {
            longValue += longValue;
            if (longValue >= longValue2) {
                break;
            }
        }
        ((L2.c) n12.o()).getClass();
        return Math.min(longValue, longValue2) + System.currentTimeMillis();
    }
}
