package o5;

import j5.AbstractC0876n;
import r2.AbstractC1198l;
import u7.AbstractC1330t;

/* loaded from: classes.dex */
public final class j extends o {

    /* renamed from: c, reason: collision with root package name */
    public final Double f14682c;

    public j(Double d4, s sVar) {
        super(sVar);
        this.f14682c = d4;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f14682c.equals(jVar.f14682c) && this.f14689a.equals(jVar.f14689a);
    }

    @Override // o5.s
    public final Object getValue() {
        return this.f14682c;
    }

    public final int hashCode() {
        return this.f14689a.hashCode() + this.f14682c.hashCode();
    }

    @Override // o5.o
    public final int i(o oVar) {
        return this.f14682c.compareTo(((j) oVar).f14682c);
    }

    @Override // o5.s
    public final s j(s sVar) {
        AbstractC0876n.c(AbstractC1198l.l(sVar));
        return new j(this.f14682c, sVar);
    }

    @Override // o5.o
    public final int k() {
        return 3;
    }

    @Override // o5.s
    public final String n(int i9) {
        StringBuilder b9 = B.j.b(AbstractC1330t.c(v(i9), "number:"));
        b9.append(AbstractC0876n.a(this.f14682c.doubleValue()));
        return b9.toString();
    }
}
