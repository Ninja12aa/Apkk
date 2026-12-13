package o5;

/* loaded from: classes.dex */
public final class u extends l {

    /* renamed from: a, reason: collision with root package name */
    public static final u f14698a = new u();

    @Override // o5.l
    public final String a() {
        throw new IllegalArgumentException("Can't get query definition on priority index!");
    }

    @Override // o5.l
    public final boolean b(s sVar) {
        return !sVar.g().isEmpty();
    }

    @Override // o5.l
    public final q c(c cVar, s sVar) {
        return new q(cVar, new w("[PRIORITY-POST]", sVar));
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        q qVar = (q) obj;
        q qVar2 = (q) obj2;
        int compareTo = qVar.f14695b.g().compareTo(qVar2.f14695b.g());
        return compareTo != 0 ? compareTo : qVar.f14694a.compareTo(qVar2.f14694a);
    }

    @Override // o5.l
    public final q d() {
        return c(c.f14661c, s.f14696p);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        return obj instanceof u;
    }

    public final int hashCode() {
        return 3155577;
    }

    public final String toString() {
        return "PriorityIndex";
    }
}
