package x4;

/* loaded from: classes.dex */
public final class l0 extends AbstractC1461W {

    /* renamed from: d, reason: collision with root package name */
    public final transient AbstractC1456Q f17563d;

    /* renamed from: e, reason: collision with root package name */
    public final transient m0 f17564e;

    public l0(AbstractC1456Q abstractC1456Q, m0 m0Var) {
        this.f17563d = abstractC1456Q;
        this.f17564e = m0Var;
    }

    @Override // x4.AbstractC1445F
    /* renamed from: A */
    public final x0 iterator() {
        return this.f17564e.listIterator(0);
    }

    @Override // x4.AbstractC1445F, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f17563d.get(obj) != null;
    }

    @Override // x4.AbstractC1461W, x4.AbstractC1445F
    public final AbstractC1451L i() {
        return this.f17564e;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return ((n0) this.f17563d).f17579f;
    }

    @Override // x4.AbstractC1445F
    public final int v(int i9, Object[] objArr) {
        return this.f17564e.v(i9, objArr);
    }

    @Override // x4.AbstractC1461W, x4.AbstractC1445F
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // x4.AbstractC1445F
    public final boolean z() {
        return true;
    }
}
