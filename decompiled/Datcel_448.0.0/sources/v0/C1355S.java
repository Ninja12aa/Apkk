package v0;

import y0.AbstractC1527v;

/* renamed from: v0.S, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1355S {

    /* renamed from: d, reason: collision with root package name */
    public static final C1355S f16811d = new C1355S(new Y6.m());

    /* renamed from: a, reason: collision with root package name */
    public final int f16812a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f16813b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f16814c;

    static {
        AbstractC1527v.F(1);
        AbstractC1527v.F(2);
        AbstractC1527v.F(3);
    }

    public C1355S(Y6.m mVar) {
        this.f16812a = mVar.f8088a;
        this.f16813b = mVar.f8089b;
        this.f16814c = mVar.f8090c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1355S.class == obj.getClass()) {
            C1355S c1355s = (C1355S) obj;
            if (this.f16812a == c1355s.f16812a && this.f16813b == c1355s.f16813b && this.f16814c == c1355s.f16814c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f16812a + 31) * 31) + (this.f16813b ? 1 : 0)) * 31) + (this.f16814c ? 1 : 0);
    }
}
