package v0;

import y0.AbstractC1527v;

/* renamed from: v0.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1366i {

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f16892c = 0;

    /* renamed from: a, reason: collision with root package name */
    public final int f16893a;

    /* renamed from: b, reason: collision with root package name */
    public final int f16894b;

    static {
        new C1366i(new X());
        AbstractC1527v.F(0);
        AbstractC1527v.F(1);
        AbstractC1527v.F(2);
        AbstractC1527v.F(3);
    }

    public C1366i(X x8) {
        x8.getClass();
        this.f16893a = 0;
        this.f16894b = 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1366i)) {
            return false;
        }
        C1366i c1366i = (C1366i) obj;
        c1366i.getClass();
        return this.f16893a == c1366i.f16893a && this.f16894b == c1366i.f16894b;
    }

    public final int hashCode() {
        return (((16337 + this.f16893a) * 31) + this.f16894b) * 31;
    }
}
