package e3;

import java.util.List;

/* loaded from: classes.dex */
public abstract class q extends r3.k implements g0 {

    /* renamed from: g, reason: collision with root package name */
    private g0 f27183g = null;

    public q(t3.b bVar) {
        super.g0(bVar);
    }

    @Override // e3.g0
    public boolean W() {
        return super.R("IsEnumeration");
    }

    @Override // r3.k, b2.h
    public Object a(String str) {
        Object a10 = super.a(str);
        return (a10 != null || e() == null) ? a10 : e().a(str);
    }

    @Override // e3.g0
    public g0 e() {
        if (this.f27183g == null) {
            this.f27183g = f3.c.a(z0());
        }
        return this.f27183g;
    }

    @Override // e3.g0
    public int getLength() {
        return super.y("Length");
    }

    @Override // e3.g0
    public String getName() {
        return super.k("Name");
    }

    @Override // e3.g0
    public String getType() {
        return e().getType();
    }

    @Override // e3.g0
    public int l() {
        return super.y("Decimals");
    }

    public List m0() {
        return null;
    }

    @Override // e3.g0
    public boolean n(Object obj) {
        return e() != null ? e().n(obj) : obj == null;
    }

    @Override // e3.g0
    public Object v0(boolean z10) {
        if (e() != null) {
            return e().v0(z10);
        }
        return null;
    }
}
