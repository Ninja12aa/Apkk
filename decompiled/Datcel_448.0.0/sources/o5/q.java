package o5;

/* loaded from: classes.dex */
public final class q {

    /* renamed from: c, reason: collision with root package name */
    public static final q f14692c = new q(c.f14660b, k.f14683e);

    /* renamed from: d, reason: collision with root package name */
    public static final q f14693d = new q(c.f14661c, s.f14696p);

    /* renamed from: a, reason: collision with root package name */
    public final c f14694a;

    /* renamed from: b, reason: collision with root package name */
    public final s f14695b;

    public q(c cVar, s sVar) {
        this.f14694a = cVar;
        this.f14695b = sVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || q.class != obj.getClass()) {
            return false;
        }
        q qVar = (q) obj;
        return this.f14694a.equals(qVar.f14694a) && this.f14695b.equals(qVar.f14695b);
    }

    public final int hashCode() {
        return this.f14695b.hashCode() + (this.f14694a.f14664a.hashCode() * 31);
    }

    public final String toString() {
        return "NamedNode{name=" + this.f14694a + ", node=" + this.f14695b + '}';
    }
}
