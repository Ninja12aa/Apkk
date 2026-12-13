package o5;

import j5.AbstractC0876n;

/* loaded from: classes.dex */
public final class w extends o {

    /* renamed from: c, reason: collision with root package name */
    public final String f14702c;

    public w(String str, s sVar) {
        super(sVar);
        this.f14702c = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return this.f14702c.equals(wVar.f14702c) && this.f14689a.equals(wVar.f14689a);
    }

    @Override // o5.s
    public final Object getValue() {
        return this.f14702c;
    }

    public final int hashCode() {
        return this.f14689a.hashCode() + this.f14702c.hashCode();
    }

    @Override // o5.o
    public final int i(o oVar) {
        return this.f14702c.compareTo(((w) oVar).f14702c);
    }

    @Override // o5.s
    public final s j(s sVar) {
        return new w(this.f14702c, sVar);
    }

    @Override // o5.o
    public final int k() {
        return 4;
    }

    @Override // o5.s
    public final String n(int i9) {
        int d4 = B.j.d(i9);
        String str = this.f14702c;
        if (d4 == 0) {
            return v(i9) + "string:" + str;
        }
        if (d4 != 1) {
            throw new IllegalArgumentException("Invalid hash version for string node: ".concat(h.e.s(i9)));
        }
        return v(i9) + "string:" + AbstractC0876n.f(str);
    }
}
