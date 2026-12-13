package o5;

/* loaded from: classes.dex */
public final class r extends f {
    @Override // o5.f, java.lang.Comparable
    public final int compareTo(Object obj) {
        return ((s) obj) == this ? 0 : 1;
    }

    @Override // o5.f
    public final boolean equals(Object obj) {
        return obj == this;
    }

    @Override // o5.f, o5.s
    public final boolean h(c cVar) {
        return false;
    }

    @Override // o5.f
    /* renamed from: i */
    public final int compareTo(s sVar) {
        return sVar == this ? 0 : 1;
    }

    @Override // o5.f, o5.s
    public final boolean isEmpty() {
        return false;
    }

    @Override // o5.f, o5.s
    public final s r(c cVar) {
        return cVar.equals(c.f14662d) ? this : k.f14683e;
    }

    @Override // o5.f
    public final String toString() {
        return "<Max Node>";
    }

    @Override // o5.f, o5.s
    public final s g() {
        return this;
    }
}
