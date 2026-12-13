package o5;

import j5.AbstractC0876n;
import u7.AbstractC1330t;

/* loaded from: classes.dex */
public final class p extends o {

    /* renamed from: c, reason: collision with root package name */
    public final long f14691c;

    public p(Long l, s sVar) {
        super(sVar);
        this.f14691c = l.longValue();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.f14691c == pVar.f14691c && this.f14689a.equals(pVar.f14689a);
    }

    @Override // o5.s
    public final Object getValue() {
        return Long.valueOf(this.f14691c);
    }

    public final int hashCode() {
        long j9 = this.f14691c;
        return this.f14689a.hashCode() + ((int) (j9 ^ (j9 >>> 32)));
    }

    @Override // o5.o
    public final int i(o oVar) {
        long j9 = ((p) oVar).f14691c;
        char[] cArr = AbstractC0876n.f13403a;
        long j10 = this.f14691c;
        if (j10 < j9) {
            return -1;
        }
        return j10 == j9 ? 0 : 1;
    }

    @Override // o5.s
    public final s j(s sVar) {
        return new p(Long.valueOf(this.f14691c), sVar);
    }

    @Override // o5.o
    public final int k() {
        return 3;
    }

    @Override // o5.s
    public final String n(int i9) {
        StringBuilder b9 = B.j.b(AbstractC1330t.c(v(i9), "number:"));
        b9.append(AbstractC0876n.a(this.f14691c));
        return b9.toString();
    }
}
