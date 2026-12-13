package o5;

/* loaded from: classes.dex */
public final class x extends l {

    /* renamed from: a, reason: collision with root package name */
    public static final x f14703a = new x();

    @Override // o5.l
    public final String a() {
        return ".value";
    }

    @Override // o5.l
    public final boolean b(s sVar) {
        return true;
    }

    @Override // o5.l
    public final q c(c cVar, s sVar) {
        return new q(cVar, sVar);
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        q qVar = (q) obj;
        q qVar2 = (q) obj2;
        int compareTo = qVar.f14695b.compareTo(qVar2.f14695b);
        return compareTo == 0 ? qVar.f14694a.compareTo(qVar2.f14694a) : compareTo;
    }

    @Override // o5.l
    public final q d() {
        return new q(c.f14661c, s.f14696p);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        return obj instanceof x;
    }

    public final int hashCode() {
        return 4;
    }

    public final String toString() {
        return "ValueIndex";
    }
}
