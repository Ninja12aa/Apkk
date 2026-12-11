package Y2;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class D extends AbstractC0544u {

    /* renamed from: U, reason: collision with root package name */
    public final transient X2.Z4 f4460U;

    /* renamed from: V, reason: collision with root package name */
    public final transient E f4461V;

    public D(X2.Z4 z42, E e6) {
        this.f4460U = z42;
        this.f4461V = e6;
    }

    @Override // Y2.AbstractC0500p
    public final int a(Object[] objArr) {
        return this.f4461V.a(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f4460U.get(obj) != null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.f4461V.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }
}
