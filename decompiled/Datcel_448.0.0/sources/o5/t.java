package o5;

import g5.C0764g;

/* loaded from: classes.dex */
public final class t extends l {

    /* renamed from: a, reason: collision with root package name */
    public final C0764g f14697a;

    public t(C0764g c0764g) {
        if (c0764g.size() == 1 && c0764g.z().equals(c.f14662d)) {
            throw new IllegalArgumentException("Can't create PathIndex with '.priority' as key. Please use PriorityIndex instead!");
        }
        this.f14697a = c0764g;
    }

    @Override // o5.l
    public final String a() {
        return this.f14697a.D();
    }

    @Override // o5.l
    public final boolean b(s sVar) {
        return !sVar.m(this.f14697a).isEmpty();
    }

    @Override // o5.l
    public final q c(c cVar, s sVar) {
        return new q(cVar, k.f14683e.f(this.f14697a, sVar));
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        q qVar = (q) obj;
        q qVar2 = (q) obj2;
        s sVar = qVar.f14695b;
        C0764g c0764g = this.f14697a;
        int compareTo = sVar.m(c0764g).compareTo(qVar2.f14695b.m(c0764g));
        return compareTo == 0 ? qVar.f14694a.compareTo(qVar2.f14694a) : compareTo;
    }

    @Override // o5.l
    public final q d() {
        return new q(c.f14661c, k.f14683e.f(this.f14697a, s.f14696p));
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && t.class == obj.getClass() && this.f14697a.equals(((t) obj).f14697a);
    }

    public final int hashCode() {
        return this.f14697a.hashCode();
    }
}
