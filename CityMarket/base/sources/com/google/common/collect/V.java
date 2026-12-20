package com.google.common.collect;

import java.util.Objects;

/* JADX INFO: compiled from: RegularImmutableList.java */
/* JADX INFO: loaded from: classes.dex */
public class V<E> extends AbstractC2395t<E> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final V f20803e = new V(new Object[0], 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient Object[] f20804c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f20805d;

    public V(Object[] objArr, int i10) {
        this.f20804c = objArr;
        this.f20805d = i10;
    }

    @Override // com.google.common.collect.AbstractC2395t, com.google.common.collect.AbstractC2394s
    public final int c(Object[] objArr) {
        Object[] objArr2 = this.f20804c;
        int i10 = this.f20805d;
        System.arraycopy(objArr2, 0, objArr, 0, i10);
        return i10;
    }

    @Override // com.google.common.collect.AbstractC2394s
    public final Object[] d() {
        return this.f20804c;
    }

    @Override // com.google.common.collect.AbstractC2394s
    public final int e() {
        return this.f20805d;
    }

    @Override // com.google.common.collect.AbstractC2394s
    public final int f() {
        return 0;
    }

    @Override // com.google.common.collect.AbstractC2394s
    public final boolean g() {
        return false;
    }

    @Override // java.util.List
    public final E get(int i10) {
        com.google.common.base.o.g(i10, this.f20805d);
        E e10 = (E) this.f20804c[i10];
        Objects.requireNonNull(e10);
        return e10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f20805d;
    }
}
