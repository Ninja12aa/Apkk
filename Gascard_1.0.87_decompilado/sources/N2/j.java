package N2;

import java.util.Iterator;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class j extends f {

    /* renamed from: M, reason: collision with root package name */
    public final transient l f2224M;

    /* renamed from: Q, reason: collision with root package name */
    public final transient k f2225Q;

    public j(l lVar, k kVar) {
        this.f2224M = lVar;
        this.f2225Q = kVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (this.f2224M.get(obj) != null) {
            return true;
        }
        return false;
    }

    @Override // N2.a
    public final int d(Object[] objArr) {
        return this.f2225Q.d(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.f2225Q.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f2224M.f2235Y;
    }
}
