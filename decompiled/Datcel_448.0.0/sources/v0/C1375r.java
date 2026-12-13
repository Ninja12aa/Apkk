package v0;

import y0.AbstractC1527v;

/* renamed from: v0.r, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1375r {

    /* renamed from: a, reason: collision with root package name */
    public final long f16996a;

    static {
        new C1375r(new a1.u());
        AbstractC1527v.F(0);
        AbstractC1527v.F(1);
        AbstractC1527v.F(2);
        AbstractC1527v.F(3);
        AbstractC1527v.F(4);
        AbstractC1527v.F(5);
        AbstractC1527v.F(6);
        AbstractC1527v.F(7);
    }

    public C1375r(a1.u uVar) {
        uVar.getClass();
        String str = AbstractC1527v.f17731a;
        this.f16996a = uVar.f8384a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1375r)) {
            return false;
        }
        C1375r c1375r = (C1375r) obj;
        c1375r.getClass();
        return this.f16996a == c1375r.f16996a;
    }

    public final int hashCode() {
        long j9 = this.f16996a;
        return ((((int) 0) * 31) + ((int) (j9 ^ (j9 >>> 32)))) * 923521;
    }
}
