package x4;

/* loaded from: classes.dex */
public final class v0 extends AbstractC1461W {

    /* renamed from: d, reason: collision with root package name */
    public final transient Object f17608d;

    public v0(Object obj) {
        obj.getClass();
        this.f17608d = obj;
    }

    @Override // x4.AbstractC1445F
    /* renamed from: A */
    public final x0 iterator() {
        return new C1464Z(this.f17608d);
    }

    @Override // x4.AbstractC1445F, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f17608d.equals(obj);
    }

    @Override // x4.AbstractC1461W, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f17608d.hashCode();
    }

    @Override // x4.AbstractC1461W, x4.AbstractC1445F
    public final AbstractC1451L i() {
        return AbstractC1451L.H(this.f17608d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return "[" + this.f17608d.toString() + ']';
    }

    @Override // x4.AbstractC1445F
    public final int v(int i9, Object[] objArr) {
        objArr[i9] = this.f17608d;
        return i9 + 1;
    }

    @Override // x4.AbstractC1461W, x4.AbstractC1445F
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // x4.AbstractC1445F
    public final boolean z() {
        return false;
    }
}
