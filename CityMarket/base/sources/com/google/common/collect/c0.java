package com.google.common.collect;

/* JADX INFO: compiled from: SingletonImmutableSet.java */
/* JADX INFO: loaded from: classes.dex */
public final class c0<E> extends AbstractC2397v<E> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient E f20841d;

    public c0(E e10) {
        e10.getClass();
        this.f20841d = e10;
    }

    @Override // com.google.common.collect.AbstractC2397v, com.google.common.collect.AbstractC2394s
    public final AbstractC2395t<E> b() {
        AbstractC2395t.b bVar = AbstractC2395t.f20876b;
        Object[] objArr = {this.f20841d};
        S.a(1, objArr);
        return AbstractC2395t.i(1, objArr);
    }

    @Override // com.google.common.collect.AbstractC2394s
    public final int c(Object[] objArr) {
        objArr[0] = this.f20841d;
        return 1;
    }

    @Override // com.google.common.collect.AbstractC2394s, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f20841d.equals(obj);
    }

    @Override // com.google.common.collect.AbstractC2394s
    public final boolean g() {
        return false;
    }

    @Override // com.google.common.collect.AbstractC2397v, com.google.common.collect.AbstractC2394s, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: h */
    public final l0<E> iterator() {
        return new G(this.f20841d);
    }

    @Override // com.google.common.collect.AbstractC2397v, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f20841d.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        String string = this.f20841d.toString();
        StringBuilder sb2 = new StringBuilder(p183l7.i.e(2, string));
        sb2.append('[');
        sb2.append(string);
        sb2.append(']');
        return sb2.toString();
    }
}
