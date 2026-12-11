package W2;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class j extends f {

    /* renamed from: U, reason: collision with root package name */
    public final transient l f3589U;

    /* renamed from: V, reason: collision with root package name */
    public final transient k f3590V;

    public j(l lVar, k kVar) {
        this.f3589U = lVar;
        this.f3590V = kVar;
    }

    @Override // W2.a
    public final int a(Object[] objArr) {
        return this.f3590V.a(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f3589U.get(obj) != null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.f3590V.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f3589U.f3600X;
    }
}
