package O2;

import java.util.Iterator;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class N extends H {

    /* renamed from: M, reason: collision with root package name */
    public final transient P f2517M;

    /* renamed from: Q, reason: collision with root package name */
    public final transient O f2518Q;

    public N(P p6, O o6) {
        this.f2517M = p6;
        this.f2518Q = o6;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (this.f2517M.get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override // O2.B
    public final int d(int i6, Object[] objArr) {
        return this.f2518Q.d(i6, objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.f2518Q.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }
}
