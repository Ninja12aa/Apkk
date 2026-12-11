package n3;

/* loaded from: classes.dex */
public final class z extends m {

    /* renamed from: V, reason: collision with root package name */
    public final transient k f11387V;

    /* renamed from: W, reason: collision with root package name */
    public final transient C1644A f11388W;

    public z(k kVar, C1644A c1644a) {
        this.f11387V = kVar;
        this.f11388W = c1644a;
    }

    @Override // n3.m, n3.AbstractC1651b
    public final h a() {
        return this.f11388W;
    }

    @Override // n3.AbstractC1651b
    public final int b(Object[] objArr) {
        return this.f11388W.b(objArr);
    }

    @Override // n3.AbstractC1651b, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f11387V.get(obj) != null;
    }

    @Override // n3.AbstractC1651b
    public final boolean j() {
        return true;
    }

    @Override // n3.AbstractC1651b
    /* renamed from: l */
    public final T2.g iterator() {
        return this.f11388W.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return ((C1645B) this.f11387V).f11332X;
    }

    @Override // n3.m, n3.AbstractC1651b
    public Object writeReplace() {
        return super.writeReplace();
    }
}
