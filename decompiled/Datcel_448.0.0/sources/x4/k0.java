package x4;

import java.util.Map;

/* loaded from: classes.dex */
public final class k0 extends AbstractC1461W {

    /* renamed from: d, reason: collision with root package name */
    public final transient AbstractC1456Q f17559d;

    /* renamed from: e, reason: collision with root package name */
    public final transient Object[] f17560e;

    /* renamed from: f, reason: collision with root package name */
    public final transient int f17561f;

    public k0(AbstractC1456Q abstractC1456Q, Object[] objArr, int i9) {
        this.f17559d = abstractC1456Q;
        this.f17560e = objArr;
        this.f17561f = i9;
    }

    @Override // x4.AbstractC1445F
    /* renamed from: A */
    public final x0 iterator() {
        return i().listIterator(0);
    }

    @Override // x4.AbstractC1461W
    public final AbstractC1451L E() {
        return new j0(this);
    }

    @Override // x4.AbstractC1445F, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f17559d.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f17561f;
    }

    @Override // x4.AbstractC1445F
    public final int v(int i9, Object[] objArr) {
        return i().v(i9, objArr);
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
