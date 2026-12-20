package com.google.common.collect;

/* JADX INFO: compiled from: Multisets.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class N<E> extends b0.a<J.a<E>> {
    public abstract J<E> b();

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        b().clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (!(obj instanceof J.a)) {
            return false;
        }
        J.a aVar = (J.a) obj;
        return aVar.getCount() > 0 && b().f0(aVar.a()) == aVar.getCount();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (!(obj instanceof J.a)) {
            return false;
        }
        J.a aVar = (J.a) obj;
        Object objA = aVar.a();
        int count = aVar.getCount();
        if (count != 0) {
            return b().M(count, objA);
        }
        return false;
    }
}
