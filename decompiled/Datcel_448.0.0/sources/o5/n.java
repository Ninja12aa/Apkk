package o5;

import j5.AbstractC0876n;

/* loaded from: classes.dex */
public final class n extends l {

    /* renamed from: a, reason: collision with root package name */
    public static final n f14688a = new n();

    @Override // o5.l
    public final String a() {
        return ".key";
    }

    @Override // o5.l
    public final boolean b(s sVar) {
        return true;
    }

    @Override // o5.l
    public final q c(c cVar, s sVar) {
        AbstractC0876n.c(sVar instanceof w);
        return new q(c.b((String) sVar.getValue()), k.f14683e);
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return ((q) obj).f14694a.compareTo(((q) obj2).f14694a);
    }

    @Override // o5.l
    public final q d() {
        return q.f14693d;
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        return obj instanceof n;
    }

    public final int hashCode() {
        return 37;
    }

    public final String toString() {
        return "KeyIndex";
    }
}
