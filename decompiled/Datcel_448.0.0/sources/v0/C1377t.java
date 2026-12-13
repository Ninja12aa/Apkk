package v0;

import y0.AbstractC1527v;

/* renamed from: v0.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1377t {

    /* renamed from: a, reason: collision with root package name */
    public final long f16997a;

    /* renamed from: b, reason: collision with root package name */
    public final long f16998b;

    /* renamed from: c, reason: collision with root package name */
    public final long f16999c;

    /* renamed from: d, reason: collision with root package name */
    public final float f17000d;

    /* renamed from: e, reason: collision with root package name */
    public final float f17001e;

    static {
        new G0.t().a();
        AbstractC1527v.F(0);
        AbstractC1527v.F(1);
        AbstractC1527v.F(2);
        AbstractC1527v.F(3);
        AbstractC1527v.F(4);
    }

    public C1377t(G0.t tVar) {
        long j9 = tVar.f2372a;
        long j10 = tVar.f2373b;
        long j11 = tVar.f2374c;
        float f9 = tVar.f2375d;
        float f10 = tVar.f2376e;
        this.f16997a = j9;
        this.f16998b = j10;
        this.f16999c = j11;
        this.f17000d = f9;
        this.f17001e = f10;
    }

    public final G0.t a() {
        G0.t tVar = new G0.t();
        tVar.f2372a = this.f16997a;
        tVar.f2373b = this.f16998b;
        tVar.f2374c = this.f16999c;
        tVar.f2375d = this.f17000d;
        tVar.f2376e = this.f17001e;
        return tVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1377t)) {
            return false;
        }
        C1377t c1377t = (C1377t) obj;
        return this.f16997a == c1377t.f16997a && this.f16998b == c1377t.f16998b && this.f16999c == c1377t.f16999c && this.f17000d == c1377t.f17000d && this.f17001e == c1377t.f17001e;
    }

    public final int hashCode() {
        long j9 = this.f16997a;
        long j10 = this.f16998b;
        int i9 = ((((int) (j9 ^ (j9 >>> 32))) * 31) + ((int) (j10 ^ (j10 >>> 32)))) * 31;
        long j11 = this.f16999c;
        int i10 = (i9 + ((int) ((j11 >>> 32) ^ j11))) * 31;
        float f9 = this.f17000d;
        int floatToIntBits = (i10 + (f9 != 0.0f ? Float.floatToIntBits(f9) : 0)) * 31;
        float f10 = this.f17001e;
        return floatToIntBits + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0);
    }
}
