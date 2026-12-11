package com.google.protobuf;

import java.util.AbstractList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class M0 extends AbstractList implements InterfaceC1217a0, RandomAccess {

    /* renamed from: S, reason: collision with root package name */
    public final Z f8287S;

    public M0(Z z2) {
        this.f8287S = z2;
    }

    @Override // com.google.protobuf.InterfaceC1217a0
    public final void e(AbstractC1236k abstractC1236k) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i5) {
        return (String) this.f8287S.get(i5);
    }

    @Override // com.google.protobuf.InterfaceC1217a0
    public final InterfaceC1217a0 h() {
        return this;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        L0 l02 = new L0();
        l02.f8286S = this.f8287S.iterator();
        return l02;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i5) {
        K0 k02 = new K0();
        k02.f8285S = this.f8287S.listIterator(i5);
        return k02;
    }

    @Override // com.google.protobuf.InterfaceC1217a0
    public final Object m(int i5) {
        return this.f8287S.f8314T.get(i5);
    }

    @Override // com.google.protobuf.InterfaceC1217a0
    public final List n() {
        return Collections.unmodifiableList(this.f8287S.f8314T);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f8287S.f8314T.size();
    }
}
